package com.google.android.gms.internal.ads;

import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzbim implements zzbjj {
    @Override // com.google.android.gms.internal.ads.zzbjj
    public final void zza(Object obj, Map map) {
        com.google.android.gms.ads.internal.util.client.zzv zzvVar;
        zzcfs zzcfsVar = (zzcfs) obj;
        zzbjj zzbjjVar = zzbji.zza;
        String str = (String) map.get("u");
        if (str == null) {
            int i10 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("URL missing from httpTrack GMSG.");
            return;
        }
        zzcec zzcecVar = (zzcec) zzcfsVar;
        if (zzcecVar.zzD() != null) {
            zzvVar = zzcecVar.zzD().zzax;
        } else {
            zzvVar = null;
        }
        new com.google.android.gms.ads.internal.util.zzbw(zzcfsVar.getContext(), ((zzcfz) zzcfsVar).zzm().afmaVersion, str, null, zzvVar).zzb();
    }
}
