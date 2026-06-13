package com.example.trash.page.components;

import com.example.trash.page.views.RekognitionView;
import com.example.trash.page.views.*;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.HighlightConditions;
import com.vaadin.flow.router.RouterLink;

public class AppMenu extends VerticalLayout {
    public AppMenu() {
        //メニュー
        RouterLink home = new RouterLink(getTranslation("🏠ホーム"), HomeView.class);
        home.setHighlightCondition(HighlightConditions.sameLocation());

        add(
                new H3(getTranslation("メニュー")),
                home,
                new RouterLink(getTranslation("🔍キーワード検索"), KeywordSearchView.class),
                new RouterLink(getTranslation("📷画像検索"), RekognitionView.class),
                new RouterLink(getTranslation("📸️分別ラベル検索"), CustomRekognitionView.class),
                new RouterLink(getTranslation("📊早見表"), ChartView.class),
                new RouterLink(getTranslation("🗑ごみの出し方"), HowToView.class),
                new RouterLink(getTranslation("♻マーク検索"), ImageAnalysisView.class)
        );

    }
}
