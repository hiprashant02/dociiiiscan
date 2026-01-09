package com.google.android.gms.internal.ads;

import android.os.RemoteException;
import com.ironsource.da;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzdiv implements zzbjj {
    public final /* synthetic */ zzdiw zza;
    public final /* synthetic */ zzbhk zzb;

    public /* synthetic */ zzdiv(zzdiw zzdiwVar, zzbhk zzbhkVar) {
        this.zza = zzdiwVar;
        this.zzb = zzbhkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbjj
    public final void zza(Object obj, Map map) {
        zzdiw zzdiwVar = this.zza;
        try {
            zzdiwVar.zzb = Long.valueOf(Long.parseLong((String) map.get(da.a.f23979d)));
        } catch (NumberFormatException unused) {
            int i10 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzg("Failed to call parse unconfirmedClickTimestamp.");
        }
        zzbhk zzbhkVar = this.zzb;
        zzdiwVar.zza = (String) map.get("id");
        String str = (String) map.get("asset_id");
        if (zzbhkVar == null) {
            int i11 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zze("Received unconfirmed click but UnconfirmedClickListener is null.");
            return;
        }
        try {
            zzbhkVar.zzf(str);
        } catch (RemoteException e10) {
            com.google.android.gms.ads.internal.util.client.zzo.zzl("#007 Could not call remote method.", e10);
        }
    }
}
