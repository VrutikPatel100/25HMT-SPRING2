package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class SessionController {

	
	@GetMapping("/Signup")
	public String Signup() {
		return "Signup";
	}
	
	
	/*first method --------------------------------------------------------------------------*/
	
//@PostMapping("/saveuser")
//	
//	public String saveuser(String email,String password)
//	{
//		System.out.println(email);
//		System.out.println(password);
//		return"Login";
//	}
	
	
	/*second method -------------------------------------------------------------------------*/
	
	@PostMapping("/saveuser")
	public String saveuser(com.bean.UserBean UserBean) {
		
		System.out.println(UserBean.getFirstName());
		System.out.println(UserBean.getLastName());
		System.out.println(UserBean.getEmail());
		System.out.println(UserBean.getPassword());
		return "Login";
	}
	
//	
	
	
	
	
	
	
	
	
}
