package com.example.taskmanager;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class TaskService {
	private final TaskRepository taskRepository; // タスクリポジトリ
	
	// リポジトリの利用を宣言
	public TaskService(TaskRepository taskRepository) {
		this.taskRepository = taskRepository;
	}
	
	// 閲覧機能(タスク一覧取得)、ID昇順に統一
	public List<Task> findAll(){
		return taskRepository.findAll(
				Sort.by(Sort.Direction.ASC, "id")
				);
	}
	
	// 閲覧機能(ID指定されたタスクを取得)
	public Task findById(Long id) {
		return taskRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("指定されたタスクが見つかりません"));
	}
	
	// 保存機能(タスクの保存)
	public Task save(Task task) {
        return taskRepository.save(task);
    }
	
	// 削除機能(指定したidのタスクを削除)
	public void deleteById(Long id) {
        taskRepository.deleteById(id);
    }
	
	// 完了状態切り替え機能
	public void toggleCompleted(Long id) {
		Task task = findById(id);	// タスク取得
		task.setCompleted(!task.isCompleted());	// 状態切り替え
		taskRepository.save(task);	// 保存
	}
	
	// タスク検索機能
	public List<Task> searchByTitle(String title){
		return taskRepository.findByTitleContaining(title);
	}
}
