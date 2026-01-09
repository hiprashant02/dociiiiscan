package com.google.firebase.remoteconfig.internal;

import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class d implements Callable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ f f19740a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ g f19741b;

    public /* synthetic */ d(f fVar, g gVar) {
        this.f19740a = fVar;
        this.f19741b = gVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return f.a(this.f19740a, this.f19741b);
    }
}
