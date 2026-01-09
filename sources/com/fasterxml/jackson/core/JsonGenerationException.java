package com.fasterxml.jackson.core;
/* loaded from: classes2.dex */
public class JsonGenerationException extends JsonProcessingException {

    /* renamed from: b  reason: collision with root package name */
    protected transient JsonGenerator f16087b;

    public JsonGenerationException(String str, JsonGenerator jsonGenerator) {
        super(str, null);
        this.f16087b = jsonGenerator;
    }
}
