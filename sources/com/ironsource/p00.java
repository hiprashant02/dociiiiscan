package com.ironsource;

import com.ironsource.q4;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class p00 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ q4 f26567a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ String f26568b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ q4.d f26569c;

    public /* synthetic */ p00(q4 q4Var, String str, q4.d dVar) {
        this.f26567a = q4Var;
        this.f26568b = str;
        this.f26569c = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        q4.c.b(this.f26567a, this.f26568b, this.f26569c);
    }
}
