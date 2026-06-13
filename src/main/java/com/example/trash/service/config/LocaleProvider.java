package com.example.trash.service.config;

import com.vaadin.flow.component.UI;
import com.vaadin.flow.server.VaadinSession;
import org.springframework.stereotype.Component;
import org.springframework.web.context.annotation.RequestScope;

import java.util.Locale;

/**
 * 現在のリクエストにおけるユーザーのロケールを提供するサービス。
 * @RequestScopeにより、HTTPリクエストごとにインスタンスが生成される。
 */
@Component
@RequestScope // ⭐️ これが最重要ポイント
public class LocaleProvider {

    private final Locale locale;

    public LocaleProvider() {
        // UIスレッドにアクセスできることを確認してからロケールを取得
        this.locale = UI.getCurrent() != null ? UI.getCurrent().getLocale() : Locale.getDefault();
    }

    /**
     * 現在のユーザーのロケールを取得します。
     * @return 現在のロケール
     */
    public Locale getLocale() {
        return locale;
    }
}