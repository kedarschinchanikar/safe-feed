package com.safefeed.content.controller;

import com.safefeed.content.model.Content;
import com.safefeed.content.service.ContentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/content")
@RequiredArgsConstructor
public class ContentController {
    private final ContentService contentService;

    @PostMapping
    public Content createContent(@RequestBody Content content) {
        return contentService.createContent(content);
    }

    @GetMapping("/feed")
    public List<Content> getFeed() {
        return contentService.getRankedFeed();
    }

    @PatchMapping("/admin/flag/{id}")
    public Content flagContent(@PathVariable Long id) {
        return contentService.flagContent(id);
    }

    @PatchMapping("/admin/unflag/{id}")
    public Content unflagContent(@PathVariable Long id) {
        return contentService.unflagContent(id);
    }

    @GetMapping("/{id}")
    public Content getContentById(@PathVariable Long id) {
        return contentService.getContentById(id);
    }
}
