package com.mappings1b.service;


import com.mappings1b.entity.Post;
import com.mappings1b.repository.PostRepository;
import org.springframework.stereotype.Service;

@Service
public class PostService {

    private PostRepository postRepository;

    public PostService(PostRepository postRepository) {
        this.postRepository = postRepository;
    }

    public Post postTitle(Post post) {
        Post savedPost = postRepository.save(post);
        return savedPost;
    }
}
