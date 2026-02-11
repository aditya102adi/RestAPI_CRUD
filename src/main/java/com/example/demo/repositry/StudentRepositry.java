package com.example.demo.repositry;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.entity.Student;

public interface StudentRepositry extends JpaRepository<Student, Integer> {
	
	Student findByEmail(String email);
	
	List<Student> findByName(String name);
	
}
