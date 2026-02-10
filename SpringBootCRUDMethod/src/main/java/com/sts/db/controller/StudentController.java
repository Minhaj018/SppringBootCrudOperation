package com.sts.db.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.sts.db.entity.Student;
import com.sts.db.service.StudentService;

@RestController
public class StudentController {
     
	
	StudentService stdService;
	
	//Dependency injection.....
	public StudentController(StudentService stdService) {
		this.stdService = stdService;
	}
	
	@PostMapping("/create")
	public String create(@RequestBody Student st) {
		stdService.createStudent(st);
		return "Student is Saved..";
	}
	
	@GetMapping("/get/{roll}")
    public Student get(@PathVariable int roll) {
	  return stdService.getStudent(roll);
	}
    
	@GetMapping("/getall")
    public List<Student> getAll() {
	   return stdService.getAllStudent();
	}
    
	@PutMapping("/update/{roll}")
    public String update(@PathVariable int roll, @RequestBody Student st) {
	 st.setRoll(roll);
	 stdService.updateStudent(st);
	 return "Student is Updated";
	}
    
	@DeleteMapping("/delete/{roll}")
    public String delete(@PathVariable int roll) {
		 stdService.deleteStudent(roll);
		 return "Student is Deleted";
	}
}
