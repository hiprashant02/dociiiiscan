package com.google.firebase.firestore.core;

import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class p implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ x f18788a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f18789b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Context f18790c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ com.google.firebase.firestore.h f18791d;

    public /* synthetic */ p(x xVar, TaskCompletionSource taskCompletionSource, Context context, com.google.firebase.firestore.h hVar) {
        this.f18788a = xVar;
        this.f18789b = taskCompletionSource;
        this.f18790c = context;
        this.f18791d = hVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f18788a.o(this.f18789b, this.f18790c, this.f18791d);
    }
}
