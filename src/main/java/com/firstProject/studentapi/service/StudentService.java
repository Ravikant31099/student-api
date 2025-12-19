package com.firstProject.studentapi.service;

import java.util.List;
import com.firstProject.studentapi.model.Student;

public interface StudentService {
	Student create(Student std);

	List<Student> getAll();

	Student getById(Long Id);

	Student update(Long Id, Student std);

	void delete(Long id);

}
