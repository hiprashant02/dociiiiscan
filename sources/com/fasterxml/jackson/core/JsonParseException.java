package com.fasterxml.jackson.core;
/* loaded from: classes2.dex */
public class JsonParseException extends JsonProcessingException {

    /* renamed from: b  reason: collision with root package name */
    protected transient JsonParser f16089b;

    public JsonParseException(JsonParser jsonParser, String str) {
        super(str, jsonParser == null ? null : jsonParser.q());
        this.f16089b = jsonParser;
    }

    public JsonParseException(JsonParser jsonParser, String str, Throwable th2) {
        super(str, jsonParser == null ? null : jsonParser.q(), th2);
        this.f16089b = jsonParser;
    }
}
