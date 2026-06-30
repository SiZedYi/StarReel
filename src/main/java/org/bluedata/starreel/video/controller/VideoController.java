package org.bluedata.starreel.video.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.bluedata.starreel.common.response.ApiResponse;
import org.bluedata.starreel.user.entity.User;
import org.bluedata.starreel.video.dto.request.UploadVideoRequest;
import org.bluedata.starreel.video.dto.response.VideoResponse;
import org.bluedata.starreel.video.service.VideoService;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/videos")
public class VideoController {

    private final VideoService videoService;

    @PostMapping(
            value="/upload",
            consumes = MediaType.MULTIPART_FORM_DATA_VALUE
    )
    public ApiResponse<VideoResponse> upload(
            @RequestParam String userId,

            @Valid @ModelAttribute UploadVideoRequest request,
            @RequestPart("file") MultipartFile file
//            User user
    ){
        return ApiResponse.<VideoResponse>builder()
                .success(true)
                .message("Upload success")
                .data(videoService.upload(userId, request, file))
                .build();

    }

}