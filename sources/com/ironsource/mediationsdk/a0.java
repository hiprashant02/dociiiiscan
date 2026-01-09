package com.ironsource.mediationsdk;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.b8;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class a0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IronSourceBannerLayout f25381a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ View f25382b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ ISBannerSize f25383c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Context f25384d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ FrameLayout.LayoutParams f25385e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ b8 f25386f;

    public /* synthetic */ a0(IronSourceBannerLayout ironSourceBannerLayout, View view, ISBannerSize iSBannerSize, Context context, FrameLayout.LayoutParams layoutParams, b8 b8Var) {
        this.f25381a = ironSourceBannerLayout;
        this.f25382b = view;
        this.f25383c = iSBannerSize;
        this.f25384d = context;
        this.f25385e = layoutParams;
        this.f25386f = b8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l.a(this.f25381a, this.f25382b, this.f25383c, this.f25384d, this.f25385e, this.f25386f);
    }
}
