package com.example.taskmanager;

import java.util.List;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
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
	public String listTasks(
		@RequestParam(required = false, defaultValue = "") String keyword,
		@RequestParam(required = false, defaultValue = "all") String status, Model model) {
		
		List<Task> tasks = taskService.searchTask(keyword, status);	// タスクリスト
		
		// HTMLに渡す
		model.addAttribute("tasks", tasks);
		model.addAttribute("keyword", keyword);
		model.addAttribute("status", status);
		
		return "tasks";
	}
	
	// 編集画面を開く
	@GetMapping("/tasks/{id}/edit")
	public String editTask(@PathVariable Long id, Model model) {
		Task task = taskService.findById(id);
		model.addAttribute("task", task);
		return "task-edit";
	}
	
	// タスクを登録
	@PostMapping("/tasks")
	public String createTask(@ModelAttribute Task task) {
		taskService.save(task);
		return "redirect:/tasks";
	}
	
	// タスクを更新
	@PostMapping("/tasks/{id}")
	public String updateTask(@PathVariable Long id, @ModelAttribute Task formTask) {
		Task task = taskService.findById(id);
		
		task.setTitle(formTask.getTitle());	// 新しいタスク名を登録
		task.setDescription(formTask.getDescription());	// 新しい説明文を登録
		task.setDueDate(formTask.getDueDate());	// 新しい期限日を登録
		task.setPriority(formTask.getPriority());	// 新しい優先度を登録
		
		taskService.save(task);	// DBの更新
		
		return "redirect:/tasks";
	}
	
	// タスクを削除
	@PostMapping("/tasks/{id}/delete")
	public String deleteTask(@PathVariable Long id) {
		taskService.deleteById(id);
		return "redirect:/tasks";
	}
	
	// 完了状態の切り替え
	@PostMapping("/tasks/{id}/toggle")
	public String tggleCompleted(@PathVariable Long id) {
		taskService.toggleCompleted(id);
		return "redirect:/tasks";
	}
}
