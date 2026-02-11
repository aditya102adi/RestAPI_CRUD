package com.example.demo.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.*;

import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;

@RestController
public class StudentController {
	
	StudentService studentService;
	
	public StudentController(StudentService studentService) {
		this.studentService = studentService;
	}
	
	@PostMapping("/add")
	public String create(@RequestBody Student st) {
		studentService.createStudent(st);
		return "Student Added Sucessfully";
	}
	
	@GetMapping("/get/{id}")
	public Student getStudentByID(@PathVariable int id) {
		return studentService.getStudentById(id);
	}
	
	@GetMapping("/getAll")
	public List<Student> getAll() {
		return studentService.getAllStudent();
	}
	
	@PutMapping("/update/{id}")
	public String update(@PathVariable int id, @RequestBody Student student) {
		student.setId(id);
		studentService.updateStudent(student);
		return "Student is Updated";
	}
	
	@DeleteMapping("/delete/{id}")
	public String delete(int id) {
		studentService.deleteStudent(id);
		return "Student is deleted";
	}
	
	@GetMapping("/getemail/{email}")
	public Student getByEmail(@PathVariable String email) {
		return studentService.findByEmail(email);
	}
	
	@GetMapping("/getName/{name}")
	public List<Student> getByName(@PathVariable String name) {
		return studentService.getByName(name);
	}

}
