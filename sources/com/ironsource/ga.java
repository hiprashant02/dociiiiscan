package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceAES;
/* loaded from: classes4.dex */
public final class ga implements ls<String> {

    /* renamed from: a  reason: collision with root package name */
    private final String f24477a;

    /* renamed from: b  reason: collision with root package name */
    private final String f24478b;

    public ga(String encryptedResponse, String descriptionKey) {
        kotlin.jvm.internal.r.g(encryptedResponse, "encryptedResponse");
        kotlin.jvm.internal.r.g(descriptionKey, "descriptionKey");
        this.f24477a = encryptedResponse;
        this.f24478b = descriptionKey;
    }

    @Override // com.ironsource.ls
    /* renamed from: b */
    public String a() {
        boolean z10;
        String value = IronSourceAES.decode(this.f24478b, this.f24477a);
        if (value != null && value.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            kotlin.jvm.internal.r.f(value, "value");
            return value;
        }
        throw new IllegalArgumentException("Decryption failed");
    }
}
