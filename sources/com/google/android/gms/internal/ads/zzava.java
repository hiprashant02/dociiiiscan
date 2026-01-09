package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzava implements Callable {
    public final /* synthetic */ Context zza;

    public /* synthetic */ zzava(zzavb zzavbVar, Context context) {
        this.zza = context;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Context context = this.zza;
        try {
            return zzfmz.zza(context, context.getPackageName(), Integer.toString(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode));
        } catch (Throwable unused) {
            return null;
        }
    }
}
