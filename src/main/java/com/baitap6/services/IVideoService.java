package com.baitap6.services;

import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import com.baitap6.entity.Video;

import java.util.List;
import java.util.Optional;

public interface IVideoService {

    <S extends Video> S save(S entity);

    Optional<Video> findById(Long aLong);

    List<Video> findAll();

    void deleteById(Long aLong);

    void delete(Video entity);


    List<Video> search(String q);

    Optional<Video> findVideoByTitleIgnoreCase(String title);
}
