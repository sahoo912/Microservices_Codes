package com.examples.springjpa.service;

import java.util.List;

import com.examples.springjpa.model.Student;

public interface StudentService {

	public List<Student> getStudents();

	public Student addStudent(Student student);

	public boolean deleteStudent(int stuid);

	long countStudentsByBranch(String branch);

	List<Student> getStudentsByBranch(String branch);

	Student updateStudent(Student student);

}
