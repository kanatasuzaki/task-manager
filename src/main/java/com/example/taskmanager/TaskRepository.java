package com.example.taskmanager;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TaskRepository extends JpaRepository<Task, Long> {
	// 継承したJpaRepositoryのメソッドを使用可能
	
	// 検索ワードあり且つすべてのタスク一覧取得
	List<Task> findByTitleContaining(String title, Sort sort);
	
	// 完了のタスク一覧取得
	List<Task> findByCompletedTrue(Sort sort);
	
	// 検索ワードあり且つ完了のタスク一覧取得
	List<Task> findByTitleContainingAndCompletedTrue(String title, Sort sort);
	
	// 未完了のタスク一覧取得
	List<Task> findByCompletedFalse(Sort sort);
	
	// 検索ワードあり且つ未完了のタスク一覧取得
	List<Task> findByTitleContainingAndCompletedFalse(String title, Sort sort);
}
