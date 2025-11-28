package com.pushNotification.controller;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/home")
public class HomeController {

	// it has public access
	@GetMapping("/welcome")
	public String welcome() {
		return "welcome to spring project";
	}

	@GetMapping("/about")
	public String about() {
		return "welcome to about";
	}

	@GetMapping("/contact")
	public String contact() {
		return "welcome to contact";
	}


	@GetMapping("/getData")
	public String getData(HttpSession session, HttpServletRequest request) {

		if (session.getId().equals(request.getSession().getId())) {
			return "both are giving same value";
		}
		String string = request.getSession().getId() +  " spring security demo" + session.getId();
		return string;
	}

}
