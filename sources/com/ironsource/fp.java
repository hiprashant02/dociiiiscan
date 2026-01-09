package com.ironsource;
/* loaded from: classes4.dex */
public final class fp {

    /* renamed from: a  reason: collision with root package name */
    private final String f24374a;

    public fp(String baseControllerUrl) {
        kotlin.jvm.internal.r.g(baseControllerUrl, "baseControllerUrl");
        this.f24374a = baseControllerUrl;
    }

    public final String a() {
        int g02;
        String str = this.f24374a;
        g02 = kotlin.text.x.g0(str, "/", 0, false, 6, null);
        String substring = str.substring(0, g02);
        kotlin.jvm.internal.r.f(substring, "this as java.lang.String…ing(startIndex, endIndex)");
        return substring;
    }
}
