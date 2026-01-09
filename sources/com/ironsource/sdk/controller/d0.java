package com.ironsource.sdk.controller;

import com.ironsource.sdk.controller.v;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class d0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v.r f27182a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f27183b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f27184c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f27185d;

    public /* synthetic */ d0(v.r rVar, boolean z10, String str, String str2) {
        this.f27182a = rVar;
        this.f27183b = z10;
        this.f27184c = str;
        this.f27185d = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v.r.c(this.f27182a, this.f27183b, this.f27184c, this.f27185d);
    }
}
