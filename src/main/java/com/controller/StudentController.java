package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.bean.BatchBean;
import com.bean.StudentBean;
import com.dao.BatchDao;
import com.dao.StudentDao;

@Controller
public class StudentController {
	
	@Autowired
	StudentDao studentDao;

	@GetMapping("/Studnt")
	public String student() {
		return "Student";
	}

	@PostMapping("/Studentinfo")
	public String studentinfo(@Validated StudentBean studentBean, BindingResult result, Model model) {

		System.out.println("FIRST NAME :- "+studentBean.getFirstName());
		System.out.println("EMAIL :- "+studentBean.getEmail());
		System.out.println("PASSWORD :- "+studentBean.getPassword());
		System.out.println("GENDER :- "+studentBean.getGender());
		System.out.println("ADDRESS :- "+studentBean.getAddress());
		System.out.println("HOBBY :- "+studentBean.getHobby());
		System.out.println("CITY :- "+studentBean.getCity());
		System.out.println("PINCODE :- "+studentBean.getPincode());
		
		
		if (result.hasErrors()) {
			model.addAttribute("result", result);
			return "Student";
		} else {
			

			
			//db insert
			
			studentDao.addStudent(studentBean);
			
			model.addAttribute("student",studentBean);
			return "redirect:/studentInfo";
		}
	
	}
	
	
	
	@GetMapping("studentInfo")
	public String studentInfo(Model model) {
		
		List<StudentBean> allStudent = studentDao.getAllstudent();
		
		model.addAttribute("allStudent",allStudent);
		
		return "StudentInfo";
	}
	
	
	@GetMapping("/deleteStudent")
	public String deleteStudent(Integer studentId) {
	    studentDao.deleteStudent(studentId);
	    return "redirect:/studentInfo";
	}
	
	
	@GetMapping("viewStudent")
	public String viewStudent(Integer studentId,Model model) {
		
		StudentBean student = studentDao.getStudentById(studentId);
		model.addAttribute("student",student);
		return"ViewStudent";
	}
	
	
	@GetMapping("editStudent")
	public String editStudent(Integer studentId,Model model ) {
		StudentBean student = studentDao.getStudentById(studentId);
		model.addAttribute("student",student);
		
		return"EditStudent";
	}
	
	
	@PostMapping("/updateStudent")
	public String updateStudent(@Validated StudentBean studentBean,BindingResult result,Model model) {
		
		if(result.hasErrors()) {
			model.addAttribute("studentBean", studentBean);
			model.addAttribute("result",result);
			return"EditStudent";
			
		}else {
			
		studentDao.updateStudent(studentBean);
		return"redirect:/studentInfo?studentId="+ studentBean.getStudentId();
		
		}
	}
	

	
	
	
	
	
	
	
	
	
}

