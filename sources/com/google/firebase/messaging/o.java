package com.google.firebase.messaging;

import android.content.Intent;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ p f19551a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f19552b;

    public /* synthetic */ o(p pVar, Intent intent) {
        this.f19551a = pVar;
        this.f19552b = intent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        p.a(this.f19551a, this.f19552b);
    }
}
