package com.mappings1b.service;


import com.mappings1b.repository.CommentsRepository;
import org.springframework.stereotype.Service;

@Service
public class CommentsService {


    private CommentsRepository commentsRepository;

    public CommentsService(CommentsRepository commentsRepository) {
        this.commentsRepository = commentsRepository;
    }
}
