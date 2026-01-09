package com.google.android.gms.internal.mlkit_common;

import java.io.FileDescriptor;
import java.util.concurrent.Callable;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzn implements Callable {
    public final /* synthetic */ FileDescriptor zza;

    public /* synthetic */ zzn(FileDescriptor fileDescriptor) {
        this.zza = fileDescriptor;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        zzq zze;
        zze = zzo.zze(zzo.zzc.invoke(zzo.zzg, this.zza));
        return zze;
    }
}
