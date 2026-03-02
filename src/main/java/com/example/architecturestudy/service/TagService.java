package com.example.architecturestudy.service;

import com.example.architecturestudy.dto.tag.*;
import com.example.architecturestudy.entity.TagEntity;
import com.example.architecturestudy.repository.TagRepository;
import com.example.architecturestudy.repository.TodoTagRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TagService {

    private final TagRepository tagRepository;
    private final TodoTagRepository todoTagRepository;

    @Transactional
    public SaveTagRes saveTag(SaveTagReq req) {
        TagEntity tag = tagRepository.save(req.toEntity());
        return SaveTagRes.from(tag);
    }

    public GetTagsRes getTags() {
        List<GetTagsRes.Tag> tags = tagRepository.findAll(Sort.by(Sort.Direction.DESC, "createdAt")).stream()
                .map(GetTagsRes.Tag::from)
                .toList();
        return new GetTagsRes(tags);
    }

    @Transactional
    public UpdateTagRes updateTag(Long id, UpdateTagReq req) {
        TagEntity tag = tagRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("엔티티를 발견할 수 없습니다."));
        tag.updateNameAndColor(req.name(), req.color());
        return UpdateTagRes.from(tag);
    }

    @Transactional
    public void deleteTag(Long id) {
        TagEntity tag = tagRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("엔티티를 발견할 수 없습니다."));
        todoTagRepository.deleteByTagId(tag.getId());
        tagRepository.delete(tag);
    }
}
