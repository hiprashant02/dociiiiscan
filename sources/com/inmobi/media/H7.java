package com.inmobi.media;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class H7 extends D7 implements Iterable, kk.a {
    public final ArrayList A;
    public int B;
    public final boolean C;
    public final boolean D;

    /* renamed from: x  reason: collision with root package name */
    public final int f21537x;

    /* renamed from: y  reason: collision with root package name */
    public long f21538y;

    /* renamed from: z  reason: collision with root package name */
    public final byte f21539z;

    public /* synthetic */ H7(String str, String str2, E7 e72, String str3, JSONObject jSONObject, byte b10) {
        this(str, str2, e72, new ArrayList(), str3, jSONObject, b10);
    }

    public final void a(D7 child) {
        kotlin.jvm.internal.r.g(child, "child");
        int i10 = this.B;
        if (i10 < this.f21537x) {
            this.B = i10 + 1;
            this.A.add(child);
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new G7(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H7(String assetId, String assetName, E7 assetStyle, List trackers, String interactionMode, JSONObject rawAssetJson, byte b10) {
        super(assetId, assetName, "CONTAINER", assetStyle, trackers);
        boolean x10;
        boolean x11;
        kotlin.jvm.internal.r.g(assetId, "assetId");
        kotlin.jvm.internal.r.g(assetName, "assetName");
        kotlin.jvm.internal.r.g(assetStyle, "assetStyle");
        kotlin.jvm.internal.r.g(trackers, "trackers");
        kotlin.jvm.internal.r.g(interactionMode, "interactionMode");
        kotlin.jvm.internal.r.g(rawAssetJson, "rawAssetJson");
        this.f21537x = 16;
        this.f21539z = b10;
        this.A = new ArrayList();
        kotlin.jvm.internal.r.g(interactionMode, "<set-?>");
        this.f21391g = interactionMode;
        x10 = kotlin.text.u.x("root", assetName, true);
        this.C = x10;
        x11 = kotlin.text.u.x("card_scrollable", assetName, true);
        this.D = x11;
    }
}
