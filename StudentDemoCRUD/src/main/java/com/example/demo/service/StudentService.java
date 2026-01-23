package com.example.demo.service;

import java.util.List;

import com.example.demo.model.Student;

public interface StudentService {
	void add(Student std);
	List<Student> display();
	
	Student delete(Integer id);
	void update(Student emp, Integer id);

}