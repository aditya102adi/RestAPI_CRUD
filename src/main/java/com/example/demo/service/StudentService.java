package com.example.demo.service;

import java.util.*;

import org.springframework.stereotype.Service;

import com.example.demo.entity.Student;
import com.example.demo.repositry.StudentRepositry;

@Service
public class StudentService {
	
	StudentRepositry studentRepositry;
	
	public StudentService(StudentRepositry studentRepositry) {
		this.studentRepositry = studentRepositry;
	}
	
	public void createStudent(Student student) {
		studentRepositry.save(student);
	}
	
	public Student getStudentById(int id) {
		
		/*Optional<Student> st = studentRepositry.findById(id);
		if(st != null)
			return (Student) st;
		
		return null;*/
	
		return studentRepositry.findById(id).orElse(null);
		
	}
	
	public List<Student> getAllStudent() {
		return studentRepositry.findAll();
	}
	
	public void updateStudent(Student student) {
		studentRepositry.save(student);
	}
	
	public void deleteStudent(int id) {
		studentRepositry.deleteById(id);
	}
	
	public Student findByEmail(String email) {
		return studentRepositry.findByEmail(email);
	}
	
	public List<Student> getByName(String name) {
		return studentRepositry.findByName(name);
	}
}
