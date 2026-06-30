package org.bluedata.starreel.storage.service;

import org.bluedata.starreel.storage.dto.VideoMetadata;

import java.nio.file.Path;

public interface VideoMetadataService {

    VideoMetadata extract(Path videoPath);

}