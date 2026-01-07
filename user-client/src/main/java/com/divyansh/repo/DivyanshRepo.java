package com.divyansh.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.divyansh.model.Divyansh;


@Repository
public interface DivyanshRepo extends JpaRepository<Divyansh, Long> {


}
