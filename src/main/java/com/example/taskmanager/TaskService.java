package com.example.taskmanager;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class TaskService {
	private final TaskRepository taskRepository; // タスクリポジトリ
	
	// リポジトリの利用を宣言
	public TaskService(TaskRepository taskRepository) {
		this.taskRepository = taskRepository;
	}
	
	// 閲覧機能(タスク一覧取得)
	public List<Task> findAll(){
		return taskRepository.findAll();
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
}
