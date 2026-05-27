package com.examples.restexceptions.service;

import java.util.List;

import com.examples.restexceptions.model.Comments;
 
public interface CommentsService {
	
	public List<Comments> getAllComments();
	public Comments addComment(Comments comment);
	public Comments getCommentByCid(int cid);
 
}