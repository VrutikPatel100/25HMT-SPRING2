package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;


@Controller
public class CalcController {

	@GetMapping("/InputCalc")
	public String InputCalc() {
		return "InputCalc";
	}
	
	@PostMapping("/CalcUser")
	public String CalcUser(Integer no1,Integer no2 , String choice,Model model) {
		
		Integer ans = 0;
		
		switch (choice) {
		case "add": 
			
			ans=no1+no2;
			break;
			
		case "sub": 
			
			ans=no1-no2;
			break;
			
		case "mul": 
			
			ans=no1*no2;
			break;
			
		case "div": 
			
			ans=no1/no2;
			break;
		}
		
	    
		
		model.addAttribute("ans",ans);
		
		
		return"OutputCalc";
		
		
	}
}
