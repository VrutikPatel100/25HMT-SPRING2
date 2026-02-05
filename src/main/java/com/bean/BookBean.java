package com.bean;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public class BookBean {

	
	@NotBlank(message="please enter bookname")
	private String bookName;
	
	@NotBlank(message="please enter author")
	@Pattern(regexp = "[a-zA-Z]+",message="please enter valid author")
	private String author;
	
	
	@Min(value = 1,message="please enter valid price")
	@Max(value=5000,message="max price can be 5000 ")
	@NotNull(message="please enter price")
	private String price;
	
	
	@Min(value = 1,message = "min value is 1")
	@Max(value=5,message="max value is 5")
	@NotNull(message="please enter rating")
	private String rating;
	public String getBookName() {
		return bookName;
	}
	public void setBookName(String bookName) {
		this.bookName = bookName;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public String getPrice() {
		return price;
	}
	public void setPrice(String price) {
		this.price = price;
	}
	public String getRating() {
		return rating;
	}
	public void setRating(String rating) {
		this.rating = rating;
	}
	
	
	
}
