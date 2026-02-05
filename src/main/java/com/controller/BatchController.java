package com.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.bean.BatchBean;
import com.dao.BatchDao;

@Controller
public class BatchController {

	
	@Autowired
	BatchDao batchDao;
	
	@GetMapping("/newbatch")
	public String newbatch() {
		return"NewBatch";
	}
	
	@PostMapping("/saveBatch")
	public String savebatch(@Validated BatchBean batchbean ,BindingResult result , Model model) {
		
		if(result.hasErrors()) {
			model.addAttribute("result",result);
			return "NewBatch";
		}else {
			
			//DB INSERT
			
			batchDao.addBatch(batchbean);
			model.addAttribute("batch",batchbean);
			
			return"redirect:/listBatch";
			
			
		}
		
	}
	
	@GetMapping("/listBatch")
	public String listBatch(Model model) {
		
		List<BatchBean> allBatch = batchDao.getAllBatch();
		
		model.addAttribute("allBatch",allBatch);
		
		return "ListBatch";
	}
	
	@GetMapping("/deleteBatch")
	public String deletebatch(Integer batchId) {
		batchDao.deleteBatch(batchId);
		return "redirect:/listBatch";
	}
	
	
	@GetMapping("viewBatch")
	public String viewBatch(Integer batchId,Model model) {
		BatchBean batch =  batchDao.getBatchById(batchId);
		model.addAttribute("batch", batch);
		return "ViewBatch";
	}
	
	@GetMapping("/editBatch")
    public String editBatch(Integer batchId, Model model) {
        model.addAttribute("batch", batchDao.getBatchById(batchId));
        return "EditBatch";
    }

    @PostMapping("/updateBatch")
    public String updateBatch(@Validated BatchBean batch,BindingResult result,Model model) {

        if (result.hasErrors()) {
            model.addAttribute("batch", batch);
            model.addAttribute("result", result);
            return "EditBatch";
        }

        batchDao.updateBatch(batch);
        return "redirect:/listBatch?batchId=" + batch.getBatchId();
    }

}
