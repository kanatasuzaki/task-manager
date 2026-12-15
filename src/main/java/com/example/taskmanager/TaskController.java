package com.example.taskmanager;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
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
		@RequestParam(required = false, defaultValue = "all") String status,
		@RequestParam(defaultValue = "0") int page,  Model model) {
		
		// ページ情報を含むタスク一覧を取得
		Page<Task> taskPage = taskService.searchTask(keyword, status, page);
		
		// HTMLに渡す
		model.addAttribute("tasks", taskPage.getContent());
		model.addAttribute("taskPage", taskPage);
		model.addAttribute("keyword", keyword);
		model.addAttribute("status", status);
		
		return "tasks";
	}
	
	// 編集画面を開く
	@GetMapping("/tasks/{id}/edit")
	public String editTask(
			@PathVariable Long id,
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "") String keyword,
			@RequestParam(defaultValue = "all") String status, Model model) {
		// 編集対象のタスクを1つだけ取得する
		Task task = taskService.findById(id);
		
		// HTMLにパラメータを渡す
		model.addAttribute("task", task);
		model.addAttribute("page", page);
		model.addAttribute("keyword", keyword);
		model.addAttribute("status", status);
		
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
	public String updateTask(
			@PathVariable Long id, 
			@ModelAttribute Task formTask,
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "") String keyword,
			@RequestParam(defaultValue = "all") String status,
			RedirectAttributes redirectAttributes) {
		
		Task task = taskService.findById(id);
		
		task.setTitle(formTask.getTitle());	// 新しいタスク名を登録
		task.setDescription(formTask.getDescription());	// 新しい説明文を登録
		task.setDueDate(formTask.getDueDate());	// 新しい期限日を登録
		task.setPriority(formTask.getPriority());	// 新しい優先度を登録
		
		taskService.save(task);	// DBの更新
		
		// リダイレクト先のURLにパラメータを渡す
		redirectAttributes.addAttribute("page", page);
		redirectAttributes.addAttribute("keyword", keyword);
		redirectAttributes.addAttribute("status", status);
		
		return "redirect:/tasks";
	}
	
	// タスクを削除
	@PostMapping("/tasks/{id}/delete")
	public String deleteTask(
			@PathVariable Long id,
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "") String keyword,
			@RequestParam(defaultValue = "all") String status,
			RedirectAttributes redirectAttributes) {
		// 指定IDのタスクを削除
		taskService.deleteById(id);
		
		// リダイレクト先のURLにパラメータを渡す
		redirectAttributes.addAttribute("page", page);
		redirectAttributes.addAttribute("keyword", keyword);
		redirectAttributes.addAttribute("status", status);
		
		return "redirect:/tasks";
	}
	
	// 完了状態の切り替え
	@PostMapping("/tasks/{id}/toggle")
	public String tggleCompleted(
			@PathVariable Long id,
			@RequestParam(defaultValue = "0") int page,
			@RequestParam(defaultValue = "") String keyword,
			@RequestParam(defaultValue = "all") String status,
			RedirectAttributes redirectAttributes) {
		// 指定したIDのタスクの完了・未完了を登録する
		taskService.toggleCompleted(id);
		
		// リダイレクト先のURLにパラメータを渡す
		redirectAttributes.addAttribute("page", page);
		redirectAttributes.addAttribute("keyword", keyword);
		redirectAttributes.addAttribute("status", status);
		
		return "redirect:/tasks";
	}
}
