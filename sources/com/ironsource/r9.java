package com.ironsource;
/* loaded from: classes4.dex */
public final class r9 {

    /* renamed from: a  reason: collision with root package name */
    private final String f26930a;

    /* renamed from: b  reason: collision with root package name */
    private final String f26931b;

    /* renamed from: c  reason: collision with root package name */
    private final String f26932c;

    /* renamed from: d  reason: collision with root package name */
    private final String f26933d;

    public r9() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ r9 a(r9 r9Var, String str, String str2, String str3, String str4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = r9Var.f26930a;
        }
        if ((i10 & 2) != 0) {
            str2 = r9Var.f26931b;
        }
        if ((i10 & 4) != 0) {
            str3 = r9Var.f26932c;
        }
        if ((i10 & 8) != 0) {
            str4 = r9Var.f26933d;
        }
        return r9Var.a(str, str2, str3, str4);
    }

    public final String b() {
        return this.f26931b;
    }

    public final String c() {
        return this.f26932c;
    }

    public final String d() {
        return this.f26933d;
    }

    public final String e() {
        return this.f26933d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r9)) {
            return false;
        }
        r9 r9Var = (r9) obj;
        if (kotlin.jvm.internal.r.b(this.f26930a, r9Var.f26930a) && kotlin.jvm.internal.r.b(this.f26931b, r9Var.f26931b) && kotlin.jvm.internal.r.b(this.f26932c, r9Var.f26932c) && kotlin.jvm.internal.r.b(this.f26933d, r9Var.f26933d)) {
            return true;
        }
        return false;
    }

    public final String f() {
        return this.f26932c;
    }

    public final String g() {
        return this.f26930a;
    }

    public final String h() {
        return this.f26931b;
    }

    public int hashCode() {
        return (((((this.f26930a.hashCode() * 31) + this.f26931b.hashCode()) * 31) + this.f26932c.hashCode()) * 31) + this.f26933d.hashCode();
    }

    public String toString() {
        return "CustomAdapterSettings(customNetworkAdapterName=" + this.f26930a + ", customRewardedVideoAdapterName=" + this.f26931b + ", customInterstitialAdapterName=" + this.f26932c + ", customBannerAdapterName=" + this.f26933d + ')';
    }

    public r9(String customNetworkAdapterName, String customRewardedVideoAdapterName, String customInterstitialAdapterName, String customBannerAdapterName) {
        kotlin.jvm.internal.r.g(customNetworkAdapterName, "customNetworkAdapterName");
        kotlin.jvm.internal.r.g(customRewardedVideoAdapterName, "customRewardedVideoAdapterName");
        kotlin.jvm.internal.r.g(customInterstitialAdapterName, "customInterstitialAdapterName");
        kotlin.jvm.internal.r.g(customBannerAdapterName, "customBannerAdapterName");
        this.f26930a = customNetworkAdapterName;
        this.f26931b = customRewardedVideoAdapterName;
        this.f26932c = customInterstitialAdapterName;
        this.f26933d = customBannerAdapterName;
    }

    public final r9 a(String customNetworkAdapterName, String customRewardedVideoAdapterName, String customInterstitialAdapterName, String customBannerAdapterName) {
        kotlin.jvm.internal.r.g(customNetworkAdapterName, "customNetworkAdapterName");
        kotlin.jvm.internal.r.g(customRewardedVideoAdapterName, "customRewardedVideoAdapterName");
        kotlin.jvm.internal.r.g(customInterstitialAdapterName, "customInterstitialAdapterName");
        kotlin.jvm.internal.r.g(customBannerAdapterName, "customBannerAdapterName");
        return new r9(customNetworkAdapterName, customRewardedVideoAdapterName, customInterstitialAdapterName, customBannerAdapterName);
    }

    public /* synthetic */ r9(String str, String str2, String str3, String str4, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "" : str2, (i10 & 4) != 0 ? "" : str3, (i10 & 8) != 0 ? "" : str4);
    }

    public final String a() {
        return this.f26930a;
    }
}
