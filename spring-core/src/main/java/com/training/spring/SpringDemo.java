package com.training.spring;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.training.spring.config.AppConfig;
import com.training.spring.dao.EmployeeDao;
import com.training.spring.entity.Department;
import com.training.spring.entity.Employee;

public class SpringDemo {

	public static void main(String[] args) {
		/*
		ApplicationContext context = new ClassPathXmlApplicationContext("ApplicationContext.xml");
		
		Person person1 = (Person) context.getBean("person");
		System.out.println("First Name : "+ person1.getFirstName());
		System.out.println(person1.getPersonDetails());
		System.out.println("------------");
		
		
		Person person2 = (Person) context.getBean("person");
		person2.setFirstName("Tony Stark");
		System.out.println("Person 2 Name : "+ person2.getFirstName());
		System.out.println("Person 1 Name : "+ person1.getFirstName());
		
		Car car1= (Car)context.getBean("car");
		System.out.println("Car-1 manufactured year : "+ car1.getYear() + " -- "+ car1.getModel() + " -- "+ car1.getMake());
		
		
		Car car2= (Car)context.getBean("car");
		car2.setYear(2025);
		System.out.println("Car-2 manufactured year : "+ car2.getYear());
		*/
		
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		EmployeeDao dao = context.getBean(EmployeeDao.class);
		
		Employee emp = new Employee("Tony" , 20000);
		
		Department dept = new Department("InfoTech");
		
		emp.setDept(dept);
		dao.addEmployee(emp);
		context.close();
	
	}
}
