package org.bluedata.starreel.video.dto.response;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class VideoResponse {

    private String id;

    private String title;

    private String description;

    private String playUrl;

    private String coverUrl;

    private Long likeCount;

    private Long viewCount;

    private String status;

}
