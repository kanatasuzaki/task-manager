/*task-managerを操作するためのJavaScript*/
const taskList = document.querySelector("#task-list");	// タスク一覧を取得
const taskItems = taskList.querySelectorAll("li");	// タスクの件数を取得

// タスク件数表示欄のpタグid取得
const taskCount = document.querySelector("#task-count");
const completedCount = document.querySelector("#completed-count");
const incompleteCountElement = document.querySelector("#incomplete-count");

// フィルタリングボタン
const showAllButton = document.querySelector("#show-all");
const showCompletedButton = document.querySelector("#show-completed");
const showIncompleteButton = document.querySelector("#show-incomplete");

// JavaScriptでタスクを追加する入力フォームとボタン取得
const jsTaskInput = document.querySelector("#js-task-input");
const jsTaskAddButton = document.querySelector("#js-task-add");

// 全てのタスクを取得
function getAllTasks(){
	return taskList.querySelectorAll(".task-item");
}

// タスク件数を表示する
function updateTaskCounts(){
	const allTasks = getAllTasks();	// すべてのタスクを取得
	const completedLabels = taskList.querySelectorAll(".completed-label");	// 完了済みタスクを取得
	const incompleteCount = allTasks.length - completedLabels.length;	// 未完了タスクを取得

	if(allTasks.length === 0){
		// タスクがない場合
		taskCount.textContent = "タスクはありません";
	} else {
		// タスクがある場合
		taskCount.textContent = `現在のタスク件数：${allTasks.length}件`;
	}
	completedCount.textContent = `完了済み：${completedLabels.length}件`;	// 完了済みの件数表示
	incompleteCountElement.textContent = `未完了：${incompleteCount}件`;	// 未完了の件数表示
};

// タスクの表示・非表示を切り替える(フィルタリング機能)
function showTasks(status) {
	const allTasks = getAllTasks();
    allTasks.forEach(task => {
        const completedLabel = task.querySelector(".completed-label");

        if (status === "all") {
			// すべてのステータスを表示
            task.hidden = false;
        } else if (status === "completed") {
			// 未完了のタスクを非表示
            task.hidden = !completedLabel;
        } else if (status === "incomplete") {
			// 完了のタスクを非表示
            task.hidden = completedLabel !== null;
        }
    });
	// 表示中のタスク件数を取得
	const visibleCount = allTasks.length > 0
	    ? [...allTasks].filter(task => !task.hidden).length
	    : 0;

	taskCount.textContent = `現在のタスク件数：${visibleCount}件`;
};

// allボタンを押したとき
showAllButton.addEventListener("click", () => {
    localStorage.setItem("taskStatus", "all");
	showTasks("all");
});
// completedボタンを押したとき
showCompletedButton.addEventListener("click", () => {
    localStorage.setItem("taskStatus", "completed");
	showTasks("completed");
});
// incompleteボタンを押したとき
showIncompleteButton.addEventListener("click", () => {
	localStorage.setItem("taskStatus", "incomplete");
	showTasks("incomplete");
});

// 未完了のタスクにクラス属性を付与
getAllTasks().forEach(task => {
    const completedLabel = task.querySelector(".completed-label");	// 完了状態を確認
	// completedLabel === nullと同じ
    if (!completedLabel) {
		// 完了表示がないものにクラスincomplete-taskを追加する
        task.classList.add("incomplete-task");
    } else {
		task.classList.remove("incomplete-task");
	}
});

// 完了タスクの背景色をlightgreenにする
function updateCompletedTaskStyles(){
	const completedLabels = taskList.querySelectorAll(".completed-label");
	completedLabels.forEach(label => {
	    label.parentElement.style.backgroundColor = "lightgreen";
	});
};

// 追加ボタンがクリックされたときの処理
jsTaskAddButton.addEventListener("click", () => {
    // 入力されたタスク名を取得
    const taskName = jsTaskInput.value.trim();
    // 空欄の場合は処理を終了
    if (taskName === "") {
        return;
    }
    // 新しいli要素を作成
    const newTask = document.createElement("li");
    newTask.textContent = taskName;	// タスク名を設定
	// ステータス追加
	newTask.classList.add("incomplete-task");
	const completeButton = document.createElement("button"); // ステータス変更ボタン
	completeButton.textContent = "完了にする";
	// 削除ボタンを作成
	const deleteButton = document.createElement("button");
	deleteButton.textContent = "削除";
	// タスク一覧に追加
	newTask.appendChild(completeButton);
	newTask.appendChild(deleteButton);
	newTask.classList.add("task-item");
    taskList.appendChild(newTask);
	jsTaskInput.value = "";	// 入力欄を空にする
	updateTaskCounts();	// タスク件数を更新
	
	// 完了・未完了の切り替え機能
	// ステータス変更ボタンをクリックしたときの処理
	completeButton.addEventListener("click", () => {
		const completedLabel = newTask.querySelector(".completed-label");	// 完了クラスを取得
		const status = localStorage.getItem("taskStatus") || "all";	// フィルターのステータス取得
		if (completedLabel) {
			// 未完了に切り替え
		    completedLabel.remove();
		    newTask.classList.add("incomplete-task");
		    newTask.style.backgroundColor = "";
		    completeButton.textContent = "完了にする";
		} else {
			// 完了に切り替え
		    const label = document.createElement("span");
		    label.classList.add("completed-label");
		    label.textContent = "(完了)";
			
			// completeButtonの直前にlabelを追加する
		    newTask.insertBefore(label, completeButton);
		    newTask.classList.remove("incomplete-task");
		    newTask.style.backgroundColor = "lightgreen";	// css適用
			
		    completeButton.textContent = "未完了に戻す";	// ボタンの表記切り替え
		}
		showTasks(status);
		updateTaskCounts();
	});
	
	// 削除ボタンをクリックしたときの処理
	deleteButton.addEventListener("click", () => {
		newTask.remove();
		updateTaskCounts();
	});
    
});

// ページ取得
updateTaskCounts();
updateCompletedTaskStyles();
showTasks(localStorage.getItem("taskStatus") || "all");

/* 背景色の変更学習用
const toggleButton = document.querySelector("#toggle-button");
const toggleTarget = document.querySelector("#toggle-target");

toggleButton.addEventListener("click", () => {
	if(toggleTarget.classList.contains("highlight")){
		console.log("highlightクラスが付いています");
	} else {
		console.log("highlightクラスが付いていません");
	}
	// ボタンのクリックに応じてtoggleTargetにhghlightクラスを付与・解除を行う
    toggleTarget.classList.toggle("highlight");
});
*/