package com.google.firebase.firestore.util;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.firestore.util.AsyncQueue;
import java.util.concurrent.Callable;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f19317a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Callable f19318b;

    public /* synthetic */ b(TaskCompletionSource taskCompletionSource, Callable callable) {
        this.f19317a = taskCompletionSource;
        this.f19318b = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AsyncQueue.c.j(this.f19317a, this.f19318b);
    }
}
