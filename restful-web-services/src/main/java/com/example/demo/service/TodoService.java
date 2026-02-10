package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.dto.Todo;
import com.example.demo.repo.TodoRepo;

@Service
public class TodoService {
	
	@Autowired
	private TodoRepo repo;
	
	/*
	 INSERT INTO todo (user_name, description, target_date, is_done) VALUES
('alice', 'Complete Java assignment', '2026-02-12', false),
('bob', 'Prepare presentation slides', '2026-02-14', true),
('charlie', 'Buy groceries', '2026-02-10', false),
('alice', 'Read Spring Boot documentation', '2026-02-20', false),
('david', 'Fix login bug', '2026-02-08', true);
	 */
	
	public List<Todo> findAll() {
		return repo.findAll();
	}

	public Todo save(Todo todo) {
		if(todo.getId()==-1 || todo.getId()==0) {
			Todo t = new Todo();
			t.setDescription(todo.getDescription());
			t.setIsDone(todo.getIsDone());
			t.setTargetDate(todo.getTargetDate());
			t.setUserName(todo.getUserName());
			repo.save(t);
		} else {
			repo.save(todo);
		}
		return todo;
	}
	
	public Todo deleteById(long id) {
		Todo t = repo.findById(id).get();
		repo.deleteById(id);
		return t;
	}

	public Todo findById(long id) {
		return repo.findById(id).get();
	}
	
}