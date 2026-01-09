package com.inmobi.media;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.iab.omid.library.inmobi.adsession.FriendlyObstructionPurpose;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;
/* renamed from: com.inmobi.media.pd  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1037pd extends AbstractC0992md {

    /* renamed from: e  reason: collision with root package name */
    public final A8 f22830e;

    /* renamed from: f  reason: collision with root package name */
    public final InterfaceC0879f5 f22831f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f22832g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1037pd(A8 mNativeVideoAdContainer, InterfaceC0879f5 interfaceC0879f5) {
        super(mNativeVideoAdContainer);
        kotlin.jvm.internal.r.g(mNativeVideoAdContainer, "mNativeVideoAdContainer");
        this.f22830e = mNativeVideoAdContainer;
        this.f22831f = interfaceC0879f5;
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
        if (this.f22832g || (j10 = this.f22830e.j()) == null) {
            return null;
        }
        AdConfig adConfig = this.f22742d;
        A8 a82 = this.f22830e;
        P7 p72 = a82.f22942b;
        kotlin.jvm.internal.r.e(p72, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeDataModel");
        X7 x72 = new X7(j10, adConfig, a82, p72, this.f22831f);
        this.f22740b = x72;
        this.f22741c = new WeakReference(x72.a(view, parent, false, null));
        A8 a83 = this.f22830e;
        a83.getClass();
        AbstractC1043q4.a(new C0941j7(a83, a83), "EndCardBuilderTask");
        return b();
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void a() {
        if (this.f22832g) {
            return;
        }
        this.f22832g = true;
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
        super.a();
    }

    @Override // com.inmobi.media.AbstractC0992md
    public final void e() {
    }
}
