//package com.example.trash.service.config;
//
//import com.vaadin.flow.i18n.I18NProvider;
//import org.springframework.stereotype.Component;
//
//import java.util.Arrays;
//import java.util.List;
//import java.util.Locale;
//
//@Component
//public class SimpleI18NProvider implements I18NProvider {
//
//    // 対応する言語のリストを定義
//    public static final Locale JA = Locale.of("ja");
//    public static final Locale RU = Locale.of("ru");
//    public static final Locale FR = Locale.of("fr");
//    public static final Locale KO = Locale.of("ko");
//    public static final Locale EN = Locale.of("en");
//
//    /**
//     * アプリケーションがサポートするロケールのリストを返します。
//     * Vaadinは、ブラウザのAccept-Languageヘッダーとこのリストを照合します。
//     */
//    @Override
//    public List<Locale> getProvidedLocales() {
//        return Arrays.asList(JA, RU, FR, KO, EN);
//    }
//
//    /**
//     * 指定されたロケールとキーに基づいて翻訳された文字列を返します。
//     * この例では、翻訳機能は実装せず、言語コードをそのまま返します。
//     * 本格的なアプリケーションでは、ここでプロパティファイルなどを読み込みます。
//     *
//     * @param locale 翻訳対象のロケール
//     * @param key 翻訳キー
//     * @param params パラメータ
//     * @return 翻訳された文字列
//     */
//    @Override
//    public String getTranslation(String key, Locale locale, Object... params) {
//        // ここではキーとロケール言語をそのまま返す簡単な実装にします
//        return key + " (" + locale.getLanguage() + ")";
//    }
//}