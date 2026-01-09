package com.google.firebase.firestore.core;

import android.app.Activity;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Activity f18684a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f18685b;

    public /* synthetic */ b(Activity activity, Runnable runnable) {
        this.f18684a = activity;
        this.f18685b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d.a(this.f18684a, this.f18685b);
    }
}
