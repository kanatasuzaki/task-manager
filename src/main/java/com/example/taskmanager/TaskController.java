package com.example.taskmanager;

import java.util.List;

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
	
	// ブラウザからのアクセス時に実行
	@GetMapping("/tasks")
	public String listTasks(Model model) {
		List<Task> tasks = taskService.findAll();
		model.addAttribute("tasks", tasks);
		return "tasks";
	}
}
