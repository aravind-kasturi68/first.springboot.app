package com.springboot.first.app;
 
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldController {
	
	//get HTTP request
	//https://localhost:8080/hello-world

	@GetMapping("/hello-world")    // for rest Api
	public String helloWorld() {
		return "Hello WOrld";
	}
	

}
