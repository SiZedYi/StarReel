package org.bluedata.starreel.storage.service;


import java.awt.image.BufferedImage;
import java.nio.file.Path;

public interface ThumbnailService {

    BufferedImage createThumbnail(Path videoPath);

}