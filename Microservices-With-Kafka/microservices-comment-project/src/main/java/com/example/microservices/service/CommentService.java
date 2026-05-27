package com.example.microservices.service;


import com.example.microservices.entity.Comments;

import java.util.List;

public interface CommentService {
    //List<Comments> findByPostId(Integer postid);
	List<Comments> findAll();
	Comments save(Comments comment);
	List<Comments> findByPostId(Long postid);
}
