package com.example.architecturestudy.repository;

import com.example.architecturestudy.entity.TagEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TagRepository extends JpaRepository<TagEntity, Long> {
}
