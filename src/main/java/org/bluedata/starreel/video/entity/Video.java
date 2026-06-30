package org.bluedata.starreel.video.entity;

import jakarta.persistence.*;

import lombok.*;

import org.bluedata.starreel.user.entity.User;
import org.bluedata.starreel.video.enums.VideoFormat;
import org.bluedata.starreel.video.enums.VideoStatus;

import java.time.LocalDateTime;

@Entity
@Table(name = "videos")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Video extends BaseEntity {

    @Id
    private String id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private User user;

    @Column(length = 60, nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String storageKey;

    private String playUrl;

    private String coverUrl;

    private Integer duration;

    private Long fileSize;

    @Enumerated(EnumType.STRING)
    private VideoFormat format;

    @Enumerated(EnumType.STRING)
    private VideoStatus status;

    private Double score;

    private Long viewCount;

    private Long likeCount;

    private Long reportCount;

    private LocalDateTime publishedAt;

}