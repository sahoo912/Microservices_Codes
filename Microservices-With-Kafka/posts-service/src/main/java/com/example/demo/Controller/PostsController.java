package com.example.demo.Controller;

import java.util.ArrayList;
import java.util.List;
import com.example.demo.dto.CommentsDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.CommentsDto;
import com.example.demo.entity.Posts;
import com.example.demo.service.PostsService;

import io.github.resilience4j.retry.annotation.Retry;

@RestController
@RequestMapping("/api/posts")
public class PostsController {

	@Autowired
	PostsService service;

	static final Logger logger = LoggerFactory.getLogger(PostsController.class);

	@GetMapping("/comments/port")
	
	public String getPort() {
		logger.info("Calling comment service port...");
		return service.getPort();
	}

	@GetMapping
	public List<Posts> getAllPosts() {
		return service.getAllPosts();
	}

	@PostMapping
	public Posts addPost(@RequestBody Posts post) {
		return service.addPost(post);
	}

	@GetMapping("/comments/{postId}")
	@Retry(name = "comments", fallbackMethod = "dummyData")
	public List<CommentsDto> getCommentsByPostId(@PathVariable Integer postId) {
		return service.getCommentsByPostId(postId);
	}

	public List<CommentsDto> dummyData(Exception e) {
		List<CommentsDto> data = new ArrayList();
		data.add(new CommentsDto(1, "dummy comment-1", "commenter-1", 9));
		data.add(new CommentsDto(2, "dummy comment-2", "commenter-1", 10));
		data.add(new CommentsDto(3, "dummy comment-3", "commenter-1", 11));
		data.add(new CommentsDto(4, "dummy comment-4", "commenter-1", 12));
		data.add(new CommentsDto(5, "dummy comment-5", "commenter-1", 13));
		return data;
	}

}
