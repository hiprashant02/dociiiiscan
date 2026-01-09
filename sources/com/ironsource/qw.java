package com.ironsource;

import com.ironsource.mediationsdk.adunit.adapter.utility.AdapterErrorType;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class qw implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ a0 f26901a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AdapterErrorType f26902b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f26903c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ String f26904d;

    public /* synthetic */ qw(a0 a0Var, AdapterErrorType adapterErrorType, int i10, String str) {
        this.f26901a = a0Var;
        this.f26902b = adapterErrorType;
        this.f26903c = i10;
        this.f26904d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a0.a(this.f26901a, this.f26902b, this.f26903c, this.f26904d);
    }
}
