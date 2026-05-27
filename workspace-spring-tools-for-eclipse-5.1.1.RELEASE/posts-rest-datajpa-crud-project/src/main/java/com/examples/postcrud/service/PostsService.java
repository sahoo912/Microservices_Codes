package com.examples.postcrud.service;

import java.util.List;
import com.examples.postcrud.model.Posts;
 
public interface PostsService {
	
	public List<Posts> getAllPosts();
	public Posts addPost(Posts post);
	public Posts searchPost(int postid);
	public boolean deletePost(int postid);
	public Posts updatePost(Posts post); // update cannot be done on primary key
	public List<Posts> getPostsByTitle(String title);
 
}
 