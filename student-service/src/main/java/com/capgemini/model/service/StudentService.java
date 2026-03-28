package com.capgemini.model.service;

import java.util.List;
import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.capgemini.model.dto.StudentResponse;
import com.capgemini.model.entity.Student;
import com.capgemini.model.repository.StudentRepository;

@Service
public class StudentService {
	@Autowired
	StudentRepository studentRepository;
	public Student saveStudent(Student student) {
		return studentRepository.save(student);
	}
	public List<Student> saveStudents(List<Student> student) {
		return studentRepository.saveAll(student);
	}
	public Student getStudent(Integer id) {
		return studentRepository.findById(id).orElseThrow(()-> new RuntimeException("Student not found"));
	}	
}