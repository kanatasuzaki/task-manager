package com.example.taskmanager;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
	// 継承したJpaRepositoryのメソッドを使用可能
	
	// 検索ワードあり且つすべてのタスク一覧取得
	Page<Task> findByTitleContaining(String title, Pageable pageable);
	
	// 完了のタスク一覧取得
	Page<Task> findByCompletedTrue(Pageable pageable);
	
	// 検索ワードあり且つ完了のタスク一覧取得
	Page<Task> findByTitleContainingAndCompletedTrue(String title, Pageable pageable);
	
	// 未完了のタスク一覧取得
	Page<Task> findByCompletedFalse(Pageable pageable);
	
	// 検索ワードあり且つ未完了のタスク一覧取得
	Page<Task> findByTitleContainingAndCompletedFalse(String title, Pageable pageable);
}
