package org.bluedata.starreel.storage.local;

import lombok.RequiredArgsConstructor;
import org.bluedata.starreel.common.config.UploadProperties;
import org.bluedata.starreel.storage.dto.StoredFile;
import org.bluedata.starreel.storage.service.StorageService;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import jakarta.annotation.PostConstruct;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.*;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class LocalStorageService implements StorageService {

    private final UploadProperties properties;

    @PostConstruct
    public void init() throws IOException {

        Files.createDirectories(
                Paths.get(properties.getRoot(), properties.getVideoFolder()));

        Files.createDirectories(
                Paths.get(properties.getRoot(), properties.getCoverFolder()));

    }

    @Override
    public StoredFile saveVideo(MultipartFile file) {

        String extension = getExtension(file.getOriginalFilename());

        String filename = UUID.randomUUID() + "." + extension;

        Path path = Paths.get(
                properties.getRoot(),
                properties.getVideoFolder(),
                filename);

        try {

            Files.copy(
                    file.getInputStream(),
                    path,
                    StandardCopyOption.REPLACE_EXISTING);

        } catch (IOException e) {

            throw new RuntimeException(e);

        }

        return StoredFile.builder()
                .fileName(filename)
                .relativePath(properties.getVideoFolder() + "/" + filename)
                .absolutePath(path)
                .size(file.getSize())
                .build();

    }

    @Override
    public StoredFile saveCover(BufferedImage image) {

        String filename = UUID.randomUUID() + ".jpg";

        Path path = Paths.get(
                properties.getRoot(),
                properties.getCoverFolder(),
                filename);

        try {

            ImageIO.write(image, "jpg", path.toFile());

        } catch (IOException e) {

            throw new RuntimeException(e);

        }

        return StoredFile.builder()
                .fileName(filename)
                .relativePath(properties.getCoverFolder() + "/" + filename)
                .absolutePath(path)
                .size(path.toFile().length())
                .build();

    }

    @Override
    public void delete(String relativePath) {

        try {

            Files.deleteIfExists(
                    Paths.get(properties.getRoot(), relativePath));

        } catch (IOException ignored) {
        }

    }

    private String getExtension(String fileName) {

        return fileName.substring(fileName.lastIndexOf('.') + 1);

    }

}