package com.ironsource;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class rw implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a0 f26957a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f26958b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ String f26959c;

    public /* synthetic */ rw(a0 a0Var, int i10, String str) {
        this.f26957a = a0Var;
        this.f26958b = i10;
        this.f26959c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a0.a(this.f26957a, this.f26958b, this.f26959c);
    }
}
