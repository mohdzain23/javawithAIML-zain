package com.first.controller;



@Controller
public class HomeColntroller {
	@GetMapping("/home")
	public String home() {
		return "home";
		
	}

}
