package org.bluedata.starreel.storage.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
@AllArgsConstructor
public class VideoMetadata {

    private Integer width;

    private Integer height;

    private Integer duration;

    private Double fps;

    private Long fileSize;

}