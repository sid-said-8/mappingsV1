package com.mappings1b.controller;


import com.mappings1b.entity.Post;
import com.mappings1b.service.PostService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/post")
public class PostController {

    private PostService postService;

    public PostController(PostService postService) {
        this.postService = postService;
    }

    @PostMapping
    public ResponseEntity<Post>postTitle(@RequestBody Post post){
        Post savedPost = postService.postTitle(post);
        return new ResponseEntity<>(savedPost, HttpStatus.CREATED);
    }


}
