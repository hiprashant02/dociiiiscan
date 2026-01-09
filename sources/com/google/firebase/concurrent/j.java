package com.google.firebase.concurrent;

import com.google.firebase.concurrent.p;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class j implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f18516a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f18517b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ p.b f18518c;

    public /* synthetic */ j(o oVar, Runnable runnable, p.b bVar) {
        this.f18516a = oVar;
        this.f18517b = runnable;
        this.f18518c = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18516a.v(this.f18517b, this.f18518c);
    }
}
