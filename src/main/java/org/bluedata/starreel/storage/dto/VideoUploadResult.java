package org.bluedata.starreel.storage.dto;


import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class VideoUploadResult {

    private StoredFile video;

    private StoredFile cover;

    private VideoMetadata metadata;

}