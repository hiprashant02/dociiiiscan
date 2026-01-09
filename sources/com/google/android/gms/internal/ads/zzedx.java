package com.google.android.gms.internal.ads;

import com.google.android.gms.dynamic.IObjectWrapper;
import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzedx extends zzbvu implements zzcwm {
    private zzbvv zza;
    private zzcwl zzb;
    private zzddn zzc;

    @Override // com.google.android.gms.internal.ads.zzcwm
    public final synchronized void zza(zzcwl zzcwlVar) {
        this.zzb = zzcwlVar;
    }

    public final synchronized void zzc(zzbvv zzbvvVar) {
        this.zza = zzbvvVar;
    }

    public final synchronized void zzd(zzddn zzddnVar) {
        this.zzc = zzddnVar;
    }

    @Override // com.google.android.gms.internal.ads.zzbvv
    public final synchronized void zze(IObjectWrapper iObjectWrapper) {
        zzbvv zzbvvVar = this.zza;
        if (zzbvvVar != null) {
            ((zzehc) zzbvvVar).zzb.onAdClicked();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbvv
    public final synchronized void zzf(IObjectWrapper iObjectWrapper) {
        zzbvv zzbvvVar = this.zza;
        if (zzbvvVar != null) {
            zzbvvVar.zzf(iObjectWrapper);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbvv
    public final synchronized void zzg(IObjectWrapper iObjectWrapper, int i10) {
        zzcwl zzcwlVar = this.zzb;
        if (zzcwlVar != null) {
            zzcwlVar.zza(i10);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbvv
    public final synchronized void zzh(IObjectWrapper iObjectWrapper) {
        zzbvv zzbvvVar = this.zza;
        if (zzbvvVar != null) {
            ((zzehc) zzbvvVar).zzc.zzb();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbvv
    public final synchronized void zzi(IObjectWrapper iObjectWrapper) {
        zzcwl zzcwlVar = this.zzb;
        if (zzcwlVar != null) {
            zzcwlVar.zzd();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbvv
    public final synchronized void zzj(IObjectWrapper iObjectWrapper) {
        zzbvv zzbvvVar = this.zza;
        if (zzbvvVar != null) {
            ((zzehc) zzbvvVar).zza.zzdp();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbvv
    public final synchronized void zzk(IObjectWrapper iObjectWrapper, int i10) {
        zzddn zzddnVar = this.zzc;
        if (zzddnVar != null) {
            zzeci zzeciVar = ((zzeha) zzddnVar).zzc;
            int i11 = com.google.android.gms.ads.internal.util.zze.zza;
            com.google.android.gms.ads.internal.util.client.zzo.zzj("Fail to initialize adapter ".concat(String.valueOf(zzeciVar.zza)));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbvv
    public final synchronized void zzl(IObjectWrapper iObjectWrapper) {
        zzddn zzddnVar = this.zzc;
        if (zzddnVar != null) {
            Executor zzc = zzehd.zzc(((zzeha) zzddnVar).zzd);
            zzeci zzeciVar = ((zzeha) zzddnVar).zzc;
            zzfau zzfauVar = ((zzeha) zzddnVar).zzb;
            zzc.execute(new zzegz((zzeha) zzddnVar, ((zzeha) zzddnVar).zza, zzfauVar, zzeciVar));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbvv
    public final synchronized void zzm(IObjectWrapper iObjectWrapper, zzbvw zzbvwVar) {
        zzbvv zzbvvVar = this.zza;
        if (zzbvvVar != null) {
            ((zzehc) zzbvvVar).zzd.zza(zzbvwVar);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbvv
    public final synchronized void zzn(IObjectWrapper iObjectWrapper) {
        zzbvv zzbvvVar = this.zza;
        if (zzbvvVar != null) {
            ((zzehc) zzbvvVar).zzd.zza(null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbvv
    public final synchronized void zzo(IObjectWrapper iObjectWrapper) {
        zzbvv zzbvvVar = this.zza;
        if (zzbvvVar != null) {
            ((zzehc) zzbvvVar).zzc.zze();
        }
    }

    @Override // com.google.android.gms.internal.ads.zzbvv
    public final synchronized void zzp(IObjectWrapper iObjectWrapper) {
        zzbvv zzbvvVar = this.zza;
        if (zzbvvVar != null) {
            ((zzehc) zzbvvVar).zzd.zzc();
        }
    }
}
