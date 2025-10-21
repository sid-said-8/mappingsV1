package com.mappings1b.controller;


import com.mappings1b.entity.Comments;
import com.mappings1b.entity.Post;
import com.mappings1b.repository.CommentsRepository;
import com.mappings1b.repository.PostRepository;
import com.mappings1b.service.CommentsService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/comments")
public class CommentsController {

    private CommentsService commentsService;
    private final PostRepository postRepository;
    private final CommentsRepository commentsRepository;

    public CommentsController(CommentsService commentsService,
                              PostRepository postRepository,
                              CommentsRepository commentsRepository) {
        this.commentsService = commentsService;
        this.postRepository = postRepository;
        this.commentsRepository = commentsRepository;
    }

    @PostMapping
    public ResponseEntity<Comments>commentContent(@RequestParam  Integer   postId, @RequestBody Comments comments){

        Post post = postRepository.findById(postId).get();

        comments.setPost(post);

        Comments savedComment = commentsRepository.save(comments);

        return new ResponseEntity<>(savedComment, HttpStatus.CREATED);

    }
}
