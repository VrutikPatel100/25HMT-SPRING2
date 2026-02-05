package com.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.bean.BookBean;

import jakarta.validation.constraints.NotBlank;

@Controller
public class BookController {

	
	@GetMapping("/newbook")
	public String newbook() {
		return"NewBook";
	}
	
	
	@PostMapping("/bookuser")
	public String bookuser(@Validated BookBean bookbean,BindingResult result,Model model) {
		
		
		System.out.println("BOOK NAME:-"+bookbean.getBookName());
		System.out.println("AUTHOR:-"+bookbean.getAuthor());
		System.out.println("PRICE:-"+bookbean.getPrice());
		System.out.println("RATING:-"+bookbean.getRating());
		
		
		if(result.hasErrors()) {
			model.addAttribute("result",result);
			return"NewBook";
		}else {
//		model.addAttribute("book",bookbean);
		
		return"BookList";
		}
	}
}


