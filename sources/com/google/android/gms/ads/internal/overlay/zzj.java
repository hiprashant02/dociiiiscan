package com.google.android.gms.ads.internal.overlay;

import android.graphics.drawable.Drawable;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzj implements Runnable {
    public final /* synthetic */ zzk zza;
    public final /* synthetic */ Drawable zzb;

    public /* synthetic */ zzj(zzk zzkVar, Drawable drawable) {
        this.zza = zzkVar;
        this.zzb = drawable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zza.zzb.getWindow().setBackgroundDrawable(this.zzb);
    }
}
