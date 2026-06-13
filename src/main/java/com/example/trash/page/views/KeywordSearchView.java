package com.example.trash.page.views;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;

//キーワード検索画面
@Route(value = "keyword-search", layout = mainView.class)
@PageTitle("キーワード検索")
public class KeywordSearchView extends VerticalLayout {

    public KeywordSearchView() {setSizeFull();
        setJustifyContentMode(JustifyContentMode.CENTER);
        setAlignItems(Alignment.CENTER);

        TextField keywordField = new TextField(getTranslation("キーワードを入力"));
        keywordField.setWidth("300px");

        Button submit = new Button(getTranslation("検索"), e -> {
            getUI().ifPresent(ui -> ui.navigate("result"));
        });
        submit.getStyle()
                .set("margin-top", "1rem")
                .set("background-color", "#4CAF50")
                .set("color", "white");

        add(keywordField, submit);
    }
}

