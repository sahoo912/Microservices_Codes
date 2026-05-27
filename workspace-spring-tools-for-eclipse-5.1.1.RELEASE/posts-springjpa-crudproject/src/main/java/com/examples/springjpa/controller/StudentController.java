package com.examples.springjpa.controller;

import com.examples.springjpa.model.Student;
import com.examples.springjpa.service.StudentServiceImpl;

public class StudentController {

	public static void main(String args[]) {
		StudentServiceImpl service = new StudentServiceImpl();
		// Student student = new Student(1006,"Visu","CSE");
		// service.addStudent(student);
		// service.deleteStudent(1002);
		service.getStudents().forEach(System.out::println);
		service.getStudentsByBranch("CSE").forEach(System.out::println);
		System.out.println(service.countStudentsByBranch("CSE"));

		Student s = new Student(1006, "Rahul", "CSE");
		service.updateStudent(s);

	}

}
