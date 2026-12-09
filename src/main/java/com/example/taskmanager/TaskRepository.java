package com.example.taskmanager;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
	// 継承したJpaRepositoryのメソッドを使用可能
	
	// タスク検索機能
	List<Task> findByTitleContaining(String title);
}
