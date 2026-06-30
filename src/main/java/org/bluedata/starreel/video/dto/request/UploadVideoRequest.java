package org.bluedata.starreel.video.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UploadVideoRequest {

    @NotBlank
    @Size(max = 60)
    private String title;

    @Size(max = 500)
    private String description;

}