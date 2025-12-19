package com.firstProject.studentapi.service.impl;

import java.util.List;
import org.springframework.stereotype.Service;
import com.firstProject.studentapi.model.Student;
import com.firstProject.studentapi.repository.StudentRepository;
import com.firstProject.studentapi.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {
	private final StudentRepository sr;

	public StudentServiceImpl(StudentRepository sr) {
		this.sr = sr;
	}

	@Override
	public Student create(Student std) {
		return sr.save(std);
	}

	@Override
	public List<Student> getAll() {
		return sr.findAll();
	}

	@Override
	public Student getById(Long id) {
		return sr.findById(id).orElseThrow(() -> new RuntimeException("Student Not Found with Id : " + id));
	}

	@Override
	public Student update(Long id, Student st) {
		Student cr = getById(id);
		cr.setName(st.getName());
		cr.setEmail(st.getEmail());
		cr.setAge(st.getAge());
		return sr.save(cr);
	}

	@Override
	public void delete(Long id) {
		sr.deleteById(id);
	}
}
