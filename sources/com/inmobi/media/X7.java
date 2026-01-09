package com.inmobi.media;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.inmobi.commons.core.configs.AdConfig;
/* loaded from: classes4.dex */
public final class X7 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f22073a;

    /* renamed from: b  reason: collision with root package name */
    public final C1087t7 f22074b;

    /* renamed from: c  reason: collision with root package name */
    public final InterfaceC0879f5 f22075c;

    /* renamed from: d  reason: collision with root package name */
    public final String f22076d;

    /* renamed from: e  reason: collision with root package name */
    public final C0852d8 f22077e;

    public X7(Context context, AdConfig adConfig, C1087t7 mNativeAdContainer, P7 dataModel, InterfaceC0879f5 interfaceC0879f5) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(adConfig, "adConfig");
        kotlin.jvm.internal.r.g(mNativeAdContainer, "mNativeAdContainer");
        kotlin.jvm.internal.r.g(dataModel, "dataModel");
        this.f22074b = mNativeAdContainer;
        this.f22075c = interfaceC0879f5;
        this.f22076d = X7.class.getSimpleName();
        C0852d8 c0852d8 = new C0852d8(context, adConfig, mNativeAdContainer, dataModel, new W7(this), new V7(this), this, interfaceC0879f5);
        this.f22077e = c0852d8;
        C0853d9 c0853d9 = c0852d8.f22399m;
        int i10 = mNativeAdContainer.B;
        c0853d9.getClass();
        C0853d9.f22406f = i10;
    }

    public final C0942j8 a(View view, ViewGroup parent, boolean z10, Ya ya2) {
        KeyEvent.Callback callback;
        C0942j8 c0942j8;
        InterfaceC0879f5 interfaceC0879f5;
        kotlin.jvm.internal.r.g(parent, "parent");
        C0942j8 c0942j82 = null;
        if (view != null) {
            callback = view.findViewWithTag("InMobiAdView");
        } else {
            callback = null;
        }
        if (callback instanceof C0942j8) {
            c0942j82 = (C0942j8) callback;
        }
        if (z10) {
            c0942j8 = this.f22077e.a(c0942j82, parent, ya2);
        } else {
            C0852d8 c0852d8 = this.f22077e;
            c0852d8.getClass();
            kotlin.jvm.internal.r.g(parent, "parent");
            c0852d8.f22401o = ya2;
            C0942j8 container = c0852d8.a(c0942j82, parent);
            if (!c0852d8.f22400n) {
                H7 root = c0852d8.f22389c.f21831e;
                if (container != null && root != null) {
                    kotlin.jvm.internal.r.g(container, "container");
                    kotlin.jvm.internal.r.g(parent, "parent");
                    kotlin.jvm.internal.r.g(root, "root");
                    c0852d8.b((ViewGroup) container, root);
                }
            }
            c0942j8 = container;
        }
        if (c0942j82 == null && (interfaceC0879f5 = this.f22075c) != null) {
            String TAG = this.f22076d;
            kotlin.jvm.internal.r.f(TAG, "TAG");
            ((C0894g5) interfaceC0879f5).b(TAG, "InMobiNative.getPrimaryView called with Non Native View.");
        }
        if (c0942j8 != null) {
            c0942j8.setNativeStrandAd(this.f22074b);
        }
        if (c0942j8 != null) {
            c0942j8.setTag("InMobiAdView");
        }
        return c0942j8;
    }
}
