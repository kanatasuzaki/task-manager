/*JavaScriptの学習用ファイル*/

const pageTitle = document.querySelector("#page-title");
const changeButton = document.querySelector("#change-button");

const message = document.querySelector("#message");
const toggleButton = document.querySelector("#toggle-button");

const taskInput = document.querySelector("#task-input");
const addButton = document.querySelector("#add-button");
const result = document.querySelector("#result");

//const tasks = ["Javaの勉強", "JavaScriptの勉強", "GitHubの勉強"];	// 配列

/*
// ボタンをクリックした場合のタイトル変更処理
function changeTitle() {
    if (pageTitle.textContent === "タスク一覧") {
        pageTitle.textContent = "JavaScriptから変更しました！";
    } else {
        pageTitle.textContent = "タスク一覧";
    }
}
// クリックイベントの監視
changeButton.addEventListener("click", changeTitle);

// 表示・非表示の切り替え処理
function toggleMessage() {
    if (message.hidden) {
        message.hidden = false;
        toggleButton.textContent = "文章を隠す";
    } else {
        message.hidden = true;
        toggleButton.textContent = "文章を表示";
    }
}
// クリックイベントの監視
toggleButton.addEventListener("click", toggleMessage);

// フォームに入力された値の確認
function showTask() {
	const taskName = taskInput.value.trim();	// 先頭と末尾に空白がある場合取り除く
	
	if(taskInput.value === ""){
		result.textContent = "タスク名を入力してください";
	} else {
		result.textContent = taskName;
	}
}

addButton.addEventListener("click", showTask);

tasks.push("PostgreSQLの勉強");	// 配列の末尾に要素を追加
//tasks.pop();	// 配列の末尾の要素を削除
//let taskList = "";

for (const task of tasks) {
	if(task.includes("勉強")){
    	taskList += task + " / ";
	}
}
//result.textContent = taskList;
// filter()関数の使い方
// 条件に一致するすべての要素を配列で返す
const studyTasks = tasks.filter(function(task) {
    return task.includes("勉強");
});

// map()関数の使い方
// 元の配列を直接変更せず加工した新しい配列を返す
//result.textContent = studyTasks;
/*
const displayTasks = tasks.map(function(task) {
    return "【学習予定】" + task;
});
*/

// アロー関数の使い方
// 引数 => 実行する処理 という書き方
/*
const displayTasks = tasks.map(task => {
    return "【学習予定】" + task;
});
*/
/*
const displayTasks = tasks.map(task => "【学習予定】" + task);
result.textContent = displayTasks;
*/

// オブジェクト
const tasks = [
	{
		id: 1,
		title: "javaScriptの勉強",
		completed: false
	},
	{
		id: 2,
		title: "Javaの勉強",
		completed: true
	},
	{
		id: 3,
		title: "Githubの勉強",
		completed: false
	}
];
// オブジェクトの要素を表示
// result.textContent = tasks.title;

// オブジェクト内のプロパティの値を変更
tasks.completed = true;
// result.textContent = tasks.completed;

// オブジェクトにプロパティを追加する
tasks.priority = "高";
//result.textContent = tasks.priority;

// オブジェクト配列の特定のオブジェクトの要素を表示
//result.textContent = tasks[2].title;

// オブジェクト配列を繰り返し処理で扱う方法
let taskList = "";
for(const task of tasks){
	if(task.completed === false){
		taskList += task.title + "/";
	}
}
//result.textContent = taskList;

// find()関数の使い方
// 条件に一致する最初の要素のみを取得する
const targetTask = tasks.find(task => task.id === 2);	// id=2のタスクオブジェクトだけ取得
//result.textContent = targetTask.title;

// some()関数の使い方
// 条件に一致する要素が1つでもあるか調べて真偽値を返す
const hasCompletedTask = tasks.some(task => task.completed === true);	// 完了状態がtrueのものを取得して判定する
result.textContent = hasCompletedTask;

// every()関数の使い方
// すべての要素が条件に一致する場合trueを返す
const allCompleted = tasks.every(task => task.completed === true);	// 全ての要素の完了フラグがtrueか判定する
result.textContent = allCompleted;

// forEach()関数の使い方
// 配列の要素を1つずつ取り出して指定の処理を実行する
result.textContent = "";
tasks.forEach(task => {result.textContent += task.title + "\n";});

// reduce()関数の使い方
// 配列の要素を順番に処理して最終的に１つにまとめる
const numbers = [30, 10, 20];
const total = numbers.reduce((sum, number) => {
	return sum+number;
},0);	// 0はsumに登録される初期値、乗算なら1とかを使う
result.textContent = total;

// reduce()の実践的処理として完了済みタスクを数える
// ?: 条件演算子 trueなら1 falseなら0を返している
const completedCount = tasks.reduce((count, task) => {
	return count + (task.completed === true ? 1:0);
}, 0);	// countの初期値を0にする
result.textContent = completedCount;

// sort()関数の使い方
// 配列の要素を並べ替える
numbers.sort((a, b) => a - b);	// a-bなら昇順、b-aなら降順
result.textContent = numbers.join(",");

// オブジェクト配列もidや日付、優先度などの特定のプロパティを用いて並べ替えが可能
tasks.sort((a, b) => b.id - a.id);
result.textContent = tasks.map(task => task.title).join(", ");

// localCompare()の使い方
// タイトルなど文字列のプロパティを比較して並べ替えできる
tasks.sort((a, b) => a.title.localeCompare(b.title));	// a-bと同じように昇順にする
result.textContent = tasks.map(task => task.title).join(", ");	// ローマ字の順番でソートされ表示する

// slice()関数の使い方
// 配列の一部を取り出すメソッド
//const fruits = ["りんご", "バナナ", "みかん", "ぶどう"];
//const selectedFruits = fruits.slice(1, 3);	// 要素の1番目～3番目の直前まで取り出す
//result.textContent = selectedFruits.join(",");
/*result.textContent =
	"取り出した配列：" + selectedFruits.join(", ") +
	" / 元の配列：" + fruits.join(", ");	// 元の配列はそのまま残っている
*/
// splice()関数の使い方
// 配列の要素の削除、追加、置換ができる
//fruits.splice(1, 2);	// 1番目の要素から2つ削除する (操作の開始位置(インデックス), 削除する要素数)
//result.textContent = fruits.join(", ");

// 要素の追加
//fruits.splice(1, 0, "いちご");	// 開始位置, 削除する要素数, 追加する要素
//result.textContent = fruits.join(", ");	// 開始位置にいちごが追加され、バナナの前にいちごが表示される

// 要素の置換
//fruits.splice(1, 1, "いちご");	// 開始位置, 削除する要素数, 追加する要素
//result.textContent = fruits.join(", ");	// バナナがいちごに置き換えられる

// includes()関数の使い方
// 配列の中に特定の値が存在するかを調べて真偽値を返す
//const hasBanana = fruits.includes("バナナ");	// 配列の中にバナナという値を探す あればtrue
//result.textContent = hasBanana;

// indexOf()関数の使い方
// 配列の中から指定した値を探して、何番目の要素にあるかを返す
//const position = fruits.indexOf("みかん");	// みかんという要素が何番目のインデックスかを調べる
//const position = fruits.indexOf("いちご");	// 存在しない場合は－1を返す
//result.textContent = position;

// unshift()関数の使い方
// 配列の先頭に要素を追加する
// push()との違いは末尾に追加するか先頭に追加するか
//fruits.unshift("さくらんぼ");	// 配列の先頭にりんごを追加する
//result.textContent = fruits.join(",");

// shift()関数の使い方
// 配列の先頭の要素を削除する
// pop()との違いは末尾を削除するか先頭を削除するか
//const removedFruit = fruits.shift();	// 削除した要素を戻り値として返すことができる(pop()も戻り値として返せる)
/*result.textContent =
    "削除した要素：" + removedFruit +
    " / 残った配列：" + fruits.join(", ");
*/
// join()関数の使い方
// 配列の要素をつなげて１つの文字列に置換する
//const fruitText = fruits.join(", ");	// ,区切りで要素をつなぐ
//result.textContent = fruitText;

// split()関数の使い方
// 文字列を指定した区切り文字で分割し、配列へと置換する
const fruitText = "りんご,バナナ,みかん";
const fruits = fruitText.split(",");
result.textContent = fruits.join(" / ");