package com.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.bean.BatchBean;
import com.bean.StudentBean;

@Repository
public class StudentDao {
	
	@Autowired
	JdbcTemplate stmt;
	
	public void addStudent(StudentBean studentBean) {
		stmt.update(
				 "insert into students(firstname,email,password,gender,address,hobby,city,pincode) values(?,?,?,?,?,?,?,?)",				 
				 studentBean.getFirstName(),
				 studentBean.getEmail(),
				 studentBean.getPassword(),
				 studentBean.getGender(),
				 studentBean.getAddress(),
				 studentBean.getHobby(), 
				 studentBean.getCity(),
				 studentBean.getPincode()
				);
	}
	
 	public List<StudentBean> getAllstudent(){
		
 		return stmt.query("select * from students", new BeanPropertyRowMapper<>(StudentBean.class));
	}
 	
 	public void deleteStudent(Integer studentId) {
 		stmt.update("delete from students where studentId = ?",studentId);
 	}
 	
 	
 	public StudentBean getStudentById (Integer studentId) {
 		return stmt.queryForObject("select * from students where studentId =?", new BeanPropertyRowMapper<>(StudentBean.class),studentId);
 	}
 	
 	
 
 	public void updateStudent(StudentBean studentBean) {
 		stmt.update("update students set firstname=? , email=? , password=? , gender=? , address=? , hobby=? , city=? , pincode= ? where studentId = ?",
 				
 				studentBean.getFirstName(),
 				studentBean.getEmail(),
 				studentBean.getPassword(),
 				studentBean.getGender(),
 				studentBean.getAddress(),
 				studentBean.getHobby(),
 				studentBean.getCity(),
 				studentBean.getPincode(),
 				studentBean.getStudentId()
 				

 				);
 	}	
 	
 	
 	
 	
 	

}
