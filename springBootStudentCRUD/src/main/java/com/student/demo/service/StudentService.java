package com.student.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.student.demo.entity.Student;
import com.student.demo.repository.StudentRepository;

@Service
public class StudentService {
	
	StudentRepository studentRepo;

	public StudentService(StudentRepository studentRepo) {
		super();
		this.studentRepo = studentRepo;
	}
	
	public void createStudent(Student st) {
		studentRepo.save(st);
	}

	public Student getStudent(int roll) {
		//Optional<Student> st = studentRepo.findById(roll);
		
//		if(st!= null) {
//			return (Student)st;
//		} else {
//			return null;
//		}
		 Student st = studentRepo.findById(roll).orElse(null);
		 return st;
	}
	
	public Student getStudentByEmail(String email) {
	 Student st = studentRepo.findByEmail(email);
	 return st;
	}
	
	public List<Student>getAllStudents() {
		 List<Student> studList = studentRepo.findAll();
		 return studList;
		 
		
	}
	
	public void updateStudent(Student st) {
		studentRepo.save(st);
		
	}
	
	public void deleteStudent(int roll) {
		studentRepo.deleteById(roll);
		
	}
}
