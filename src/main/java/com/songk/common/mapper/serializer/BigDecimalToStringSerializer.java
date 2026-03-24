package com.songk.common.mapper.serializer;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.SerializerProvider;

import java.io.IOException;
import java.math.BigDecimal;

/**
 * Project : songk-common
 * Create by zero on 2026. 3. 24.
 * Git : https://git.nwz.kr
 */
public final class BigDecimalToStringSerializer extends JsonSerializer<BigDecimal> {

    @Override
    public void serialize(BigDecimal value, JsonGenerator gen, SerializerProvider serializers)
            throws IOException {
        if (gen != null && value != null) {
            gen.writeString(value.toPlainString());
        }
    }
}
