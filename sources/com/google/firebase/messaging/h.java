package com.google.firebase.messaging;

import android.content.Intent;
import com.google.android.gms.tasks.TaskCompletionSource;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ i f19520a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Intent f19521b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f19522c;

    public /* synthetic */ h(i iVar, Intent intent, TaskCompletionSource taskCompletionSource) {
        this.f19520a = iVar;
        this.f19521b = intent;
        this.f19522c = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        i.b(this.f19520a, this.f19521b, this.f19522c);
    }
}
