package com.baitap6.controller;

import com.baitap6.entity.Category;
import com.baitap6.entity.Video;
import com.baitap6.model.Response;
import com.baitap6.services.ICategoryService;
import com.baitap6.services.IStorageService;
import com.baitap6.services.IVideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/video")
public class VideoAPIController {

    @Autowired
    private IVideoService videoService;

    @Autowired
    private ICategoryService categoryService;

    @Autowired
    private IStorageService storageService;

    // Lấy tất cả video
    @GetMapping
    public ResponseEntity<Response> getAllVideos() {
        return new ResponseEntity<>(
                new Response(true, "Thành công", videoService.findAll()),
                HttpStatus.OK
        );
    }

    // Lấy video theo id
    @PostMapping("/getVideo")
    public ResponseEntity<Response> getVideo(@RequestParam("id") Long id) {
        Optional<Video> opt = videoService.findById(id);

        if (opt.isEmpty()) {
            return new ResponseEntity<>(
                    new Response(false, "Không tìm thấy video", null),
                    HttpStatus.NOT_FOUND
            );
        }

        return new ResponseEntity<>(
                new Response(true, "Thành công", opt.get()),
                HttpStatus.OK
        );
    }

    // Thêm video mới
    @PostMapping("/addVideo")
    public ResponseEntity<Response> addVideo(
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam("views") int views,
            @RequestParam("active") boolean active,
            @RequestParam("categoryId") Integer categoryId,
            @RequestParam("poster") MultipartFile poster
    ) {
        // Kiểm tra trùng title
        Optional<Video> optVideo = videoService.findVideoByTitleIgnoreCase(title);
        if (optVideo.isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new Response(false, "Video đã tồn tại", null));
        }

        // Kiểm tra category tồn tại
        Optional<Category> optCate = categoryService.findById(categoryId);
        if (optCate.isEmpty()) {
            return new ResponseEntity<>(
                    new Response(false, "Không tìm thấy Category", null),
                    HttpStatus.BAD_REQUEST
            );
        }

        Video video = new Video();
        video.setTitle(title);
        video.setDescription(description);
        video.setViews(views);
        video.setActive(active);
        video.setCategory(optCate.get());

        // Lưu file poster
        if (!poster.isEmpty()) {
            String filename = storageService.getSorageFilename(poster, UUID.randomUUID().toString());
            video.setPoster(filename);
            storageService.store(poster, filename);
        }

        videoService.save(video);

        return new ResponseEntity<>(
                new Response(true, "Thêm thành công", video),
                HttpStatus.OK
        );
    }

    // Cập nhật video
    @PutMapping("/updateVideo")
    public ResponseEntity<Response> updateVideo(
            @RequestParam("id") Long id,
            @RequestParam("title") String title,
            @RequestParam("description") String description,
            @RequestParam("views") int views,
            @RequestParam("active") boolean active,
            @RequestParam("categoryId") Integer categoryId,
            @RequestParam("poster") MultipartFile poster
    ) {
        Optional<Video> optVideo = videoService.findById(id);
        if (optVideo.isEmpty()) {
            return new ResponseEntity<>(
                    new Response(false, "Không tìm thấy video", null),
                    HttpStatus.NOT_FOUND
            );
        }

        Optional<Category> optCate = categoryService.findById(categoryId);
        if (optCate.isEmpty()) {
            return new ResponseEntity<>(
                    new Response(false, "Không tìm thấy Category", null),
                    HttpStatus.BAD_REQUEST
            );
        }

        Video video = optVideo.get();
        video.setTitle(title);
        video.setDescription(description);
        video.setViews(views);
        video.setActive(active);
        video.setCategory(optCate.get());

        // Cập nhật poster
        if (!poster.isEmpty()) {
            String filename = storageService.getSorageFilename(poster, UUID.randomUUID().toString());
            video.setPoster(filename);
            storageService.store(poster, filename);
        }

        videoService.save(video);

        return new ResponseEntity<>(
                new Response(true, "Cập nhật thành công", video),
                HttpStatus.OK
        );
    }

    // Xóa video
    @DeleteMapping("/deleteVideo")
    public ResponseEntity<Response> deleteVideo(@RequestParam("id") Long id) {
        Optional<Video> optVideo = videoService.findById(id);

        if (optVideo.isEmpty()) {
            return new ResponseEntity<>(
                    new Response(false, "Không tìm thấy video", null),
                    HttpStatus.NOT_FOUND
            );
        }

        videoService.delete(optVideo.get());

        return new ResponseEntity<>(
                new Response(true, "Xóa thành công", optVideo.get()),
                HttpStatus.OK
        );
    }
}
