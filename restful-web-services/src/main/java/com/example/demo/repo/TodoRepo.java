package com.example.demo.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.dto.Todo;

@Repository
public interface TodoRepo extends JpaRepository<Todo, Long> {

}
