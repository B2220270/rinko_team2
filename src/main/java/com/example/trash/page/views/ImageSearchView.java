package com.example.trash.page.views;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

//画像検索画面
@Route(value = "image-search", layout = mainView.class)
@PageTitle("画像検索")
public class ImageSearchView extends VerticalLayout {

    public ImageSearchView() {
        Button camera = new Button(getTranslation("撮影"));
        Button photo = new Button(getTranslation("写真を選択"));

        Button search = new Button(getTranslation("検索"), e -> {
            getUI().ifPresent(ui -> ui.navigate("result"));
        });

        add(camera, photo, search);
    }
}

