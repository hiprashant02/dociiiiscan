package com.microsoft.services.msa;
/* loaded from: classes4.dex */
public class LiveAuthException extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    private final String f40171a;

    /* renamed from: b  reason: collision with root package name */
    private final String f40172b;

    public LiveAuthException(String str) {
        super(str);
        this.f40171a = "";
        this.f40172b = "";
    }

    public String a() {
        return this.f40171a;
    }

    public LiveAuthException(String str, Throwable th2) {
        super(str, th2);
        this.f40171a = "";
        this.f40172b = "";
    }

    public LiveAuthException(String str, String str2, String str3) {
        super(str2);
        if (str != null) {
            this.f40171a = str;
            this.f40172b = str3;
            return;
        }
        throw new AssertionError();
    }
}
