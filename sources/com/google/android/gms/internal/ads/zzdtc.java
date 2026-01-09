package com.google.android.gms.internal.ads;

import android.text.TextUtils;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdtc implements Runnable {
    public final /* synthetic */ zzbzp zza;

    public /* synthetic */ zzdtc(zzdti zzdtiVar, zzbzp zzbzpVar) {
        this.zza = zzbzpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String zzc = com.google.android.gms.ads.internal.zzv.zzp().zzi().zzg().zzc();
        boolean isEmpty = TextUtils.isEmpty(zzc);
        zzbzp zzbzpVar = this.zza;
        if (!isEmpty) {
            zzbzpVar.zzc(zzc);
        } else {
            zzbzpVar.zzd(new Exception());
        }
    }
}
