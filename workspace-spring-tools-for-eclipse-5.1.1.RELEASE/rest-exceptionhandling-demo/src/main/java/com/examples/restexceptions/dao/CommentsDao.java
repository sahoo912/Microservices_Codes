package com.examples.restexceptions.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.examples.restexceptions.model.Comments;
 
public interface CommentsDao extends JpaRepository<Comments,Integer> {
 
}