package com.example.trash.page.exmplecase;

import com.example.trash.service.translation.TranslationService;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.VaadinSession;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Locale;
import java.util.Map;

@Route("translate")
public class TranslateExamplePage extends VerticalLayout {

    private final TranslationService translationService;
    // Spring Boot環境ならDI(依存性注入)で受け取る
    @Autowired
    public TranslateExamplePage(TranslationService translationService) {

        this.translationService = translationService;

        // ユーザーの言語設定を取得
        Locale userLocale = VaadinSession.getCurrent().getLocale();
        String targetLanguage = userLocale.getLanguage(); // "ja", "en", "de" など


        // 翻訳したい元のテキスト（英語）
        String originalGreeting = "Welcome to our multilingual application!";
        String originalDescription = "This text is automatically translated based on your browser's language setting.";
        // まとめて翻訳のためにリストに格納
        List<String> textToTranslate = List.of(originalGreeting, originalDescription);
        // デバッグ用にターゲット言語を表示
        System.out.println(targetLanguage);
        // 翻訳結果をtranslationsに格納
        Map<String, String> translations = translationService.translateAll(textToTranslate);

        // UIコンポーネントにセット
        H1 greetingHeader = new H1(translations.get(originalGreeting));
        Paragraph descriptionPara = new Paragraph(translations.get(originalDescription));
        Paragraph localeInfo = new Paragraph("Your detected language: " + userLocale.getDisplayName());

        add(greetingHeader, descriptionPara, localeInfo);
        setSizeFull();
        setAlignItems(FlexComponent.Alignment.CENTER);
        setJustifyContentMode(FlexComponent.JustifyContentMode.CENTER);
    }
}
