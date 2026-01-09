package com.google.android.gms.internal.ads;

import android.content.Context;
import android.os.Looper;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzir {
    final Context zza;
    zzdg zzb;
    zzfuo zzc;
    zzfuo zzd;
    zzfuo zze;
    zzfuo zzf;
    zzfuo zzg;
    zzftl zzh;
    Looper zzi;
    int zzj;
    zze zzk;
    int zzl;
    boolean zzm;
    zzma zzn;
    long zzo;
    long zzp;
    boolean zzq;
    boolean zzr;
    String zzs;
    zzib zzt;

    public zzir(Context context, zzcdr zzcdrVar) {
        zzik zzikVar = new zzik(zzcdrVar);
        zzil zzilVar = new zzil(context);
        zzim zzimVar = new zzim(context);
        zzin zzinVar = new zzin();
        zzio zzioVar = new zzio(context);
        zzip zzipVar = new zzip();
        context.getClass();
        this.zza = context;
        this.zzc = zzikVar;
        this.zzd = zzilVar;
        this.zze = zzimVar;
        this.zzf = zzinVar;
        this.zzg = zzioVar;
        this.zzh = zzipVar;
        this.zzi = zzeu.zzz();
        this.zzk = zze.zza;
        this.zzl = 1;
        this.zzm = true;
        this.zzn = zzma.zzb;
        this.zzt = new zzib(0.97f, 1.03f, 1000L, 1.0E-7f, zzeu.zzs(20L), zzeu.zzs(500L), 0.999f, null);
        this.zzb = zzdg.zza;
        this.zzo = 500L;
        this.zzp = 2000L;
        this.zzq = true;
        this.zzs = "";
        this.zzj = -1000;
        if (zzeu.zza >= 35) {
            int i10 = zzih.zza;
        }
    }

    public static /* synthetic */ zzux zza(Context context) {
        return new zzul(context, new zzacw());
    }
}
