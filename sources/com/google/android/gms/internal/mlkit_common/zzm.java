package com.google.android.gms.internal.mlkit_common;

import java.util.concurrent.Callable;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzm implements Callable {
    public final /* synthetic */ String zza;

    public /* synthetic */ zzm(String str) {
        this.zza = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        return zzo.zzc(this.zza);
    }
}
