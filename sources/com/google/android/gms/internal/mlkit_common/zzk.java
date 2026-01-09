package com.google.android.gms.internal.mlkit_common;

import android.system.Os;
import java.util.concurrent.Callable;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzk implements Callable {
    public final /* synthetic */ String zza;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return Os.lstat(this.zza);
    }
}
