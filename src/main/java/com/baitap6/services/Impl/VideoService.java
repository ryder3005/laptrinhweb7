package com.baitap6.services.Impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baitap6.entity.Video;
import com.baitap6.repository.VideoRepository;
import com.baitap6.services.IVideoService;

import java.util.List;
import java.util.Optional;

@Service
public class VideoService implements IVideoService {
    @Autowired
    private VideoRepository videoRepo;

    @Override
    public <S extends Video> S save(S entity) {
        return videoRepo.save(entity);
    }

    @Override
    public Optional<Video> findById(Long aLong) {
        return videoRepo.findById(aLong);
    }

    @Override
    public List<Video> findAll() {
        return videoRepo.findAll();
    }

    @Override
    public void deleteById(Long aLong) {
        videoRepo.deleteById(aLong);
    }

    @Override
    public void delete(Video entity) {
        videoRepo.delete(entity);
    }

    @Override
    public List<Video> search(String q) {
        return videoRepo.findVideoByTitleContainingIgnoreCase(q);
    }
    @Override
    public Optional<Video> findVideoByTitleIgnoreCase(String title) {
        return videoRepo.findVideoByTitleIgnoreCase(title);
    }

}
