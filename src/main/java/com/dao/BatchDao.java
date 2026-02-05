package com.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.bean.BatchBean;

@Repository

public class BatchDao {

	@Autowired
	JdbcTemplate stmt;
	
	
	public void addBatch(BatchBean batchBean) {
		stmt.update("insert into batches (batchname,facultyname,subjectname,totalhours) values(?,?,?,?)",
				batchBean.getBatchName(),batchBean.getFacultyName(),batchBean.getSubjectName(),batchBean.getTotalHours());
		
		
	}
	
	public List<BatchBean> getAllBatch(){
		
		return stmt.query("select * from batches",new BeanPropertyRowMapper<>(BatchBean.class));
	}
	
	public void deleteBatch(Integer batchId) {
		stmt.update("delete from batches where batchid = ?",batchId);
	}
	
	public BatchBean getBatchById(Integer batchId) {
		return stmt.queryForObject("select * from  batches where batchId = ? ", new BeanPropertyRowMapper<>(BatchBean.class),batchId);
		
	}
	
	
	 public void updateBatch(BatchBean b) {
	        stmt.update(
	            "UPDATE batches SET batchname=?, facultyname=?, subjectname=?, totalhours=? WHERE batchid=?",
	            b.getBatchName(),
	            b.getFacultyName(),
	            b.getSubjectName(),
	            b.getTotalHours(),
	            b.getBatchId()
	        );

	 }

}
