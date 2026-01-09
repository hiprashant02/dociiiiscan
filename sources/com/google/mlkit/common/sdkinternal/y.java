package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.Callable;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ k f20235a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CancellationToken f20236b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CancellationTokenSource f20237c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ Callable f20238d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f20239e;

    public /* synthetic */ y(k kVar, CancellationToken cancellationToken, CancellationTokenSource cancellationTokenSource, Callable callable, TaskCompletionSource taskCompletionSource) {
        this.f20235a = kVar;
        this.f20236b = cancellationToken;
        this.f20237c = cancellationTokenSource;
        this.f20238d = callable;
        this.f20239e = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f20235a.g(this.f20236b, this.f20237c, this.f20238d, this.f20239e);
    }
}
