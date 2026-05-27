package com.examples.restexceptions.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examples.restexceptions.model.Comments;
import com.examples.restexceptions.service.CommentsService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/comments")
public class CommentsController {
 
	@Autowired
	CommentsService service;
	
	@GetMapping("/{cid}")
	public Comments getCommentByCid(@PathVariable Integer cid) {
		return service.getCommentByCid(cid);
	}
	
	@PostMapping
	public Comments addComment(@RequestBody @Valid Comments comment) {
		return service.addComment(comment);
	}
	
	@GetMapping
	public List<Comments> getAllComments(){
		return service.getAllComments();
	}
	
	
}
 