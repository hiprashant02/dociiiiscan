package com.google.android.gms.internal.ads;

import java.util.Map;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzfby implements zzbjj {
    public final /* synthetic */ zzfio zza;
    public final /* synthetic */ zzeat zzb;

    public /* synthetic */ zzfby(zzfio zzfioVar, zzeat zzeatVar) {
        this.zza = zzfioVar;
        this.zzb = zzeatVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbjj
    public final void zza(Object obj, Map map) {
        zzcec zzcecVar = (zzcec) obj;
        String str = (String) map.get("u");
        if (str == null) {
            int i10 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("URL missing from httpTrack GMSG.");
            return;
        }
        zzfau zzD = zzcecVar.zzD();
        if (zzD != null && !zzD.zzai) {
            this.zza.zzd(str, zzD.zzax, null, null);
            return;
        }
        zzfax zzR = ((zzcfo) zzcecVar).zzR();
        if (zzR == null) {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(new IllegalArgumentException("Common configuration cannot be null"), "BufferingGmsgHandlers.getBufferingHttpTrackGmsgHandler");
            return;
        }
        this.zzb.zzd(new zzeav(com.google.android.gms.ads.internal.zzv.zzC().currentTimeMillis(), zzR.zzb, str, 2));
    }
}
