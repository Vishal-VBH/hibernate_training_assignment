package com.training.spring.dao;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.training.spring.entity.Employee;

@Repository
public class EmployeeDao {

	@PersistenceContext
	private EntityManager entitymanager;
	
	@Transactional
	public void addEmployee(Employee emp) {
		entitymanager.persist(emp);
	}
}
