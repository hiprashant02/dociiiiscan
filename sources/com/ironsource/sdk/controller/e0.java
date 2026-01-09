package com.ironsource.sdk.controller;

import com.ironsource.sdk.controller.v;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class e0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ v.r f27252a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f27253b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f27254c;

    public /* synthetic */ e0(v.r rVar, boolean z10, String str) {
        this.f27252a = rVar;
        this.f27253b = z10;
        this.f27254c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f27252a.a(this.f27253b, this.f27254c);
    }
}
