package com.google.android.gms.internal.ads;

import android.content.Context;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzfio {
    private final Context zza;
    private final Executor zzb;
    private final zzgce zzc;
    private final com.google.android.gms.ads.internal.util.client.zzu zzd;
    private final zzfig zze;
    private final zzfgq zzf;

    public zzfio(Context context, Executor executor, zzgce zzgceVar, com.google.android.gms.ads.internal.util.client.zzu zzuVar, zzfig zzfigVar, zzfgq zzfgqVar) {
        this.zza = context;
        this.zzb = executor;
        this.zzc = zzgceVar;
        this.zzd = zzuVar;
        this.zze = zzfigVar;
        this.zzf = zzfgqVar;
    }

    public final void zzd(String str, com.google.android.gms.ads.internal.util.client.zzv zzvVar, zzfgn zzfgnVar, zzcxm zzcxmVar) {
        com.google.common.util.concurrent.f zzb;
        zzfgc zzfgcVar = null;
        if (zzfgq.zza() && ((Boolean) zzbeb.zzd.zze()).booleanValue()) {
            zzfgcVar = zzfgb.zza(this.zza, 14);
            zzfgcVar.zzi();
        }
        if (zzvVar != null) {
            zzb = new zzfif(zzvVar.zzb(), this.zzd, this.zzc, this.zze).zzd(str);
        } else {
            zzb = this.zzc.zzb(new zzfim(this, str));
        }
        zzgbs.zzr(zzb, new zzfin(this, zzfgcVar, zzfgnVar, zzcxmVar), this.zzb);
    }

    public final void zze(List list, com.google.android.gms.ads.internal.util.client.zzv zzvVar) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            zzd((String) it2.next(), zzvVar, null, null);
        }
    }
}
