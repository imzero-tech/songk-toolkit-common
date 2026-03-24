package com.songk.common.mapper;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.math.BigDecimal;

/**
 * Project : songk-common
 * Create by zero on 2026. 3. 24.
 * Git : https://git.nwz.kr
 */
public final class Jackson {

    private static final String EMPTY_STRING = "";
    private static final byte[] EMPTY_BYTE_ARRAY = new byte[0];

    private static final ObjectMapper MAPPER = new ObjectMapper()
            // REGISTER MODULE
            .registerModules(
                    new JavaTimeModule(),
                    new SimpleModule()
                            .addSerializer(BigDecimal.class, new BigDecimalToStringSerializer())
                            .addDeserializer(LanguageCode.class, new CaseInsensitiveLanguageCodeDeserializer())
            )
            // SET SERIALIZATION INCLUSION
            .setSerializationInclusion(JsonInclude.Include.NON_NULL)
            // CONFIGURE: SERIALIZATION_FEATURE
            .configure(SerializationFeature.FAIL_ON_EMPTY_BEANS, false)
            .configure(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS, false)
            .configure(SerializationFeature.WRITE_ENUMS_USING_TO_STRING, true)
            // CONFIGURE: DESERIALIZATION_FEATURE
            .configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

    private Jackson() {}

    public static ObjectMapper mapper() {
        return MAPPER;
    }

    public static String writeValueAsString(Object message) {
        try {
            return MAPPER.writeValueAsString(message);
        } catch (JsonProcessingException e) {
            return EMPTY_STRING;
        }
    }

    public static byte[] writeValueAsBytes(Object message) {
        try {
            return MAPPER.writeValueAsBytes(message);
        } catch (JsonProcessingException e) {
            return EMPTY_BYTE_ARRAY;
        }
    }

    public static <T> T readValue(String message, Class<T> valueType) {
        try {
            return MAPPER.readValue(message, valueType);
        } catch (JsonProcessingException e) {
            return null;
        }
    }
}
