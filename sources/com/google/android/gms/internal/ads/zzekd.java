package com.google.android.gms.internal.ads;

import android.os.RemoteException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzekd implements zzcvf {
    public final /* synthetic */ zzejr zza;
    public final /* synthetic */ zzbmc zzb;

    public /* synthetic */ zzekd(zzejr zzejrVar, zzbmc zzbmcVar) {
        this.zza = zzejrVar;
        this.zzb = zzbmcVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcvf
    public final void zzdz(com.google.android.gms.ads.internal.client.zze zzeVar) {
        this.zza.zzdz(zzeVar);
        zzbmc zzbmcVar = this.zzb;
        if (zzbmcVar != null) {
            try {
                zzbmcVar.zzf(zzeVar);
            } catch (RemoteException e10) {
                com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e10);
            }
        }
        if (zzbmcVar != null) {
            try {
                zzbmcVar.zze(zzeVar.zza);
            } catch (RemoteException e11) {
                com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e11);
            }
        }
    }
}
