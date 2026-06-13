# ビルドステージ
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app

# 依存関係のダウンロードを先に行い、キャッシュを活用する
COPY .mvn/ .mvn
COPY mvnw pom.xml ./
RUN ./mvnw dependency:go-offline

# アプリケーションのソースコードをコピー
COPY src/ src/

# Vaadinの本番プロファイルを有効にしてビルドを実行
RUN ./mvnw clean package -Pproduction -DskipTests

# 実行ステージ
FROM eclipse-temurin:21-jre
WORKDIR /app

# ビルドステージから生成されたJARファイルのみをコピー
COPY --from=build /app/target/trash-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
