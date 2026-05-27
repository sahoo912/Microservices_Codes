package com.examples.springjpa.dao;

import java.util.List;

import com.examples.springjpa.model.Student;
import com.examples.springjpa.util.JpaUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

public class StudentDaoImpl implements StudentDao {

	@Override
	public List<Student> getStudents() {
		// TODO Auto-generated method stub
		EntityManager entityManager = JpaUtil.getEntityManager();
		return entityManager.createQuery("from Student", Student.class).getResultList();
	}

	@Override
	public Student addStudent(Student student) {
		// TODO Auto-generated method stub
		EntityManager entityManager = JpaUtil.getEntityManager();
		EntityTransaction txn = entityManager.getTransaction();
		txn.begin();
		entityManager.persist(student);
		txn.commit();
		return student;

	}

	@Override
	public boolean deleteStudent(int stuid) {
		// TODO Auto-generated method stub
		EntityManager entityManager = JpaUtil.getEntityManager();
		EntityTransaction txn = entityManager.getTransaction();
		txn.begin();
		Student stu = entityManager.find(Student.class, stuid);
		entityManager.remove(stu);
		txn.commit();
		return true;
	}

	@Override
	public long countStudentsByBranch(String branch) {
		EntityManager em = JpaUtil.getEntityManager();
		return em.createQuery("select count(s) from Student s where s.branch = :branch", Long.class)
				.setParameter("branch", branch).getSingleResult();
	}

	@Override
	public List<Student> getStudentsByBranch(String branch) {
		EntityManager em = JpaUtil.getEntityManager();
		return em.createQuery("from Student s where s.branch = :branch", Student.class).setParameter("branch", branch)
				.getResultList();
	}

	@Override
	public Student updateStudent(Student student) {
		EntityManager em = JpaUtil.getEntityManager();
		EntityTransaction tx = em.getTransaction();
		tx.begin();
		Student updatedStudent = em.merge(student);
		tx.commit();
		return updatedStudent;
	}

}
