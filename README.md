# Task Manager

Spring BootとPostgreSQLを使用して開発したタスク管理アプリケーションです。

タスクの登録・編集・削除をはじめ、検索やステータスによる絞り込みなど、日常的なタスク管理に必要な機能を実装しています。

## 主な機能

- タスクの新規登録
- タスクの編集・削除
- タスクの完了・未完了の切り替え
- タスク名による検索
- ステータスによる絞り込み
- 優先度の設定
- 期限日の設定
- ページネーション

## スクリーンショット

### タスク一覧画面

![タスク一覧画面](docs/images/task-list.png)

## 使用技術

| 分類 | 技術 |
|---|---|
| バックエンド | Java 23 / Spring Boot |
| フロントエンド | HTML / Thymeleaf / JavaScript |
| データベース | PostgreSQL 16 |
| バージョン管理 | Git / GitHub |
| 開発環境 | Eclipse |
| サーバー環境 | Ubuntu 24.04 |

## データベース

PostgreSQLを使用してタスク情報を管理しています。

主な管理項目：

- タスクID
- タスク名
- 説明
- 完了状態
- 優先度
- 期限日

## 開発で取り組んだこと

- Spring Bootを使用したWebアプリケーションの開発
- Spring Data JPAによるデータベース操作
- Thymeleafを使用した画面表示
- PostgreSQLとのデータベース接続
- GitHubのブランチ・Pull Requestを利用したバージョン管理
- Ubuntuサーバー上でのデータベース環境構築

## 今後の学習・改善予定

- JavaScriptによる画面操作の実装
- Fetch APIを利用した非同期通信
- JavaScriptとSpring Bootの連携
- アプリケーションの操作性・画面デザインの改善

## 開発状況

- [x] Spring Bootによる基本機能の実装
- [x] PostgreSQLとの連携
- [x] タスクの登録・編集・削除
- [x] 検索・絞り込み・ページネーション
- [x] GitHubを利用したバージョン管理
- [ ] JavaScriptによる画面操作の学習・実装
- [ ] Fetch APIによる非同期通信
