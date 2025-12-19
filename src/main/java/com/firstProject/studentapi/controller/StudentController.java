package com.firstProject.studentapi.controller;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.firstProject.studentapi.service.StudentService;

import jakarta.validation.Valid;

import com.firstProject.studentapi.model.Student;

@RestController
@RequestMapping("/api/students")
public class StudentController {
	private final StudentService ser;
	
	public StudentController(StudentService ser) {
		this.ser = ser;
	} 
	
	@PostMapping
	public ResponseEntity<Student> create(@Valid @RequestBody Student st) {
		System.out.println("Received: name=" + st.getName()
        + ", email=" + st.getEmail()
        + ", age=" + st.getAge());
		return new ResponseEntity<> (ser.create(st), HttpStatus.CREATED);
	}
	
	@GetMapping
	public List<Student> getAll() {
		return ser.getAll();
	}
	
	@GetMapping("/{id}")
	public Student getById(@PathVariable("id") Long id) {
		return ser.getById(id);
	}
	
	@PutMapping("/{id}")
	public Student update(@PathVariable("id") Long id, @RequestBody Student st) {
		return ser.update(id, st);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Student> delete(@PathVariable("id") Long id) {
		ser.delete(id);
		return ResponseEntity.noContent().build();
	}
}
