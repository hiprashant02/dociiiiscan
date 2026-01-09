package com.inmobi.media;
/* renamed from: com.inmobi.media.q8  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1047q8 extends D7 {

    /* renamed from: x  reason: collision with root package name */
    public final C1032p8 f22847x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f22848y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1047q8(String assetId, String assetName, E7 assetStyle, C1032p8 timer) {
        super(assetId, assetName, "TIMER", assetStyle, 16);
        kotlin.jvm.internal.r.g(assetId, "assetId");
        kotlin.jvm.internal.r.g(assetName, "assetName");
        kotlin.jvm.internal.r.g(assetStyle, "assetStyle");
        kotlin.jvm.internal.r.g(timer, "timer");
        this.f22847x = timer;
    }

    public final void a(boolean z10) {
        this.f22848y = z10;
    }
}
