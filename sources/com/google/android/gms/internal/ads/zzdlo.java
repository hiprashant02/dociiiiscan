package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdlo {
    private final Executor zza;
    private final zzcne zzb;
    private final zzdcw zzc;
    private final zzclx zzd;

    public zzdlo(Executor executor, zzcne zzcneVar, zzdcw zzdcwVar, zzclx zzclxVar) {
        this.zza = executor;
        this.zzc = zzdcwVar;
        this.zzb = zzcneVar;
        this.zzd = zzclxVar;
    }

    public final void zzc(zzcel zzcelVar) {
        if (zzcelVar == null) {
            return;
        }
        zzdcw zzdcwVar = this.zzc;
        zzdcwVar.zza(zzcelVar.zzF());
        zzdlk zzdlkVar = new zzdlk(zzcelVar);
        Executor executor = this.zza;
        zzdcwVar.zzo(zzdlkVar, executor);
        zzdcwVar.zzo(new zzdll(zzcelVar), executor);
        zzcne zzcneVar = this.zzb;
        zzdcwVar.zzo(zzcneVar, executor);
        zzcneVar.zzf(zzcelVar);
        zzcgd zzN = zzcelVar.zzN();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzkk)).booleanValue() && zzN != null) {
            zzclx zzclxVar = this.zzd;
            zzN.zzL(zzclxVar);
            zzN.zzM(zzclxVar, null, null);
        }
        zzcelVar.zzag("/trackActiveViewUnit", new zzdlm(this));
        zzcelVar.zzag("/untrackActiveViewUnit", new zzdln(this));
    }
}
