package com.example.trash.page.views;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.html.Div;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.PWA;

//ホーム画面
@Route(value = "home", layout = mainView.class)
@PageTitle("ホーム")
public class HomeView extends VerticalLayout {

    public HomeView() {setSizeFull();
        setJustifyContentMode(JustifyContentMode.CENTER);
        setAlignItems(Alignment.CENTER);

        // カスタムDivを使ってグリッド配置
        Div grid = new Div();
        grid.getStyle()
                .set("display", "grid")
                .set("grid-template-columns", "repeat(2, 1fr)")
                .set("gap", "20px")
                .set("justify-items", "center");

        Button keywordBtn = createNavButton(getTranslation("🔍キーワード検索"), "keyword-search", "#4CAF50");
        Button imageBtn = createNavButton((getTranslation("📷画像検索")), "rekognition", "#2196F3");
        Button labelBtn = createNavButton(getTranslation("📸分別ラベル検索"), "customrekognition", "#3F51B5");
        Button chartBtn = createNavButton(getTranslation("📊早見表"), "chart", "#FF9800");
        Button howtoBtn = createNavButton(getTranslation("🗑ごみの出し方"), "how-to", "#9C27B0");
        Button searchBtn = createNavButton(getTranslation("♻マーク検索"), "analysis", "#F44336");

        grid.add(keywordBtn, imageBtn, labelBtn, chartBtn, howtoBtn, searchBtn);
        add(grid);
    }

    private Button createNavButton(String label, String route, String color) {
        Button btn = new Button(label);
        btn.setWidth("200px");
        btn.setHeight("100px");
        btn.getStyle()
                .set("font-size", "1.2rem")
                .set("background-color", color)
                .set("color", "white")
                .set("border", "none")
                .set("border-radius", "8px");
        btn.addClickListener(e ->
                e.getSource().getUI().ifPresent(ui -> ui.navigate(route)));
        return btn;
    }
}

