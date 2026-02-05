package com.bean;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class StudentBean {

	
	private String studentId;
	
	@NotBlank(message="please enter firstname")
	private String firstName;
	
	@NotBlank(message="please enter email")
	private String email;
	
	@NotBlank(message="please enter password")
	private String password;
	
	@NotBlank(message="please enter gender")
	private String gender;
	
	@NotBlank(message="please enter address")
	private String address;
	
	@NotBlank(message="please enter hobby")
	private String hobby;
	
	@NotBlank(message="please enter city")
	private String city;
	
	@NotNull(message="please enter pincode")
	@Min(value = 111111,message="please enter valid value")
	@Max(value = 666666,message="please enter valid value")
	private Integer pincode;

	
	
	public String getStudentId() {
		return studentId;
	}

	public void setStudentId(String studentId) {
		this.studentId = studentId;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getHobby() {
		return hobby;
	}

	public void setHobby(String hobby) {
		this.hobby = hobby;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public Integer getPincode() {
		return pincode;
	}

	public void setPincode(Integer pincode) {
		this.pincode = pincode;
	}
	
	
	
	
	
	
	
	
	
}
