package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import com.example.demo.model.Student;

@Service
public class StudentServiceImpl implements StudentService{
	
	private List<Student> student = new ArrayList<>();

	@Override
	public void add(Student std) {
		// TODO Auto-generated method stub
		student.add(std);
	}

	@Override
	public List<Student> display() {
		// TODO Auto-generated method stub
		
		return student;
	}

	@Override
	public Student delete(Integer id) {
		// TODO Auto-generated method stub
		Student del = null;
		for(Student x:student) {
			if(x.getId()==id) {
				del = x;
				student.remove(x);
				break;
			}
		}
		return del;
	}

	@Override
	public void update(Student std, Integer id) {
		// TODO Auto-generated method stub
		delete(id);
		add(std);
	}

	

}
