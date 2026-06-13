package com.example.trash.service.rekognition;

import com.example.trash.dynamoDBMiyake.LookupDynamoDB;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

@Service
public class ImageAnalysisService {

    private CustomRekognitionRequest rekognitionRequest;
    private LookupDynamoDB lookupDynamoDB;

    @Autowired
    public ImageAnalysisService(CustomRekognitionRequest rekognitionRequest, LookupDynamoDB lookupDynamoDB) {
        this.rekognitionRequest = rekognitionRequest;
        this.lookupDynamoDB = lookupDynamoDB;
    }

    public Map<String, String> analyzeImage(InputStream imageStream) throws IOException {
        String label = rekognitionRequest.detectTopLabel(imageStream);
        return lookupDynamoDB.lookupByLabel(label);
    }
    public Map<String, String> analyzeImage2(){
        return lookupDynamoDB.lookupByLabel("アルミ");
    }
}