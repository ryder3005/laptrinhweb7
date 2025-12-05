package com.baitap6.repository;

import com.baitap6.entity.Video;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VideoRepository extends JpaRepository<Video, Long> {
    List<Video> findVideoByTitleContainingIgnoreCase(String title);
    Optional<Video> findVideoByTitleIgnoreCase(String title);
}