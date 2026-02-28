package com.safefeed.content.repository;

import com.safefeed.content.model.Content;
import com.safefeed.content.model.ModerationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ContentRepository extends JpaRepository<Content, Long> {

    List<Content> findByModerationStatus(ModerationStatus moderationStatus);

}
