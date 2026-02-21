package com.example.crud.controller;


import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.RestController;


import com.example.crud.service.LikeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import com.example.crud.auth.JwtUtil;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/like")
@RequiredArgsConstructor
public class LikeController {

    private final LikeService likeService;
    private final JwtUtil jwtUtil;


    @PostMapping("/toggle")
    public ResponseEntity<String> toggleLike(
            @RequestParam Long postId,
            Authentication authentication) {



        String username = authentication.getName();

        String response = likeService.toggleLike(username, postId);

        return ResponseEntity.ok(response);
    }


    @GetMapping("/count/{postId}")
    public ResponseEntity<Long> getLikeCount(@PathVariable Long postId) {
        return ResponseEntity.ok(likeService.getLikeCount(postId));
    }


    @GetMapping("/is-liked")
    public ResponseEntity<Boolean> isLiked(
            @RequestParam Long postId,
            Authentication authentication) {


        String username = authentication.getName();

        boolean liked = likeService.isLiked(username, postId);

        return ResponseEntity.ok(liked);
    }
}