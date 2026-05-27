package com.examples.postcrud.dao;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.examples.postcrud.model.Posts;
 
public interface PostsDao extends JpaRepository<Posts,Integer>{
	public List<Posts> findAllByTitle(String title);
}