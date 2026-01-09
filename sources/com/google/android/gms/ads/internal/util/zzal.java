package com.google.android.gms.ads.internal.util;

import com.google.android.gms.internal.ads.zzgcd;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzal implements Runnable {
    public final /* synthetic */ zzau zza;
    public final /* synthetic */ zzgcd zzb;

    public /* synthetic */ zzal(zzau zzauVar, zzgcd zzgcdVar) {
        this.zza = zzauVar;
        this.zzb = zzgcdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzau.zzd(this.zza, this.zzb);
    }
}
