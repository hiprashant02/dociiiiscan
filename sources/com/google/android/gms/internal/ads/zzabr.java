package com.google.android.gms.internal.ads;

import android.os.Handler;
import android.os.SystemClock;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzabr {
    private final Handler zza;
    private final zzabs zzb;

    public zzabr(Handler handler, zzabs zzabsVar) {
        if (zzabsVar != null) {
            handler.getClass();
        } else {
            handler = null;
        }
        this.zza = handler;
        this.zzb = zzabsVar;
    }

    public static /* synthetic */ void zza(zzabr zzabrVar, Exception exc) {
        int i10 = zzeu.zza;
        zzabrVar.zzb.zzo(exc);
    }

    public static /* synthetic */ void zzb(zzabr zzabrVar, String str) {
        int i10 = zzeu.zza;
        zzabrVar.zzb.zzq(str);
    }

    public static /* synthetic */ void zzc(zzabr zzabrVar, long j10, int i10) {
        int i11 = zzeu.zza;
        zzabrVar.zzb.zzt(j10, i10);
    }

    public static /* synthetic */ void zzd(zzabr zzabrVar, int i10, long j10) {
        int i11 = zzeu.zza;
        zzabrVar.zzb.zzl(i10, j10);
    }

    public static /* synthetic */ void zze(zzabr zzabrVar, zzcd zzcdVar) {
        int i10 = zzeu.zza;
        zzabrVar.zzb.zzv(zzcdVar);
    }

    public static /* synthetic */ void zzf(zzabr zzabrVar, zzhy zzhyVar) {
        zzhyVar.zza();
        int i10 = zzeu.zza;
        zzabrVar.zzb.zzr(zzhyVar);
    }

    public static /* synthetic */ void zzg(zzabr zzabrVar, zzz zzzVar, zzhz zzhzVar) {
        int i10 = zzeu.zza;
        zzabrVar.zzb.zzu(zzzVar, zzhzVar);
    }

    public static /* synthetic */ void zzh(zzabr zzabrVar, Object obj, long j10) {
        int i10 = zzeu.zza;
        zzabrVar.zzb.zzm(obj, j10);
    }

    public static /* synthetic */ void zzi(zzabr zzabrVar, zzhy zzhyVar) {
        int i10 = zzeu.zza;
        zzabrVar.zzb.zzs(zzhyVar);
    }

    public static /* synthetic */ void zzj(zzabr zzabrVar, String str, long j10, long j11) {
        int i10 = zzeu.zza;
        zzabrVar.zzb.zzp(str, j10, j11);
    }

    public final void zzk(String str, long j10, long j11) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzabh(this, str, j10, j11));
        }
    }

    public final void zzl(String str) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzabq(this, str));
        }
    }

    public final void zzm(zzhy zzhyVar) {
        zzhyVar.zza();
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzabp(this, zzhyVar));
        }
    }

    public final void zzn(int i10, long j10) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzabj(this, i10, j10));
        }
    }

    public final void zzo(zzhy zzhyVar) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzabn(this, zzhyVar));
        }
    }

    public final void zzp(zzz zzzVar, zzhz zzhzVar) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzabo(this, zzzVar, zzhzVar));
        }
    }

    public final void zzq(Object obj) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzabk(this, obj, SystemClock.elapsedRealtime()));
        }
    }

    public final void zzr(long j10, int i10) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzabl(this, j10, i10));
        }
    }

    public final void zzs(Exception exc) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzabm(this, exc));
        }
    }

    public final void zzt(zzcd zzcdVar) {
        Handler handler = this.zza;
        if (handler != null) {
            handler.post(new zzabi(this, zzcdVar));
        }
    }
}
