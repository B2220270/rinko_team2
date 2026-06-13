package com.example.trash.page.views;

import com.example.trash.page.components.AppMenu;
import com.vaadin.flow.component.applayout.AppLayout;
import com.vaadin.flow.component.html.H1;
import com.vaadin.flow.component.orderedlayout.FlexComponent;
import com.vaadin.flow.component.orderedlayout.HorizontalLayout;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.component.applayout.DrawerToggle;

//@CssImport("/page/css/gomicss.css")
@Route("main") // 起動時に表示される画面
public class mainView extends AppLayout {
    public mainView() {
        // mainViewのルート要素にカスタムCSSクラスを追加
        addClassName("main-view-custom-style");

        AppMenu menu = new AppMenu();
        addToDrawer(menu);

        DrawerToggle toggle = new DrawerToggle();

        H1 logo = new H1(getTranslation("ゴミの分別をしよう！"));
        logo.getStyle().set("margin", "0 1rem");

//        HorizontalLayout header = new HorizontalLayout(logo);
//        header.setDefaultVerticalComponentAlignment(FlexComponent.Alignment.CENTER);
//        header.setWidthFull();
//        header.getStyle().set("padding", "1rem");

        // 4. ヘッダーバーにDrawerToggleとロゴを追加
        HorizontalLayout header = new HorizontalLayout(toggle, logo);
        header.setDefaultVerticalComponentAlignment(FlexComponent.Alignment.CENTER);
        header.setWidthFull();
        header.getStyle().set("padding", "1rem");

        addToNavbar(header);
    }
}
