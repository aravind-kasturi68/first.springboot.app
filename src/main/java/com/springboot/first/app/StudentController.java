package com.springboot.first.app;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
	
	@GetMapping("/student")
	public Student getStudent() {
		return new Student("Aravind","Kasturi");
		
	}
	@GetMapping("/Students")
	public List<Student> getStudents(){
		List<Student> students = new ArrayList<>();
		students.add(new Student("Aravind","Kasturi"));
		students.add(new Student("Srinivasa Rao","Kasturi"));
		students.add(new Student("Subhashini","Kasturi"));
		students.add(new Student("Anogna","Kasturi"));
		return students;
	}
}
