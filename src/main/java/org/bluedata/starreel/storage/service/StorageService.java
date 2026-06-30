package org.bluedata.starreel.storage.service;

import org.bluedata.starreel.storage.dto.StoredFile;
import org.springframework.web.multipart.MultipartFile;

import java.awt.image.BufferedImage;

public interface StorageService {

    StoredFile saveVideo(MultipartFile file);

    StoredFile saveCover(BufferedImage file);

    void delete(String path);

}