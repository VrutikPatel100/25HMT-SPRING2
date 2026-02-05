package com.bean;

import java.security.PrivateKey;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public class BatchBean {
	
	
	
//	@NotEmpty -- array 
//	@Digits   -- 0-9
//	@Email	  --  XX@XX 		XX@XX.XX
//	@NegativeOrZero
//	@Negative
//	@Positive
//	@PositiveOrZero

	private Integer batchId;
	
	@NotBlank(message="please enter batch name")
	private String batchName;
	
	@NotBlank(message="please enter subject name")
	private String subjectName;
	
	@NotBlank(message="please enter valid faculty name")
	@Pattern(regexp = "[a-za_z]+" ,message = "Please Enter Valid Faculty Name")
	private String facultyName;

	@Min(value = 2,message="hours should be greater or equals 2")
	@Max(value=5,message="max hours can be 5")
	@NotNull(message="please enter total hours")
	private Integer totalHours;

	
	
	public Integer getBatchId() {
		return batchId;
	}

	public void setBatchId(Integer batchId) {
		this.batchId = batchId;
	}

	public String getBatchName() {
		return batchName;
	}

	public void setBatchName(String batchName) {
		this.batchName = batchName;
	}

	public String getSubjectName() {
		return subjectName;
	}

	public void setSubjectName(String subjectName) {
		this.subjectName = subjectName;
	}

	public String getFacultyName() {
		return facultyName;
	}

	public void setFacultyName(String facultyName) {
		this.facultyName = facultyName;
	}

	public Integer getTotalHours() {
		return totalHours;
	}

	public void setTotalHours(Integer totalHours) {
		this.totalHours = totalHours;
	}
		
}
