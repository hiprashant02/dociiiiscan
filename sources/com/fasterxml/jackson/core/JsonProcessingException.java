package com.fasterxml.jackson.core;

import java.io.IOException;
/* loaded from: classes2.dex */
public class JsonProcessingException extends IOException {

    /* renamed from: a  reason: collision with root package name */
    protected c f16091a;

    /* JADX INFO: Access modifiers changed from: protected */
    public JsonProcessingException(String str, c cVar, Throwable th2) {
        super(str);
        if (th2 != null) {
            initCause(th2);
        }
        this.f16091a = cVar;
    }

    public c a() {
        return this.f16091a;
    }

    protected String b() {
        return null;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        String message = super.getMessage();
        if (message == null) {
            message = "N/A";
        }
        c a10 = a();
        String b10 = b();
        if (a10 != null || b10 != null) {
            StringBuilder sb2 = new StringBuilder(100);
            sb2.append(message);
            if (b10 != null) {
                sb2.append(b10);
            }
            if (a10 != null) {
                sb2.append('\n');
                sb2.append(" at ");
                sb2.append(a10.toString());
            }
            return sb2.toString();
        }
        return message;
    }

    @Override // java.lang.Throwable
    public String toString() {
        return getClass().getName() + ": " + getMessage();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public JsonProcessingException(String str, c cVar) {
        this(str, cVar, null);
    }
}
