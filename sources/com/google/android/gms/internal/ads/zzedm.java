package com.google.android.gms.internal.ads;

import android.os.RemoteException;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzedm implements zzcqe {
    public final /* synthetic */ zzeci zza;

    public /* synthetic */ zzedm(zzeci zzeciVar) {
        this.zza = zzeciVar;
    }

    @Override // com.google.android.gms.internal.ads.zzcqe
    public final com.google.android.gms.ads.internal.client.zzea zza() {
        try {
            return ((zzbqx) this.zza.zzb).zze();
        } catch (RemoteException e10) {
            throw new zzfbw(e10);
        }
    }
}
