package com.examples.postcrud.service;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examples.postcrud.dao.PostsDao;
import com.examples.postcrud.model.Posts;
 
 
@Service
public class PostsServiceImpl implements PostsService {
	
	@Autowired
	PostsDao dao;
 
	@Override
	public List<Posts> getAllPosts() {
		// TODO Auto-generated method stub
		return dao.findAll();
	}
 
	@Override
	public Posts addPost(Posts post) {
		// TODO Auto-generated method stub
		return dao.save(post);
	}
 
	@Override
	public Posts searchPost(int postid) {
		// TODO Auto-generated method stub
		return dao.findById(postid).get();
	}
 
	@Override
	public boolean deletePost(int postid) {
		// TODO Auto-generated method stub
		dao.deleteById(postid);
		return true;
	}
 
	@Override
	public Posts updatePost(Posts post) {
		// TODO Auto-generated method stub
		
		return dao.save(post);
	}
 
	@Override
	public List<Posts> getPostsByTitle(String title) {
		// TODO Auto-generated method stub
		/*
		List<Posts> posts = getAllPosts() ;
		List<Posts> data = posts.stream()
							    .filter(p -> p.getTitle().equals(title))
							    .collect(Collectors.toList());
		return data;
		*/
		return dao.findAllByTitle(title);
	}
 
}