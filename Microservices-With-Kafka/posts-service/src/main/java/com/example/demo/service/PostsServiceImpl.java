package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.dao.PostsRepository;
import com.example.demo.dto.CommentsDto;
import com.example.demo.entity.Posts;

@Service
public class PostsServiceImpl implements PostsService {

	@Autowired
	PostsRepository repo;
	
//	@Autowired
//	RestTemplate template;
//	String url="http://MICROSERVICES-POST-COMMENT-PROJECT/api/comments/";
	@Autowired
	CommentProxy proxy;
	
//	@Override
//	public String getPort() {
//		return template.getForObject(url+"port", String.class);
//	}
	
	@Override
	public String getPort() {
		// TODO Auto-generated method stub
		//return template.getForObject(url+"port", String.class);
		return proxy.getPort();
	}
	
	@Override
	public List<Posts> getAllPosts() {
		return repo.findAll();
	}

	@Override
	public Posts addPost(Posts post) {
		return repo.save(post);
	}

//	@Override
//	public List<CommentsDto> getCommentsByPostId(int postid) {
//		
//		return template.getForObject(url+postid,List.class);
//	}
	
	@Override
	public List<CommentsDto> getCommentsByPostId(int postid) {
		
		//return template.getForObject(url+postid,List.class);
		return proxy.getCommentsByPostId(postid);
	}


}
