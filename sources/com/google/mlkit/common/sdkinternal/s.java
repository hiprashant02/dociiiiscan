package com.google.mlkit.common.sdkinternal;

import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.mlkit.common.MlKitException;
import java.util.concurrent.Callable;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Callable f20224a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TaskCompletionSource f20225b;

    public /* synthetic */ s(Callable callable, TaskCompletionSource taskCompletionSource) {
        this.f20224a = callable;
        this.f20225b = taskCompletionSource;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Callable callable = this.f20224a;
        TaskCompletionSource taskCompletionSource = this.f20225b;
        try {
            taskCompletionSource.setResult(callable.call());
        } catch (MlKitException e10) {
            taskCompletionSource.setException(e10);
        } catch (Exception e11) {
            taskCompletionSource.setException(new MlKitException("Internal error has occurred when executing ML Kit tasks", 13, e11));
        }
    }
}
