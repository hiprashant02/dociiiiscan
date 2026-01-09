package com.google.android.gms.internal.ads;

import android.os.Handler;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzpx {
    private final Handler zza;
    private final zzpy zzb;

    public zzpx(Handler handler, zzpy zzpyVar) {
        this.zza = zzpyVar == null ? null : handler;
        this.zzb = zzpyVar;
    }

    public static /* synthetic */ void zza(zzpx zzpxVar, zzhy zzhyVar) {
        int i10 = zzeu.zza;
        zzpxVar.zzb.zze(zzhyVar);
    }

    public static /* synthetic */ void zzb(zzpx zzpxVar, String str) {
        int i10 = zzeu.zza;
        zzpxVar.zzb.zzc(str);
    }

    public static /* synthetic */ void zzc(zzpx zzpxVar, long j10) {
        int i10 = zzeu.zza;
        zzpxVar.zzb.zzg(j10);
    }

    public static /* synthetic */ void zzd(zzpx zzpxVar, zzpz zzpzVar) {
        int i10 = zzeu.zza;
        zzpxVar.zzb.zzj(zzpzVar);
    }

    public static /* synthetic */ void zze(zzpx zzpxVar, int i10, long j10, long j11) {
        int i11 = zzeu.zza;
        zzpxVar.zzb.zzk(i10, j10, j11);
    }

    public static /* synthetic */ void zzf(zzpx zzpxVar, Exception exc) {
        int i10 = zzeu.zza;
        zzpxVar.zzb.zzh(exc);
    }

    public static /* synthetic */ void zzg(zzpx zzpxVar, Exception exc) {
        int i10 = zzeu.zza;
        zzpxVar.zzb.zza(exc);
    }

    public static /* synthetic */ void zzh(zzpx zzpxVar, zzz zzzVar, zzhz zzhzVar) {
        int i10 = zzeu.zza;
        zzpxVar.zzb.zzf(zzzVar, zzhzVar);
    }

    public static /* synthetic */ void zzi(zzpx zzpxVar, boolean z10) {
        int i10 = zzeu.zza;
        zzpxVar.zzb.zzn(z10);
    }

    public static /* synthetic */ void zzj(zzpx zzpxVar, zzpz zzpzVar) {
        int i10 = zzeu.zza;
        zzpxVar.zzb.zzi(zzpzVar);
    }

    public static /* synthetic */ void zzk(zzpx zzpxVar, String str, long j10, long j11) {
        int i10 = zzeu.zza;
        zzpxVar.zzb.zzb(str, j10, j11);
    }

    public static /* synthetic */ void zzl(zzpx zzpxVar, zzhy zzhyVar) {
        zzhyVar.zza();
        int i10 = zzeu.zza;
        zzpxVar.zzb.zzd(zzhyVar);
    }

    public final void zzm(Exception exc) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzpr(this, exc));
        }
    }

    public final void zzn(Exception exc) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzps(this, exc));
        }
    }

    public final void zzo(zzpz zzpzVar) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzpp(this, zzpzVar));
        }
    }

    public final void zzp(zzpz zzpzVar) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzpq(this, zzpzVar));
        }
    }

    public final void zzq(String str, long j10, long j11) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzpv(this, str, j10, j11));
        }
    }

    public final void zzr(String str) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzpw(this, str));
        }
    }

    public final void zzs(zzhy zzhyVar) {
        zzhyVar.zza();
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzpm(this, zzhyVar));
        }
    }

    public final void zzt(zzhy zzhyVar) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzpl(this, zzhyVar));
        }
    }

    public final void zzu(zzz zzzVar, zzhz zzhzVar) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzpt(this, zzzVar, zzhzVar));
        }
    }

    public final void zzv(long j10) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzpn(this, j10));
        }
    }

    public final void zzw(boolean z10) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzpu(this, z10));
        }
    }

    public final void zzx(int i10, long j10, long j11) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzpo(this, i10, j10, j11));
        }
    }
}
