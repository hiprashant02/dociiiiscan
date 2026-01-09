package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.tasks.TaskCompletionSource;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f20229a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f20230b;

    public /* synthetic */ w(k kVar, TaskCompletionSource taskCompletionSource) {
        this.f20229a = kVar;
        this.f20230b = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f20229a.h(this.f20230b);
    }
}
