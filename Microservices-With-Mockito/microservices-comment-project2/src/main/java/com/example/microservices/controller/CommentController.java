package com.example.microservices.controller;

import com.example.microservices.entity.Comments;
import com.example.microservices.service.CommentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/comments")
public class CommentController {

    @Autowired
    private CommentService commentService;
    
    @Value("${server.port}")
	String port;
    
    @GetMapping("/port")
	public String getPort() {
		return "Comments is running on "+port;
	}

    // GET -- to display all the comments
    @GetMapping
    public List<Comments> getAll() {
        return commentService.findAll();
    }

    // POST -- to add a comment
    @PostMapping
    public Comments add(@RequestBody Comments comment) {
        return commentService.save(comment);
    }

    // GET -- to display all the comments for a given postid
    @GetMapping("/{postid}")
    public List<Comments> getByPostId(@PathVariable Integer postid) {
        return commentService.findByPostId(postid);
    }
}
