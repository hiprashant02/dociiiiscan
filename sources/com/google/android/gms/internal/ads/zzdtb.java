package com.google.android.gms.internal.ads;

import android.os.RemoteException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdtb implements Runnable {
    public final /* synthetic */ zzdti zza;
    public final /* synthetic */ zzblo zzb;

    public /* synthetic */ zzdtb(zzdti zzdtiVar, zzblo zzbloVar) {
        this.zza = zzdtiVar;
        this.zzb = zzbloVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzdti zzdtiVar = this.zza;
        try {
            this.zzb.zzb(zzdtiVar.zzg());
        } catch (RemoteException e10) {
            int i10 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzh("", e10);
        }
    }
}
