package com.google.android.gms.internal.mlkit_common;

import android.system.Os;
import java.io.FileDescriptor;
import java.util.concurrent.Callable;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzl implements Callable {
    public final /* synthetic */ FileDescriptor zza;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return Os.fstat(this.zza);
    }
}
