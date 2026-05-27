package com.examples.springjpa.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
 
public class JpaUtil {
	
	private static final EntityManagerFactory emf =
			Persistence.createEntityManagerFactory("student");
	
	public static EntityManager getEntityManager() {
		return emf.createEntityManager();
	}
 
}
