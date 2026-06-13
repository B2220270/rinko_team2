package com.example.trash.page.views;

import com.example.trash.service.rekognition.ImageAnalysisService;
import com.example.trash.service.translation.TranslationService;
import com.vaadin.flow.component.ClickEvent;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.notification.NotificationVariant;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.upload.Upload;
import com.vaadin.flow.component.upload.receivers.MemoryBuffer;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.StreamResource;
import org.springframework.beans.factory.annotation.Autowired;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;

@Route("analysis")
public class ImageAnalysisView extends VerticalLayout {

    private final ImageAnalysisService imageAnalysisService;
    private Paragraph resultText = new Paragraph();
    private Button analyzeButton = new Button();
    private final TranslationService translationService;

    private byte[] uploadedImageBytes;

    @Autowired
    public ImageAnalysisView(ImageAnalysisService imageAnalysisService, TranslationService translationService) {
        this.imageAnalysisService = imageAnalysisService;
        this.translationService = translationService;

        H1 title = new H1(getTranslation("📷分別ラベルで分析"));
        Paragraph description = new Paragraph(getTranslation("画像をアップロードするか、スマホで撮影してください。"));

        Image imagePreview = new Image();
        imagePreview.setMaxWidth("400px");
        imagePreview.setVisible(false);

        MemoryBuffer buffer = new MemoryBuffer();
        Upload upload = new Upload(buffer);
        upload.setAcceptedFileTypes("image/jpeg", "image/png");

        upload.addSucceededListener(event -> {
            try (InputStream inputStream = buffer.getInputStream()) {
                this.uploadedImageBytes = inputStream.readAllBytes();
                StreamResource resource = new StreamResource(event.getFileName(), () -> new ByteArrayInputStream(uploadedImageBytes));
                imagePreview.setSrc(resource);
                imagePreview.setVisible(true);

                analyzeButton.setEnabled(true);
                resultText.setText(getTranslation("画像が選択されました。ボタンを押して分析を開始してください。"));

            } catch (IOException e) {
                Notification.show(getTranslation("画像の読み込みに失敗しました。"), 3000, Notification.Position.MIDDLE)
                        .addThemeVariants(NotificationVariant.LUMO_ERROR);
            }
        });

        resultText = new Paragraph(getTranslation("ここに分析結果が表示されます。"));
        resultText.getStyle().set("font-size", "1.5em").set("font-weight", "bold");

        analyzeButton = new Button(getTranslation("この画像を分析する"), this::onAnalyzeButtonClick);
        analyzeButton.setEnabled(false);

        setAlignItems(Alignment.CENTER);
        add(title, description, upload, imagePreview, analyzeButton, resultText);
    }

    private void onAnalyzeButtonClick(ClickEvent<Button> event) {
        if (uploadedImageBytes == null) {
            Notification.show(getTranslation("分析する画像がありません。"), 3000, Notification.Position.MIDDLE);
            return;
        }

        resultText.setText(getTranslation("分析中... 少々お待ちください。"));
        event.getSource().setEnabled(false);

        try {
            Map<String, String> result = imageAnalysisService.analyzeImage(new ByteArrayInputStream(uploadedImageBytes));
            String text = "<b>ラベル:</b> " + result.getOrDefault("name", "不明") + "<br>"
                    + "<b>カテゴリ:</b> " + result.getOrDefault("category", "不明") + "<br>"
                    + "<b>分別方法:</b> " + result.getOrDefault("instructions", "不明");
            resultText.getElement().setProperty("innerHTML", translationService.translate(text));
        } catch (IOException e) {
            resultText.setText(getTranslation("分析中にエラーが発生しました。"));
            Notification.show(translationService.translate("分析エラー: " + e.getMessage()), 3000, Notification.Position.MIDDLE)
                    .addThemeVariants(NotificationVariant.LUMO_ERROR);
        } finally {
            event.getSource().setEnabled(true);
        }
    }
}