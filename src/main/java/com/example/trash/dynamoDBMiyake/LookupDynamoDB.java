package com.example.trash.dynamoDBMiyake;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.auth.credentials.ProfileCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
import software.amazon.awssdk.services.dynamodb.model.*;

import java.util.HashMap;
import java.util.Map;



@Service
public class LookupDynamoDB {

    private final String tableName;
    private DynamoDbClient dynamoDbClient;

    public LookupDynamoDB(@Value("${dynamodb.tableName:GarbageRules}") String tableName) {
        this.tableName = tableName;
    }

    @PostConstruct
    public void init() {
        dynamoDbClient = DynamoDbClient.builder()
                .region(Region.US_EAST_1)
                .credentialsProvider(ProfileCredentialsProvider.create("dynamodb"))
                .build();
    }

    @PreDestroy
    public void close() {
        if (dynamoDbClient != null) {
            dynamoDbClient.close();
        }
    }

    public Map<String, String> lookupByLabel(String labelName) {

        Map<String, AttributeValue> expressionAttributeValues = new HashMap<>();
        expressionAttributeValues.put(":cityVal", AttributeValue.builder().s("千歳").build());

        // city は予約語の可能性があるのでエイリアスを使う
        Map<String, String> expressionAttributeNames = new HashMap<>();
        expressionAttributeNames.put("#ct", "city");

        QueryRequest queryRequest = QueryRequest.builder()
                .tableName("GarbageRules")
                .keyConditionExpression("#ct = :cityVal AND #nm = :nameVal")
                .expressionAttributeNames(Map.of(
                        "#ct", "city",
                        "#nm", "name"
                ))
                .expressionAttributeValues(Map.of(
                        ":cityVal", AttributeValue.builder().s("千歳").build(),
                        ":nameVal", AttributeValue.builder().s(labelName).build()
                ))
                .build();

        QueryResponse response = dynamoDbClient.query(queryRequest);

        Map<String, String> result = new HashMap<>();

        for (Map<String, AttributeValue> item : response.items()) {
            for (Map.Entry<String, AttributeValue> entry : item.entrySet()) {
                result.put(entry.getKey(), entry.getValue().s());
            }
        }

        return result;
    }
}