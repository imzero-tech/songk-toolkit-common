package com.songk.common.mapper.deserializer;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.songk.common.language.LanguageCode;

import java.io.IOException;
import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Project : songk-common
 * Create by zero on 2026. 3. 24.
 * Git : https://git.nwz.kr
 */
public final class CaseInsensitiveLanguageCodeDeserializer extends JsonDeserializer<LanguageCode> {

    private static final Map<String, LanguageCode> LANGUAGE_CODE_MAP = Arrays.stream(LanguageCode.values())
            .collect(Collectors.toMap(code -> code.getValue(), code -> code));

    @Override
    public LanguageCode deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
        String lowercaseCode = p.getText().toLowerCase();
        LanguageCode code = LANGUAGE_CODE_MAP.get(lowercaseCode);
        if (code == null) {
            throw new IllegalArgumentException("unknown language code: " + p.getText());
        }
        return code;
    }
}
