package org.bluedata.starreel.video.repository;


import org.bluedata.starreel.video.entity.Video;
import org.bluedata.starreel.video.enums.VideoStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VideoRepository extends JpaRepository<Video,String> {

    List<Video> findByStatus(VideoStatus status);

}