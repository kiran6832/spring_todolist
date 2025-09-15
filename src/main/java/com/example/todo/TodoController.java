package com.example.todo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/todo")
public class TodoController {
	
	@Autowired
	private TodoService todoService;
	
	@PostMapping("/create")
	public String create(@RequestBody TodoDto todoDto){
		return todoService.createTodo(todoDto);
	}
	
	@PutMapping("/update/{id}")
	public String update(@PathVariable Long id,@RequestBody TodoDto tododto) {
		return todoService.updateTodo(id, tododto);
	}
	
	@GetMapping
	public List<Todo> getAll(){
		return todoService.getAlltodos();
	}
	
	@DeleteMapping("/delete/{id}")
	public String deleteTodoById(@PathVariable Long id) {
		return todoService.deleteTodo(id);
		
	}

}
