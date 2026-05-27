package com.examples.springjpa.service;

import java.util.List;

import com.examples.springjpa.dao.StudentDao;
import com.examples.springjpa.dao.StudentDaoImpl;
import com.examples.springjpa.model.Student;

public class StudentServiceImpl implements StudentService {

	StudentDao dao;

	public StudentServiceImpl() {

		dao = new StudentDaoImpl();
	}

	@Override
	public List<Student> getStudents() {
		// TODO Auto-generated method stub
		return dao.getStudents();
	}

	@Override
	public Student addStudent(Student student) {
		// TODO Auto-generated method stub
		return dao.addStudent(student);
	}

	@Override
	public boolean deleteStudent(int stuid) {
		// TODO Auto-generated method stub
		return dao.deleteStudent(stuid);
	}

	@Override
	public long countStudentsByBranch(String branch) {
		return dao.countStudentsByBranch(branch);
	}

	@Override
	public List<Student> getStudentsByBranch(String branch) {
		return dao.getStudentsByBranch(branch);
	}

	@Override
	public Student updateStudent(Student student) {
		return dao.updateStudent(student);
	}

}