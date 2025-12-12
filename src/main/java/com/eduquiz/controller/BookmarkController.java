package com.eduquiz.controller;

import com.eduquiz.dto.BookmarkRequest;
import com.eduquiz.dto.BookmarkResponse;
import com.eduquiz.service.BookmarkService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
public class BookmarkController {

    private final BookmarkService service;

    public BookmarkController(BookmarkService service) {
        this.service = service;
    }

    // Add bookmark for quiz (idempotent)
    // POST /api/quizzes/{quizId}/bookmark
    @PostMapping("/api/quizzes/{quizId}/bookmark")
    public ResponseEntity<BookmarkResponse> addBookmark(@PathVariable Long quizId,
                                                        @Valid @RequestBody BookmarkRequest req) {
        BookmarkResponse created = service.addBookmark(quizId, req);
        return ResponseEntity.created(URI.create("/api/users/" + created.getUserId() + "/bookmarks/" + created.getId()))
                .body(created);
    }

    // Remove bookmark
    // DELETE /api/quizzes/{quizId}/bookmark
    @DeleteMapping("/api/quizzes/{quizId}/bookmark")
    public ResponseEntity<Void> removeBookmark(@PathVariable Long quizId,
                                               @Valid @RequestBody BookmarkRequest req) {
        service.removeBookmark(quizId, req);
        return ResponseEntity.noContent().build();
    }

    // List bookmarks for a user (paged)
    // GET /api/users/{userId}/bookmarks?page=0&size=20
    @GetMapping("/api/users/{userId}/bookmarks")
    public ResponseEntity<Page<BookmarkResponse>> listBookmarks(@PathVariable Long userId,
                                                                @RequestParam(defaultValue = "0") int page,
                                                                @RequestParam(defaultValue = "20") int size) {
        return ResponseEntity.ok(service.listBookmarks(userId, page, size));
    }

    // Check if a quiz is bookmarked by a user
    // GET /api/users/{userId}/bookmarks/{quizId}
    @GetMapping("/api/users/{userId}/bookmarks/{quizId}")
    public ResponseEntity<?> isBookmarked(@PathVariable Long userId, @PathVariable Long quizId) {
        boolean exists = service.isBookmarked(userId, quizId);
        return ResponseEntity.ok().body(new Object() {
            public final boolean bookmarked = exists;
        });
    }
}