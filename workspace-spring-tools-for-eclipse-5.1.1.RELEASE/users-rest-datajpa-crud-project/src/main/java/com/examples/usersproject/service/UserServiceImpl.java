package com.examples.usersproject.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.examples.usersproject.dao.UsersDao;
import com.examples.usersproject.model.Users;
import com.examples.usersproject.model.UsersView;
import jakarta.transaction.Transactional;
 
 
@Service
@Transactional
public class UserServiceImpl implements UsersService {
	
	@Autowired
	UsersDao dao;
 
	@Override
	
	public Users addUser(Users user) {
		// TODO Auto-generated method stub
		return dao.save(user);
	}
 
	@Override
	public Users findByEmail(String email) {
		// TODO Auto-generated method stub
		return dao.findByEmail(email);
	}
 
	@Override
	public List<Users> findByName(String name) {
		// TODO Auto-generated method stub
		return dao.findByName(name);
	}
 
	@Override
	public Users findByEmailAndActive(String email, Boolean active) {
		// TODO Auto-generated method stub
		return dao.findByEmailAndActive(email, active);
	}
 
	@Override
	public List<Users> findByAgeGreaterThan(Integer age) {
		// TODO Auto-generated method stub
		return dao.findByAgeGreaterThan(age);
	}
 
	@Override
	public List<Users> findByNameContaining(String name) {
		// TODO Auto-generated method stub
		return dao.findByNameContaining(name);
	}
 
	@Override
	public List<Users> findByActiveTrue() {
		// TODO Auto-generated method stub
		return dao.findByActiveTrue();
	}
 
	@Override
	public List<Users> findByIdIn(List<Long> ids) {
		// TODO Auto-generated method stub
		return dao.findByIdIn(ids);
	}
 
	@Override
	public List<Users> findByActiveOrderByNameAsc(Boolean active) {
		// TODO Auto-generated method stub
		return dao.findByActiveOrderByNameAsc(active);
	}
 
	@Override
	public List<Users> findAll() {
		// TODO Auto-generated method stub
		return dao.findAll();
	}
 
	@Override
	public Integer findMaxAge() {
		// TODO Auto-generated method stub
		return dao.findMaxAge();
	}
 
	@Override
	public List<UsersView> fetchUsersView() {
		// TODO Auto-generated method stub
		return dao.fetchUsersView();
	}
	
	
 
}
