package com.example.trash.service.translation;

import com.example.trash.service.config.LocaleProvider;
import org.springframework.beans.factory.annotation.Autowired;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.translate.TranslateClient;
import software.amazon.awssdk.services.translate.model.TranslateTextRequest;
import software.amazon.awssdk.services.translate.model.TranslateTextResponse;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

@Service
public class TranslationService {

    // 翻訳元のテキストは日本語を想定
    private final String sourceLanguageCode = "ja"; // 日本語

    // ⭐️ 重要: API呼び出し回数を減らしコストを削減するためのキャッシュ
    private final Map<String, String> cache = new ConcurrentHashMap<>();
    // LocaleProviderをインジェクト
    private final LocaleProvider localeProvider;
    private final TranslateClient translateClient;

    @Autowired
    public TranslationService(LocaleProvider localeProvider) {
        this.translateClient = TranslateClient.builder()
                .region(Region.US_EAST_1)
                // 認証情報は環境変数やIAMロールから自動で読み込まれる
                .build();
        this.localeProvider = localeProvider;
    }

    /**
     * テキストを翻訳します。キャッシュを利用してAPI呼び出しを最小限に抑えます。
     * @param text 翻訳したいテキスト
     * @return 翻訳されたテキスト
     */
    public String translate(String text) {
        // もし翻訳先が元の言語と同じなら、そのまま返す
        String targetLanguageCode = localeProvider.getLocale().getLanguage();
        if (sourceLanguageCode.equals(targetLanguageCode)) {
            return text;
        }

        String cacheKey = targetLanguageCode + ":" + text;
        // キャッシュにあればそれを返す
        if (cache.containsKey(cacheKey)) {
            System.out.println("キャッシュから取得: " + cacheKey);
            return cache.get(cacheKey);
        }

        try {
            TranslateTextRequest request = TranslateTextRequest.builder()
                    .sourceLanguageCode(sourceLanguageCode)
                    .targetLanguageCode(targetLanguageCode)
                    .text(text)
                    .build();

            TranslateTextResponse response = translateClient.translateText(request);
            String translatedText = response.translatedText();

            // 結果をキャッシュに保存
            cache.put(cacheKey, translatedText);

            return translatedText;

        } catch (Exception e) {
            // エラーが発生した場合は元のテキストを返すなど、フォールバック処理を行う
            System.err.println("翻訳エラー: " + e.getMessage());
            return text + " (Translation Error)";
        }
    }
    /**
     * ✨【追加】複数のテキストをまとめて翻訳します。
     * @param texts 翻訳したいテキストのリスト
     * @return 原文をキー、訳文を値とするMap
     */
    public Map<String, String> translateAll(List<String> texts) {
        // parallelStream()を使い、各翻訳リクエストを並列で実行して高速化
        return texts.parallelStream()
                .distinct() // 重複するテキストは一度だけ翻訳
                .collect(Collectors.toMap(
                        originalText -> originalText, // キーは原文
                        originalText -> translate(originalText) // 値は翻訳結果
                ));
    }
}
