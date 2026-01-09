package com.google.firebase.messaging;

import com.google.android.gms.tasks.TaskCompletionSource;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class c0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ d0 f19493a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f19494b;

    public /* synthetic */ c0(d0 d0Var, TaskCompletionSource taskCompletionSource) {
        this.f19493a = d0Var;
        this.f19494b = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0.b(this.f19493a, this.f19494b);
    }
}
