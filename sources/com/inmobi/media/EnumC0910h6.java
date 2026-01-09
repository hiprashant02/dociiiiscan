package com.inmobi.media;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: com.inmobi.media.h6  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC0910h6 {

    /* renamed from: d  reason: collision with root package name */
    public static final EnumC0910h6 f22522d;

    /* renamed from: e  reason: collision with root package name */
    public static final EnumC0910h6 f22523e;

    /* renamed from: f  reason: collision with root package name */
    public static final EnumC0910h6 f22524f;

    /* renamed from: g  reason: collision with root package name */
    public static final EnumC0910h6 f22525g;

    /* renamed from: h  reason: collision with root package name */
    public static final EnumC0910h6 f22526h;

    /* renamed from: i  reason: collision with root package name */
    public static final EnumC0910h6 f22527i;

    /* renamed from: j  reason: collision with root package name */
    public static final EnumC0910h6 f22528j;

    /* renamed from: k  reason: collision with root package name */
    public static final /* synthetic */ EnumC0910h6[] f22529k;

    /* renamed from: a  reason: collision with root package name */
    public final String f22530a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22531b;

    /* renamed from: c  reason: collision with root package name */
    public final int f22532c;

    static {
        EnumC0910h6 enumC0910h6 = new EnumC0910h6("LPClickStart", 0, "clickStartCalled", "sdk_click_detected", 0);
        f22522d = enumC0910h6;
        EnumC0910h6 enumC0910h62 = new EnumC0910h6("LPStartFailed", 1, "landingsStartFailed", "valid_click_failed", 1);
        f22523e = enumC0910h62;
        EnumC0910h6 enumC0910h63 = new EnumC0910h6("LPStartSuccess", 2, "landingsStartSuccess", "browser_open_success", 2);
        f22524f = enumC0910h63;
        EnumC0910h6 enumC0910h64 = new EnumC0910h6("LPBrowserOpenFailed", 3, "browserOpenFailed", "browser_open_failed", 2);
        f22525g = enumC0910h64;
        EnumC0910h6 enumC0910h65 = new EnumC0910h6("LPPageStart", 4, "landingsPageStarted", "on_page_started", 3);
        f22526h = enumC0910h65;
        EnumC0910h6 enumC0910h66 = new EnumC0910h6("LPCompleteSuccess", 5, "landingsCompleteSuccess", "landing_success", 4);
        f22527i = enumC0910h66;
        EnumC0910h6 enumC0910h67 = new EnumC0910h6("LPCompleteFailed", 6, "landingsCompleteFailed", "landing_failed", 4);
        f22528j = enumC0910h67;
        EnumC0910h6[] enumC0910h6Arr = {enumC0910h6, enumC0910h62, enumC0910h63, enumC0910h64, enumC0910h65, enumC0910h66, enumC0910h67};
        f22529k = enumC0910h6Arr;
        dk.b.a(enumC0910h6Arr);
    }

    public EnumC0910h6(String str, int i10, String str2, String str3, int i11) {
        this.f22530a = str2;
        this.f22531b = str3;
        this.f22532c = i11;
    }

    public static EnumC0910h6 valueOf(String str) {
        return (EnumC0910h6) Enum.valueOf(EnumC0910h6.class, str);
    }

    public static EnumC0910h6[] values() {
        return (EnumC0910h6[]) f22529k.clone();
    }
}
