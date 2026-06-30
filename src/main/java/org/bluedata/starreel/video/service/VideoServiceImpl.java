package org.bluedata.starreel.video.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.bluedata.starreel.storage.dto.StoredFile;
import org.bluedata.starreel.storage.dto.VideoMetadata;
import org.bluedata.starreel.storage.service.StorageService;
import org.bluedata.starreel.storage.service.ThumbnailService;
import org.bluedata.starreel.storage.service.VideoMetadataService;
import org.bluedata.starreel.user.entity.User;
import org.bluedata.starreel.user.repository.UserRepository;
import org.bluedata.starreel.video.dto.request.UploadVideoRequest;
import org.bluedata.starreel.video.dto.response.VideoResponse;
import org.bluedata.starreel.video.entity.Video;
import org.bluedata.starreel.video.enums.VideoFormat;
import org.bluedata.starreel.video.enums.VideoStatus;
//import org.bluedata.starreel.video.mapper.VideoMapper;
import org.bluedata.starreel.video.repository.VideoRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.awt.image.BufferedImage;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Transactional
public class VideoServiceImpl implements VideoService {

    private final StorageService storageService;
    private final ThumbnailService thumbnailService;
    private final VideoMetadataService metadataService;

    private final VideoRepository videoRepository;
    private final UserRepository userRepository;
    //    private final VideoMapper videoMapper;

    @Value("${server-url}")
    private String serverUrl;

    @Override
    public VideoResponse upload(
            String userId,
            UploadVideoRequest request,
            MultipartFile file
    ) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        validate(file);

        // lưu video
        StoredFile videoFile = storageService.saveVideo(file);

        // đọc metadata
        VideoMetadata metadata =
                metadataService.extract(videoFile.getAbsolutePath());

        // tạo thumbnail
        BufferedImage thumbnail =
                thumbnailService.createThumbnail(videoFile.getAbsolutePath());

        StoredFile coverFile =
                storageService.saveCover(thumbnail);

        Video video = Video.builder()

                .id(UUID.randomUUID().toString())

                .user(user)

                .title(request.getTitle())

                .description(request.getDescription())

                .storageKey(videoFile.getRelativePath())

                .playUrl(
                        "/videos/" +
                                videoFile.getFileName())

                .coverUrl(
                        "/covers/" +
                                coverFile.getFileName())

                .duration(metadata.getDuration())

                .fileSize(metadata.getFileSize())

                .format(getFormat(file))

                .status(VideoStatus.PENDING)

                .score(0D)

                .viewCount(0L)

                .likeCount(0L)

                .reportCount(0L)

                .build();

        videoRepository.save(video);
        return VideoResponse.builder()
                .id(video.getId())
                .title(video.getTitle())
                .description(video.getDescription())
                .playUrl(video.getPlayUrl())
                .coverUrl(video.getCoverUrl())
                .status(video.getStatus().name())
                .likeCount(video.getLikeCount())
                .viewCount(video.getViewCount())
                .build();

    }

    private void validate(MultipartFile file){

        if(file.isEmpty()){

            throw new RuntimeException("File is empty");

        }

        String type=file.getContentType();

        if(type==null){

            throw new RuntimeException("Invalid file");

        }

        if(!type.equals("video/mp4")
                &&
                !type.equals("video/quicktime")){

            throw new RuntimeException("Only mp4 and mov");

        }

    }

    private VideoFormat getFormat(MultipartFile file){

//        String ext=FilenameUtils.getExtension(
//                file.getOriginalFilename());
        String ext = "mp4";

        return VideoFormat.valueOf(ext.toUpperCase());

    }

}