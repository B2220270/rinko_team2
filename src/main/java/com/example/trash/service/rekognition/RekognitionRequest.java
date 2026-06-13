package com.example.trash.service.rekognition;

import org.springframework.stereotype.Service;
import software.amazon.awssdk.core.SdkBytes;
import software.amazon.awssdk.services.rekognition.RekognitionClient;
import software.amazon.awssdk.services.rekognition.model.*;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Comparator;
import software.amazon.awssdk.regions.Region;

@Service
public class RekognitionRequest {

    public String detectTopLabel(InputStream uploadedImageStream) throws IOException {
        RekognitionClient rekognitionClient = RekognitionClient.builder()
                .region(Region.US_EAST_1)
                .build();

        // InputStream → byte[]
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        byte[] buffer = new byte[1024];
        int read;
        while ((read = uploadedImageStream.read(buffer)) != -1) {
            baos.write(buffer, 0, read);
        }
        byte[] imageBytes = baos.toByteArray();

        // バイナリデータとして画像をRekognitionへ
        Image image = Image.builder()
                .bytes(SdkBytes.fromByteArray(imageBytes))
                .build();

        DetectLabelsRequest request = DetectLabelsRequest.builder()
                .image(image)
                .maxLabels(10)
                .minConfidence(75F)
                .build();

        DetectLabelsResponse result = rekognitionClient.detectLabels(request);

        rekognitionClient.close();

        // 最も信頼度の高いラベル名を取り出す
        return result.labels().stream()
                .max(Comparator.comparing(Label::confidence))
                .map(Label::name)
                .orElse("No label found");
    }
}