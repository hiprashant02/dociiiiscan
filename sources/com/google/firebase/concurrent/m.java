package com.google.firebase.concurrent;

import com.google.firebase.concurrent.p;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class m implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Callable f18525a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ p.b f18526b;

    public /* synthetic */ m(Callable callable, p.b bVar) {
        this.f18525a = callable;
        this.f18526b = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        o.p(this.f18525a, this.f18526b);
    }
}
