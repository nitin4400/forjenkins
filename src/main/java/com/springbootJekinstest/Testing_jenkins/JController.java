package com.springbootJekinstest.Testing_jenkins;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JController {
	@GetMapping("/hello")
	public String hello() {
		return "Hello, Jenkins!";
	}

}
