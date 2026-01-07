package com.divyansh.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.divyansh.model.Divyansh;
import com.divyansh.service.DivyanshService;



@RestController
@RequestMapping("/divyansh")
public class DivyanshController {

@Autowired
private DivyanshService divyanshService;
 @PostMapping("/save")
public Divyansh saveData(@RequestBody Divyansh dh) {
	return divyanshService.save(dh);
 }	
@GetMapping("/getbyid")
public Divyansh getDivyansh(@RequestParam("id")Long id) {
Optional<Divyansh>result=divyanshService.getDataById(id);
Divyansh dh=null;
if(result.isPresent()) {
	dh=result.get();
}
return dh;
}
@GetMapping("/all")
public List<Divyansh>getDataAll(){
List<Divyansh>result=divyanshService.getDataAll();
return result;
}
@PutMapping("/update")
public String updateData(@RequestBody Divyansh dh) {
String result=null;
Long id=dh.getId();
if(id!=null) {
divyanshService.getDataAll();
result="data update successfully";
}
return result;
}
@DeleteMapping("/delete")
public String deleteDivyansh(@RequestParam("id")Long id) {
	return divyanshService.deleteData(id);
}
}


