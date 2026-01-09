package com.google.android.gms.internal.ads;

import android.os.Bundle;
import com.google.android.gms.common.internal.BaseGmsClient;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzbba implements BaseGmsClient.BaseConnectionCallbacks {
    public static final /* synthetic */ int zzd = 0;
    final /* synthetic */ zzbas zza;
    final /* synthetic */ zzbzp zzb;
    final /* synthetic */ zzbbc zzc;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbba(zzbbc zzbbcVar, zzbas zzbasVar, zzbzp zzbzpVar) {
        this.zza = zzbasVar;
        this.zzb = zzbzpVar;
        this.zzc = zzbbcVar;
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnected(Bundle bundle) {
        Object obj;
        boolean z10;
        zzbar zzbarVar;
        zzbbc zzbbcVar = this.zzc;
        obj = zzbbcVar.zzd;
        synchronized (obj) {
            z10 = zzbbcVar.zzb;
            if (!z10) {
                zzbbcVar.zzb = true;
                zzbarVar = zzbbcVar.zza;
                if (zzbarVar == null) {
                    return;
                }
                zzgcd zzgcdVar = zzbzk.zza;
                zzbas zzbasVar = this.zza;
                zzbzp zzbzpVar = this.zzb;
                zzbzpVar.addListener(new zzbay(zzbzpVar, zzgcdVar.zza(new zzbax(this, zzbarVar, zzbasVar, zzbzpVar))), zzbzk.zzg);
            }
        }
    }

    @Override // com.google.android.gms.common.internal.BaseGmsClient.BaseConnectionCallbacks
    public final void onConnectionSuspended(int i10) {
    }
}
