package com.example.architecturestudy.controller;

import com.example.architecturestudy.dto.tag.*;
import com.example.architecturestudy.service.TagService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class TagController {

    private final TagService tagService;

    @PostMapping("/tags")
    public ResponseEntity<SaveTagRes> saveTag(@RequestBody @Valid SaveTagReq req) {
        return ResponseEntity.ok(tagService.saveTag(req));
    }

    @GetMapping("/tags")
    public ResponseEntity<GetTagsRes> getTags() {
        return ResponseEntity.ok(tagService.getTags());
    }

    @PatchMapping("/tags/{id}")
    public ResponseEntity<UpdateTagRes> updateTag(@PathVariable Long id, @RequestBody @Valid UpdateTagReq req) {
        return ResponseEntity.ok(tagService.updateTag(id, req));
    }

    @DeleteMapping("/tags/{id}")
    public ResponseEntity<Void> deleteTag(@PathVariable Long id) {
        tagService.deleteTag(id);
        return ResponseEntity.noContent().build();
    }
}
