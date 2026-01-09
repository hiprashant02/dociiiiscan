package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;
/* renamed from: com.inmobi.media.od  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1022od extends AbstractC0992md {

    /* renamed from: e  reason: collision with root package name */
    public final C1087t7 f22807e;

    /* renamed from: f  reason: collision with root package name */
    public Ya f22808f;

    /* renamed from: g  reason: collision with root package name */
    public final InterfaceC0879f5 f22809g;

    /* renamed from: h  reason: collision with root package name */
    public final String f22810h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f22811i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1022od(C1087t7 mNativeAdContainer, Ya ya2, InterfaceC0879f5 interfaceC0879f5) {
        super(mNativeAdContainer);
        kotlin.jvm.internal.r.g(mNativeAdContainer, "mNativeAdContainer");
        this.f22807e = mNativeAdContainer;
        this.f22808f = ya2;
        this.f22809g = interfaceC0879f5;
        this.f22810h = "InMobi";
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(byte b10) {
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(HashMap hashMap) {
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(View childView, FriendlyObstructionPurpose obstructionCode) {
        kotlin.jvm.internal.r.g(childView, "childView");
        kotlin.jvm.internal.r.g(obstructionCode, "obstructionCode");
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(Context context, byte b10) {
        kotlin.jvm.internal.r.g(context, "context");
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a(View childView) {
        kotlin.jvm.internal.r.g(childView, "childView");
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final View a(View view, ViewGroup parent, boolean z10) {
        Context j10;
        kotlin.jvm.internal.r.g(parent, "parent");
        if (this.f22811i || (j10 = this.f22807e.j()) == null) {
            return null;
        }
        AdConfig adConfig = this.f22742d;
        C1087t7 c1087t7 = this.f22807e;
        P7 p72 = c1087t7.f22942b;
        kotlin.jvm.internal.r.e(p72, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeDataModel");
        this.f22740b = new X7(j10, adConfig, c1087t7, p72, this.f22809g);
        InterfaceC0879f5 interfaceC0879f5 = this.f22809g;
        if (interfaceC0879f5 != null) {
            ((C0894g5) interfaceC0879f5).b(this.f22810h, "Ad markup loaded into the container will be inflated into a View.");
        }
        X7 x72 = this.f22740b;
        this.f22741c = new WeakReference(x72 != null ? x72.a(view, parent, z10, this.f22808f) : null);
        C1087t7 c1087t72 = this.f22807e;
        c1087t72.getClass();
        AbstractC1043q4.a(new C0941j7(c1087t72, c1087t72), "EndCardBuilderTask");
        return b();
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void e() {
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a() {
        if (this.f22811i) {
            return;
        }
        this.f22811i = true;
        X7 x72 = this.f22740b;
        if (x72 != null) {
            C0852d8 c0852d8 = x72.f22077e;
            c0852d8.f22400n = true;
            c0852d8.f22395i.clear();
            c0852d8.f22402p = null;
            InterfaceC0972l8 interfaceC0972l8 = c0852d8.f22396j;
            if (interfaceC0972l8 != null) {
                interfaceC0972l8.destroy();
            }
            c0852d8.f22396j = null;
            if (!x72.f22073a) {
                x72.f22073a = true;
            }
        }
        this.f22740b = null;
        Ya ya2 = this.f22808f;
        if (ya2 != null) {
            ya2.b();
        }
        this.f22808f = null;
        super.a();
    }
}
