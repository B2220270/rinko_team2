package com.example.trash.page.views;

import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.select.Select;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

//ごみの出し方画面
@Route(value = "how-to", layout = mainView.class)
@PageTitle("ごみの出し方")
public class HowToView extends VerticalLayout {
    public HowToView() {
        Select<String> category = new Select<>();
        category.setLabel(getTranslation("分類を選択"));
        category.setItems(getTranslation("燃えるごみ"), getTranslation("燃えないごみ"), getTranslation("大型ごみ"));

        add(category);
    }
}

