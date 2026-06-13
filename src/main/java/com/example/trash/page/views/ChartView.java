package com.example.trash.page.views;


import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.combobox.ComboBox;
import com.vaadin.flow.component.html.Anchor;
import com.vaadin.flow.component.html.IFrame;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.component.html.Paragraph;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

import java.util.LinkedHashMap;
import java.util.Map;

//ごみ分別早見表画面
@Route(value = "chart", layout = mainView.class)
@PageTitle("早見表")
public class ChartView extends VerticalLayout {
    public ChartView() {
        Map<String, String> languageToFile = new LinkedHashMap<>();
        languageToFile.put("日本語", "日本語.pdf");
        languageToFile.put("English", "英語.pdf");
        languageToFile.put("한국어", "韓国語.pdf");
        languageToFile.put("中文（简体）", "中国語簡体字.pdf");
        languageToFile.put("中文（繁体）", "中国語繁体字.pdf");

        // 言語選択用のセレクトボックス
        ComboBox<String> languageSelect = new ComboBox<>(getTranslation("言語を選択"));
        languageSelect.setItems(languageToFile.keySet());
        languageSelect.setPlaceholder(getTranslation("選択してください"));

        // PDF表示ボタン
        Button openButton = new Button(getTranslation("開く"), e -> {
            String selected = languageSelect.getValue();
            if (selected != null) {
                String filename = languageToFile.get(selected);
                getUI().ifPresent(ui -> ui.getPage().open("pdf/" + filename, "_blank"));
            }
        });

        add(languageSelect, openButton);
    }
}

