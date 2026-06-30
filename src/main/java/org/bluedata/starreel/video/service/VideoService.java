package org.bluedata.starreel.video.service;

import org.bluedata.starreel.user.entity.User;
import org.bluedata.starreel.video.dto.request.UploadVideoRequest;
import org.bluedata.starreel.video.dto.response.VideoResponse;
import org.springframework.web.multipart.MultipartFile;

public interface VideoService {

    VideoResponse upload(
            String userId,
            UploadVideoRequest request,
            MultipartFile file
    );

}