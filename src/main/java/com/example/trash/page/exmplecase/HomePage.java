package com.example.trash.page.exmplecase;

import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.applayout.DrawerToggle;
import com.vaadin.flow.component.dependency.CssImport;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.html.Span;
import com.vaadin.flow.component.icon.VaadinIcon;
import com.vaadin.flow.component.tabs.Tab;
import com.vaadin.flow.component.tabs.Tabs;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.router.RouterLink;

//@CssImport("/page/css/gomicss.css")
// AppLayoutを継承したメインレイアウトクラス
@Route("Home")
public class HomePage extends AppLayout {

    public HomePage() {
        // 1. ヘッダーの設定
        // DrawerToggleはハンバーガーメニューのアイコンボタン
        DrawerToggle toggle = new DrawerToggle();

        // アプリケーションのタイトル
        H1 title = new H1("MyApp");
        title.getStyle()
                .set("font-size", "var(--lumo-font-size-l)")
                .set("margin", "0");

        // ヘッダーにトグルボタンとタイトルを配置
        addToNavbar(toggle, title);

        // 2. ドロワー（メニュー本体）の設定
        // ナビゲーションリンクを作成
        Tabs tabs = getNavigationTabs();
        // ドロワーにナビゲーションを配置
        addToDrawer(tabs);
    }

    // ナビゲーション用のタブを作成するメソッド
    private Tabs getNavigationTabs() {
        Tabs tabs = new Tabs();
        tabs.setOrientation(Tabs.Orientation.VERTICAL); // タブを縦に並べる
        tabs.add(
//                createTab(VaadinIcon.HOME, "ホーム", HomeView.class),
//                createTab(VaadinIcon.INFO_CIRCLE, "情報", AboutView.class),
//                createTab(VaadinIcon.MAIL, "お問い合わせ", ContactView.class)
        );
        return tabs;
    }

    // 各ナビゲーションタブを作成するヘルパーメソッド
    private Tab createTab(VaadinIcon viewIcon, String viewName, Class<? extends com.vaadin.flow.component.Component> navigationTarget) {
        RouterLink link = new RouterLink();
        link.add(viewIcon.create(), new Span(viewName));
        link.setRoute(navigationTarget);
        link.setTabIndex(-1); // Tab自体がフォーカスを持つため、リンクはフォーカス対象外に

        return new Tab(link);
    }

}