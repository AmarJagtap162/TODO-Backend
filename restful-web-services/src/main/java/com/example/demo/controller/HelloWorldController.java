package com.example.demo.controller;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.HelloWorldBean;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api")
public class HelloWorldController {

	@GetMapping("/hello-world")
	public String helloWorld() {
		return "hello-world";
		
	}
	
	@GetMapping("/hello-world-bean")
	public HelloWorldBean helloWorldd() {
	//	throw new RuntimeException("error occured");
		return new HelloWorldBean("hello-world");
		
	}
	
	@GetMapping("/hello-world/{name}")
	public HelloWorldBean pathVariableExample(@PathVariable String name) {
		return new HelloWorldBean(String.format("hello %s", name));
		
	}
}
