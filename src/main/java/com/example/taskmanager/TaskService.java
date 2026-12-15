package com.example.taskmanager;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class TaskService {
	private final TaskRepository taskRepository; // タスクリポジトリ
	private final Sort sort = Sort.by(Sort.Direction.ASC, "id");
	
	// リポジトリの利用を宣言
	public TaskService(TaskRepository taskRepository) {
		this.taskRepository = taskRepository;
	}
	
/*	// 閲覧機能(タスク一覧取得)、ID昇順に統一(#19の変更により不要になった)
	public List<Task> findAll(){
		return taskRepository.findAll(sort);
	}
*/
	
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
	public Page<Task> searchTask(String title, String status, int page) {
		
		// 1ページ当たり10件、ID昇順で取得
		Pageable pageable = PageRequest.of(page, 10, sort);
		switch(status) {
			case "all":
				if(title.isBlank()) {
					// ステータスすべて且つ検索ワードなし
					return taskRepository.findAll(pageable);
				} else {
					// ステータスすべて且つ検索ワードあり
					return taskRepository.findByTitleContaining(title, pageable);
				}
			case "completed":
				if(title.isBlank()) {
					// ステータス完了且つ検索ワードなし
					return taskRepository.findByCompletedTrue(pageable);
				} else {
					// ステータス完了且つ検索ワードあり
					return taskRepository.findByTitleContainingAndCompletedTrue(title, pageable);
				}
			case "incomplete":
				if(title.isBlank()) {
					// ステータス未完了且つ検索ワードなし
					return taskRepository.findByCompletedFalse(pageable);
				} else {
					// ステータス未完了且つ検索ワードあり
					return taskRepository.findByTitleContainingAndCompletedFalse(title, pageable);
				}
		}
		// 例外の場合すべてのタスク一覧を返す
		return taskRepository.findAll(pageable);
	}
}
