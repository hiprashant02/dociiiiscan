package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.Executor;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x implements Executor {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Executor f20231a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ CancellationToken f20232b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ CancellationTokenSource f20233c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f20234d;

    public /* synthetic */ x(Executor executor, CancellationToken cancellationToken, CancellationTokenSource cancellationTokenSource, TaskCompletionSource taskCompletionSource) {
        this.f20231a = executor;
        this.f20232b = cancellationToken;
        this.f20233c = cancellationTokenSource;
        this.f20234d = taskCompletionSource;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Executor executor = this.f20231a;
        CancellationToken cancellationToken = this.f20232b;
        CancellationTokenSource cancellationTokenSource = this.f20233c;
        TaskCompletionSource taskCompletionSource = this.f20234d;
        try {
            executor.execute(runnable);
        } catch (RuntimeException e10) {
            if (cancellationToken.isCancellationRequested()) {
                cancellationTokenSource.cancel();
            } else {
                taskCompletionSource.setException(e10);
            }
            throw e10;
        }
    }
}
