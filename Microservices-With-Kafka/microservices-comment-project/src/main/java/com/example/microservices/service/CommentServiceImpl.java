package com.example.microservices.service;


import com.example.microservices.entity.Comments;
import com.example.microservices.repository.CommentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {

    @Autowired
    private CommentRepository repository;

    @Override
    public List<Comments> findByPostId(Long postid) {
        return repository.findByPostId(postid);
    }

    @Override
    public List<Comments> findAll() {
        return repository.findAll();
    }

    @Override
    public Comments save(Comments comment) {
        return repository.save(comment);
    }

//	@Override
//	public List<Comments> findByPostId(Long postid) {
//		// TODO Auto-generated method stub
//		return null;
//	}
}