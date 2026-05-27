package com.examples.postcrud.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
 
import com.examples.postcrud.model.Posts;
import com.examples.postcrud.service.PostsService;
 
@RestController
@RequestMapping("/api/posts")
public class PostsController {
	
	@Autowired
	PostsService service;
	
	@GetMapping
	public List<Posts> getAllPosts(){
		
		return service.getAllPosts();
	}
	
	@PostMapping
	public Posts addPosts(@RequestBody Posts post) {
		return service.addPost(post);
	}
	
	@GetMapping("/postid/{postid}")
	
	public Posts searchPost(@PathVariable Integer postid) {
		return service.searchPost(postid);
	}
	
	
	@DeleteMapping("/{postid}")
	public boolean deletePost(@PathVariable Integer postid) {
		return service.deletePost(postid);
	}
	
	@PatchMapping
	public Posts updatePosts(@RequestBody Posts post) {
		return service.addPost(post);
	}
	
	
	@GetMapping("/{title}")
	public List<Posts> getAllByTitle(@PathVariable String title){
		return service.getPostsByTitle(title);
	}
}