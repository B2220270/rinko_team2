package com.example.trash.service.rekognition;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.auth.credentials.DefaultCredentialsProvider;
import software.amazon.awssdk.auth.credentials.ProfileCredentialsProvider;
import software.amazon.awssdk.core.SdkBytes;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.rekognition.RekognitionClient;
// VVVV インポートを変更 VVVV
import software.amazon.awssdk.services.rekognition.model.DetectCustomLabelsRequest;
import software.amazon.awssdk.services.rekognition.model.DetectCustomLabelsResponse;
import software.amazon.awssdk.services.rekognition.model.CustomLabel;
// ^^^^ インポートを変更 ^^^^
import software.amazon.awssdk.services.rekognition.model.Image;


import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Comparator;

// クラス名を変更（任意）
@Service
public class CustomRekognitionRequest {

    private final String projectVersionArn;

    @Autowired
    public CustomRekognitionRequest(@Value("${rekognition.projectVersionArn}") String projectVersionArn) {
        this.projectVersionArn = projectVersionArn;
    }

    public String detectTopLabel(InputStream uploadedImageStream) throws IOException {
        RekognitionClient rekognitionClient = RekognitionClient.builder()
                .region(Region.US_EAST_1) // モデルが存在するリージョンを指定
                .credentialsProvider(ProfileCredentialsProvider.create("customrekognition")) // デフォルトのプロファイルを使用
                .build();

        // InputStream → byte[] (この部分は変更なし)
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        int read;
        while ((read = uploadedImageStream.read(buffer)) != -1) {
            baos.write(buffer, 0, read);
        }
        byte[] imageBytes = baos.toByteArray();

        Image image = Image.builder()
                .bytes(SdkBytes.fromByteArray(imageBytes))
                .build();

        // VVVV リクエストの作成部分を変更 VVVV
        DetectCustomLabelsRequest request = DetectCustomLabelsRequest.builder()
                .image(image)
                .projectVersionArn(projectVersionArn) // 👈 使用するカスタムモデルのARNを指定
                .minConfidence(75F)
                .build();
        // ^^^^ リクエストの作成部分を変更 ^^^^

        // VVVV API呼び出しとレスポンス処理を変更 VVVV
        DetectCustomLabelsResponse result = rekognitionClient.detectCustomLabels(request);

        rekognitionClient.close();

        // 最も信頼度の高いカスタムラベル名を取り出す
        return result.customLabels().stream()
                .max(Comparator.comparing(CustomLabel::confidence))
                .map(CustomLabel::name)
                .orElse("No custom label found");
        // ^^^^ API呼び出しとレスポンス処理を変更 ^^^^
    }
}