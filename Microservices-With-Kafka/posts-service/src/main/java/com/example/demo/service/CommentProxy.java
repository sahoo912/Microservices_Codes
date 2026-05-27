package com.example.demo.service;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.example.demo.dto.CommentsDto;

@FeignClient(name = "MICROSERVICES-POST-COMMENT-PROJECT")
public interface CommentProxy {

	@GetMapping("/api/comments/port")
	String getPort();

	@GetMapping("/api/comments/{postId}")
	List<CommentsDto> getCommentsByPostId(@PathVariable("postId") Integer postId);

}
