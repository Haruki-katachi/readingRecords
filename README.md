# 読書記録アプリ

読んだ本の記録を行うアプリです。

- スクリーンショット：  
  トップ画面  
  ![img1](./doc/screenshot/img1.png)

  詳細表示画面  
   ![img2](./doc/screenshot/img2.png)

## 開発背景・目的

私の趣味がネット小説を読むことなので読んだ作品を記録するものを作ってみようと思い作成しました。

## 主な機能

- 記録の閲覧：読書記録を見ることができます。
- 記録の登録：読書記録を4つの項目を入力して登録できます。
  - 日付
  - タイトル
  - しおり（1からの好きな数字を入れることができます）
  - 自由記録（感想等を好きに入力できます）

## 使用技術

- バックエンド：Spring Framework、H2Database
- フロントエンド：HTML/CSS、Bootstrap

## 工夫した点

- **アカウント作成・編集フォーム**：フォームを新規・編集で使いまわしがきくようにしたり、パスワードのバリデーションを独自のものにしたりしました。

## ローカルでの起動方法

1. eclipse（WEB対応版）とSTSもしくはpleiades All in oneを導入

2. H2Databaseを導入

3. リポジトリをクローン

```bash
git clone https://github.com/Haruki-katachi/readingRecords.git
```

4. eclipseにインポート

5. H2Databaseを起動して組み込みモードで以下のJDBC_URLに接続

```
jdbc:h2:~/readingRecords
```

6. eclipseのbootダッシュボードからプロジェクトを右クリックで選択して実行

7. http://localhost:8080 にブラウザで接続
