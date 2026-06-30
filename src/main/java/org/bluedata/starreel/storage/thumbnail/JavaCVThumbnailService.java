package org.bluedata.starreel.storage.thumbnail;

import org.bluedata.starreel.storage.service.ThumbnailService;
import org.bytedeco.javacv.*;
import org.springframework.stereotype.Service;

import java.awt.image.BufferedImage;
import java.nio.file.Path;

@Service
public class JavaCVThumbnailService
        implements ThumbnailService {

    @Override
    public BufferedImage createThumbnail(Path videoPath) {

        try (FFmpegFrameGrabber grabber =
                     new FFmpegFrameGrabber(videoPath.toFile())) {

            grabber.start();

            Frame frame;

            while ((frame = grabber.grabImage()) != null) {

                Java2DFrameConverter converter =
                        new Java2DFrameConverter();

                BufferedImage image =
                        converter.convert(frame);

                grabber.stop();

                return image;

            }

            throw new RuntimeException("Cannot extract thumbnail");

        }

        catch (Exception e) {

            throw new RuntimeException(e);

        }

    }

}