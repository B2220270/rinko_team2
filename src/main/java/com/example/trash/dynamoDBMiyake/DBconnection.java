package com.example.trash.dynamoDBMiyake;

import com.example.trash.service.rekognition.RekognitionRequest;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
import software.amazon.awssdk.services.dynamodb.model.*;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import software.amazon.awssdk.auth.credentials.ProfileCredentialsProvider;

public class DBconnection {
    public static void main(String[] args) {
        try (InputStream imageStream = new FileInputStream("your_image.jpg")) {  // ←画像ファイルパス
            String topLabel = new RekognitionRequest().detectTopLabel(imageStream);

            System.out.println("検出された最有力ラベル: " + topLabel);

            DynamoDbClient ddb = DynamoDbClient.builder()
                    .region(Region.US_EAST_1)
                    .credentialsProvider(ProfileCredentialsProvider.create("default"))
                    .build();

            GetItemRequest request = GetItemRequest.builder()
                    .tableName("GarbageRules")
                    .key(Map.of(
                            "city", AttributeValue.builder().s("千歳").build(),
                            "name", AttributeValue.builder().s(topLabel).build()
                    ))
                    .build();

            GetItemResponse response = ddb.getItem(request);

            if (response.hasItem()) {
                System.out.println("取得したアイテム: " + response.item());
            } else {
                System.out.println("データが見つかりませんでした");
            }
            ddb.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
