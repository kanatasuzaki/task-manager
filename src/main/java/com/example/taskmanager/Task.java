package com.example.taskmanager;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Task {
	// フィールド
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;	// タスクを識別する番号
	private String title;	// タスク名
	private String description;	// タスクの詳細
	private boolean completed;	// 完了状態
	private LocalDate dueDate;	// 期限日
	private String priority;	// 優先度
	
	// コンストラクタ
	public Task() {
	}
	
	// Getter・Setter
	public Long getId() {
	    return id;
	}

	public String getTitle() {
	    return title;
	}

	public void setTitle(String title) {
	    this.title = title;
	}

	public String getDescription() {
	    return description;
	}

	public void setDescription(String description) {
	    this.description = description;
	}

	public boolean isCompleted() {
	    return completed;
	}

	public void setCompleted(boolean completed) {
	    this.completed = completed;
	}
	
	public LocalDate getDueDate() {
		return dueDate;
	}
	
	public void setDueDate(LocalDate dueDate) {
		this.dueDate = dueDate;
	}
	
	public String getPriority() {
		return priority;
	}
	
	public void setPriority(String priority) {
		this.priority = priority;
	}
}
