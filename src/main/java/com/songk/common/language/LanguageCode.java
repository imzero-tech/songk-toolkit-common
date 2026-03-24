package com.songk.common.language;

/**
 * Project : songk-common
 * Create by zero on 2026. 3. 24.
 * Git : https://git.nwz.kr
 */
public enum LanguageCode {
    KOREAN("ko_kr"),
    ENGLISH("en_us"),
    JAPANESE("ja_jp"),
    SIMPLIFIED_CHINESE("zh_cn");

    private final String value;

    LanguageCode(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return value;
    }
}
