package com.example.taskmanager;

import java.util.List;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class TaskController {
	private final TaskService taskService;
	
	// タスクサービスの利用を宣言
	public TaskController(TaskService taskService) {
		this.taskService = taskService;
	}
	
	// タスク一覧を表示
	@GetMapping("/tasks")
	public String listTasks(Model model) {
		List<Task> tasks = taskService.findAll();
		model.addAttribute("tasks", tasks);
		return "tasks";
	}
	// タスクを登録
	@PostMapping("/tasks")
	public String createTask(@ModelAttribute Task task) {
		taskService.save(task);
		return "redirect:/tasks";
	}
}
