package com.examples.restexceptions.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
 
import com.examples.restexceptions.dao.CommentsDao;
import com.examples.restexceptions.exceptions.CommentNotFoundException;
import com.examples.restexceptions.model.Comments;
 
 
@Service
public class CommentsServiceImpl implements CommentsService {
	
	@Autowired
	CommentsDao dao;
 
	@Override
	public List<Comments> getAllComments() {
		// TODO Auto-generated method stub
		return dao.findAll();
	}
 
	@Override
	public Comments addComment(Comments comment) {
		// TODO Auto-generated method stub
		return dao.save(comment);
	}
 
	@Override
	public Comments getCommentByCid(int cid) {
		// TODO Auto-generated method stub
		return dao.findById(cid)
				.orElseThrow( () -> new CommentNotFoundException(cid));
	}
}