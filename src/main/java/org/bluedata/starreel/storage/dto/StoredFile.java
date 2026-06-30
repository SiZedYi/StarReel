package org.bluedata.starreel.storage.dto;

import lombok.Builder;
import lombok.Getter;

import java.nio.file.Path;

@Builder
@Getter
public class StoredFile {

    private String fileName;

    private String relativePath;

    private Path absolutePath;

    private long size;

    private String contentType;
}