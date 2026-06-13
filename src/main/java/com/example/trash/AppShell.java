package com.example.trash;

import com.vaadin.flow.component.page.AppShellConfigurator;
import com.vaadin.flow.server.PWA;
import org.springframework.stereotype.Component;

//
@PWA(
        name = "Trash App",
        shortName = "Trash",
        description = "ゴミ分類をサポートするアプリ",
        iconPath = "gomiicon.png",
        offlinePath = "offline.html"
)
public class AppShell implements AppShellConfigurator {
    // 空でOK
}
