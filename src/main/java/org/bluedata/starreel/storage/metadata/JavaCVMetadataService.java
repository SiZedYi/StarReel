package org.bluedata.starreel.storage.metadata;

import org.bluedata.starreel.storage.dto.VideoMetadata;
import org.bluedata.starreel.storage.service.VideoMetadataService;
import org.bytedeco.javacv.FFmpegFrameGrabber;
import org.springframework.stereotype.Service;

import java.nio.file.Files;
import java.nio.file.Path;
@Service
public class JavaCVMetadataService
        implements VideoMetadataService {

    @Override
    public VideoMetadata extract(Path videoPath) {

        try (FFmpegFrameGrabber grabber =
                     new FFmpegFrameGrabber(videoPath.toFile())) {

            grabber.start();

            VideoMetadata metadata = VideoMetadata.builder()
                    .width(grabber.getImageWidth())
                    .height(grabber.getImageHeight())
                    .duration(
                            (int) (grabber.getLengthInTime() / 1_000_000L))
                    .fps(grabber.getFrameRate())
                    .fileSize(Files.size(videoPath))
                    .build();

            grabber.stop();

            return metadata;

        } catch (Exception e) {

            throw new RuntimeException(e);

        }

    }

}