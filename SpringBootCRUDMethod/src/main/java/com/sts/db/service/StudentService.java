package com.sts.db.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sts.db.entity.Student;
import com.sts.db.repository.StudentRepository;

@Service
public class StudentService {
   
	StudentRepository stdRepo;
	
	@Autowired
	public StudentService(StudentRepository stdRepo) {
		this.stdRepo = stdRepo;
	}
		
	public void createStudent(Student st) {
		 stdRepo.save(st);
		
	}
	
	public Student getStudent(int roll) {
	Student std = stdRepo.findById(roll).orElse(null);
	return std;
	
	}
	
	
	public List<Student> getAllStudent() {
	List<Student> stdList=	stdRepo.findAll();
	return stdList;
	
	}
	
	public void updateStudent(Student st) {
	    stdRepo.save(st);
	}
	
	public void deleteStudent(int roll) {
		stdRepo.deleteById(roll);
	}
	
	
}





