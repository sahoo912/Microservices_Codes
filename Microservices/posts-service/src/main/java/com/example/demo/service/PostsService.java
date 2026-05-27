package com.example.demo.service;

import java.util.List;

import com.example.demo.dto.CommentsDto;
import com.example.demo.entity.Posts;

public interface PostsService{
	
	public List<Posts> getAllPosts();
	public List<CommentsDto> getCommentsByPostId(int postid);
	public Posts addPost(Posts post);
	public String getPort();
 
}
