package com.example.trash.page.exmplecase;

import com.example.trash.service.examplecase.HotRestartTest;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.H2;
import com.vaadin.flow.component.html.H3;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.Route;

@Route("hotrestartlog")
public class HotRestartTestPage extends VerticalLayout {

    public HotRestartTestPage() {
        // ここにコンポーネントを追加することができます
        add(new H1("HotRestart Test"));
        add(new H2("H3タグの文字列をいじってCtrl+F9でHotRestartを実行してみてください"));
        // H3タグの文字列を変更してHotRestartを試す
        add(new H3("この文字列を変更してHotRestartを試す：こんにちは"));
        HotRestartTest hotRestartTest = new HotRestartTest();
        hotRestartTest.printMessage();

    }
}
