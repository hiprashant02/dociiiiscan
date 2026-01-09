package com.google.firebase.firestore.remote;

import com.google.firebase.firestore.remote.c;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class f implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ c.C0363c f19184a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f19185b;

    public /* synthetic */ f(c.C0363c c0363c, Object obj) {
        this.f19184a = c0363c;
        this.f19185b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f19184a.k(this.f19185b);
    }
}
