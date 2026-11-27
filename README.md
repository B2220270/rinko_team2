# ゴミの分別をしよう！

ごみの分別を調べるための Web アプリです（チーム開発）。
撮影またはアップロードした画像を AWS の画像認識で解析し、分別方法を表示します。
画面は Java（Vaadin）で作成し、翻訳と多言語の早見表を備えています。

## 処理の流れ（マーク検索）

```mermaid
flowchart LR
    A[画像を撮影・アップロード] --> B[Rekognition<br>Custom Labels<br>ラベルを判定]
    B --> C[DynamoDB<br>分類と分別方法を検索]
    C --> D[Amazon Translate<br>必要に応じて翻訳]
    D --> E[結果を表示]
```

## 主な機能

| 機能 | 内容 |
| --- | --- |
| マーク検索 | カスタムモデルで画像のラベルを判定し、分類と分別方法を表示（千歳のデータを検索） |
| 画像検索 | Amazon Rekognition の標準モデルで、画像に写っているものを判定 |
| 分別ラベル検索 | カスタムモデルの判定結果（ラベル）を表示 |
| 早見表 | 分別早見表の PDF を表示（日本語・英語・韓国語・中国語の簡体字と繁体字） |
| 多言語対応 | 画面の文言は翻訳ファイル、判定結果は Amazon Translate で翻訳 |

## 技術的なポイント

- **2種類の画像認識**: 標準のラベル検出（`detectLabels`）と、カスタムモデル（`detectCustomLabels`）を使っています。
- **役割の分割**: 画面（`page`）、画像解析と翻訳（`service`）、データ検索（`dynamoDBMiyake`）を分けています。
- **翻訳のキャッシュ**: 同じ文章の翻訳結果を保存し、API の呼び出しを減らしています。
- **コンテナ化**: Docker のマルチステージビルドで、ビルド環境と実行環境を分けています。

## 使用技術

| 分類 | 技術 |
| --- | --- |
| 言語・フレームワーク | Java 21, Spring Boot 3.5.3, Vaadin 24.4.5 |
| AWS | Rekognition（Custom Labels を含む）, DynamoDB, Translate |
| 実行環境 | Docker |

## 今後の課題

- キーワード検索の結果表示（現在は入力画面のみ）
- 「ごみの出し方」の説明表示（現在は分類の選択のみ）

## 実行方法

### 必要なもの

- JDK 21
- AWS の認証情報（リージョンは `us-east-1`）。Rekognition と Translate は標準の認証情報、DynamoDB は `dynamodb` という名前のプロファイルを使います
- DynamoDB のテーブル `GarbageRules`（キー: `city`, `name` / 表示する項目: `name`, `category`, `instructions`）
- 起動中の Rekognition Custom Labels のモデル。`application.properties` の `rekognition.projectVersionArn` を自分のモデルの ARN に変更します

AWS の利用には料金がかかることがあります。

### 起動

```sh
./mvnw spring-boot:run
```

ブラウザで http://localhost:8080 を開きます。
`vaadin.productionMode=true` が設定されているため、起動に失敗する場合は `false` に変更してください。

Docker を使う場合は次のとおりです。コンテナに AWS の認証情報を渡す必要があります（`docker-compose.yml` のコメントを参照）。

```sh
docker build -t trashapplatest .
docker compose up
```
