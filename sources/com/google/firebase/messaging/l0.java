package com.google.firebase.messaging;

import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class l0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Context f19544a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f19545b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f19546c;

    public /* synthetic */ l0(Context context, boolean z10, TaskCompletionSource taskCompletionSource) {
        this.f19544a = context;
        this.f19545b = z10;
        this.f19546c = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m0.a(this.f19544a, this.f19545b, this.f19546c);
    }
}
