package com.divyansh.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.divyansh.model.Divyansh;
import com.divyansh.repo.DivyanshRepo;


@Service
public class DivyanshService {
@Autowired
private DivyanshRepo divyanshRepo;

public Divyansh save(Divyansh dh) {
	
	return divyanshRepo.save(dh);
}

public Optional<Divyansh> getDataById(Long id) {

	return divyanshRepo.findById(id);
}

public List<Divyansh> getDataAll() {
	return divyanshRepo.findAll();
}
public Divyansh getData() {
	return ((DivyanshService) divyanshRepo).getData();
}

public String deleteData(Long id) {
divyanshRepo.deleteById(id);
	return "delete successfully";
}


}

