package com.example.todo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TodoService {
	@Autowired
	public TodoRepository todorepo;
	
	public String createTodo(TodoDto tododto) {
		Todo todo=new Todo();
		todo.setName(tododto.getName());
		todo.setTaskName(tododto.getTaskName());
		todorepo.save(todo);
		return "todo created";
		
	}
	
	public List<Todo> getAlltodos(){
		return todorepo.findAll();
	}
	public String updateTodo(Long id,TodoDto tododto) {
		Todo todo=new Todo(id,tododto.getName(),tododto.getTaskName());
		todorepo.save(todo);
		return "todo updated";
		
	}
	
	public String deleteTodo(Long id) {
		todorepo.deleteById(id);
		return "todo deleted";
		
	}

}
