package com.example.microservices.repository;


import com.example.microservices.entity.Comments;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface CommentRepository extends JpaRepository<Comments, Integer> {
    List<Comments> findByPostid(int postid);
}