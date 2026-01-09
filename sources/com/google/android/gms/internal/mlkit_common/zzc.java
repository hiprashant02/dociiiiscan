package com.google.android.gms.internal.mlkit_common;

import android.content.Context;
import androidx.core.content.b;
import java.util.concurrent.Callable;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzc implements Callable {
    public final /* synthetic */ Context zza;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Context context = this.zza;
        int i10 = zzj.zza;
        return b.getExternalFilesDirs(context, null);
    }
}
