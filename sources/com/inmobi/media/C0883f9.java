package com.inmobi.media;
/* renamed from: com.inmobi.media.f9  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0883f9 extends D7 {

    /* renamed from: x  reason: collision with root package name */
    public final boolean f22455x;

    /* renamed from: y  reason: collision with root package name */
    public String f22456y;

    /* renamed from: z  reason: collision with root package name */
    public boolean f22457z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0883f9(String assetId, String assetName, E7 assetStyle, String textValue, boolean z10) {
        super(assetId, assetName, "WEBVIEW", assetStyle, 16);
        kotlin.jvm.internal.r.g(assetId, "assetId");
        kotlin.jvm.internal.r.g(assetName, "assetName");
        kotlin.jvm.internal.r.g(assetStyle, "assetStyle");
        kotlin.jvm.internal.r.g(textValue, "textValue");
        this.f22455x = z10;
        this.f21389e = textValue;
    }

    public final void b() {
        this.f22457z = true;
    }

    public final void e(String str) {
        this.f22456y = str;
    }
}
