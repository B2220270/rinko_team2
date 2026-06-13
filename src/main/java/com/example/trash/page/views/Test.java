// Java - Vaadin 23でシンプルに動作するコード
package com.example.trash.page.views;

import com.example.trash.service.rekognition.CustomRekognitionRequest;
import com.example.trash.service.rekognition.ImageAnalysisService;
import com.vaadin.flow.component.ClickEvent;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextArea;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.component.upload.receivers.MemoryBuffer;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.StreamResource;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

@Route("customrekognitiontest")
public class Test extends VerticalLayout {

    private final ImageAnalysisService imageAnalyzerService;

    @Autowired
    public Test(ImageAnalysisService imageAnalyzerService) {
        this.imageAnalyzerService = imageAnalyzerService;

        Button analyzeButton = new Button("Analyze PET Label");
        TextArea resultArea = new TextArea("Analysis Result");
        resultArea.setWidthFull();
        resultArea.setHeight("300px");

        analyzeButton.addClickListener(event -> {
            Map<String, String> result = imageAnalyzerService.analyzeImage2();
            StringBuilder sb = new StringBuilder();
            result.forEach((key, value) -> sb.append(key).append(": ").append(value).append("\n"));
            resultArea.setValue(sb.toString());
        });

        add(analyzeButton, resultArea);
    }
}