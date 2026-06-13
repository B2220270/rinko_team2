package com.example.trash.page.views;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Image;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.server.PWA;

//スタート画面
@Route("")
@PageTitle("アプリタイトル")
public class StartView extends VerticalLayout {
    public StartView() {
        setSizeFull();
        setJustifyContentMode(JustifyContentMode.CENTER);
        setAlignItems(Alignment.CENTER);

        // 背景色の設定
        getStyle().set("background-color", "#FFD3A8");

        // タイトルの設定
        H1 title = new H1(getTranslation("ゴミの分別をしよう！"));
        title.getStyle()
                .set("font-size", "2.5rem")
                .set("margin", "0 auto");

        Image image = new Image("/gomiicon_transparent.png", getTranslation("ごみのイメージ"));
        image.setWidth("200px");
        image.getStyle().set("margin-top", "1.5rem");

        add(title, image);

        // 2秒後に /home に遷移
        UI.getCurrent().getPage().executeJs(
                "setTimeout(() => window.location.href = 'home', 2000)"
        );
    }
}