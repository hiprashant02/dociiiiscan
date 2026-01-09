package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.rewarded.OnAdMetadataChangedListener;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzezx implements OnAdMetadataChangedListener, zzcwq, zzcvf, zzcvc, zzcvs, zzcxo, zzeyi, zzddc {
    private final zzfcy zza;
    private final AtomicReference zzb = new AtomicReference();
    private final AtomicReference zzc = new AtomicReference();
    private final AtomicReference zzd = new AtomicReference();
    private final AtomicReference zze = new AtomicReference();
    private final AtomicReference zzf = new AtomicReference();
    private final AtomicReference zzg = new AtomicReference();
    private final AtomicReference zzh = new AtomicReference();
    private zzezx zzi = null;

    public zzezx(zzfcy zzfcyVar) {
        this.zza = zzfcyVar;
    }

    @Override // com.google.android.gms.ads.rewarded.OnAdMetadataChangedListener
    public final void onAdMetadataChanged() {
        zzezx zzezxVar = this.zzi;
        if (zzezxVar != null) {
            zzezxVar.onAdMetadataChanged();
        } else {
            zzexz.zza(this.zzb, new zzezl());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcvc
    public final void zza() {
        zzezx zzezxVar = this.zzi;
        if (zzezxVar != null) {
            zzezxVar.zza();
            return;
        }
        this.zza.zza();
        zzexz.zza(this.zzd, new zzezt());
        zzexz.zza(this.zze, new zzezu());
    }

    @Override // com.google.android.gms.internal.ads.zzcvc
    public final void zzb() {
        zzezx zzezxVar = this.zzi;
        if (zzezxVar != null) {
            zzezxVar.zzb();
        } else {
            zzexz.zza(this.zze, new zzezv());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcvc
    public final void zzc() {
        zzezx zzezxVar = this.zzi;
        if (zzezxVar != null) {
            zzezxVar.zzc();
            return;
        }
        AtomicReference atomicReference = this.zzd;
        zzexz.zza(atomicReference, new zzezf());
        zzexz.zza(this.zze, new zzezg());
        zzexz.zza(atomicReference, new zzezh());
    }

    @Override // com.google.android.gms.internal.ads.zzddc
    public final void zzdd() {
        zzezx zzezxVar = this.zzi;
        if (zzezxVar != null) {
            zzezxVar.zzdd();
        } else {
            zzexz.zza(this.zzd, new zzezm());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcvc
    public final void zzdq(zzbvk zzbvkVar, String str, String str2) {
        zzezx zzezxVar = this.zzi;
        if (zzezxVar != null) {
            zzezxVar.zzdq(zzbvkVar, str, str2);
            return;
        }
        zzexz.zza(this.zzd, new zzezw(zzbvkVar));
        zzexz.zza(this.zzf, new zzezc(zzbvkVar, str, str2));
        zzexz.zza(this.zze, new zzezd(zzbvkVar));
        zzexz.zza(this.zzg, new zzeze(zzbvkVar, str, str2));
    }

    @Override // com.google.android.gms.internal.ads.zzcvf
    public final void zzdz(com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzezx zzezxVar = this.zzi;
        if (zzezxVar != null) {
            zzezxVar.zzdz(zzeVar);
            return;
        }
        int i10 = zzeVar.zza;
        AtomicReference atomicReference = this.zzc;
        zzexz.zza(atomicReference, new zzezq(zzeVar));
        zzexz.zza(atomicReference, new zzezr(i10));
        zzexz.zza(this.zze, new zzezs(i10));
    }

    @Override // com.google.android.gms.internal.ads.zzcvc
    public final void zze() {
        zzezx zzezxVar = this.zzi;
        if (zzezxVar != null) {
            zzezxVar.zze();
        } else {
            zzexz.zza(this.zze, new zzezp());
        }
    }

    @Override // com.google.android.gms.internal.ads.zzcvc
    public final void zzf() {
        zzezx zzezxVar = this.zzi;
        if (zzezxVar != null) {
            zzezxVar.zzf();
        } else {
            zzexz.zza(this.zze, new zzezb());
        }
    }

    public final void zzg(OnAdMetadataChangedListener onAdMetadataChangedListener) {
        this.zzb.set(onAdMetadataChangedListener);
    }

    @Override // com.google.android.gms.internal.ads.zzcxo
    public final void zzh(com.google.android.gms.ads.internal.client.zzt zztVar) {
        zzezx zzezxVar = this.zzi;
        if (zzezxVar != null) {
            zzezxVar.zzh(zztVar);
        } else {
            zzexz.zza(this.zzh, new zzezi(zztVar));
        }
    }

    public final void zzi(com.google.android.gms.ads.internal.client.zzdq zzdqVar) {
        this.zzh.set(zzdqVar);
    }

    public final void zzj(zzbwg zzbwgVar) {
        this.zzd.set(zzbwgVar);
    }

    public final void zzk(zzbwk zzbwkVar) {
        this.zzc.set(zzbwkVar);
    }

    @Override // com.google.android.gms.internal.ads.zzeyi
    public final void zzl(zzeyi zzeyiVar) {
        this.zzi = (zzezx) zzeyiVar;
    }

    @Deprecated
    public final void zzm(zzbvq zzbvqVar) {
        this.zze.set(zzbvqVar);
    }

    @Deprecated
    public final void zzn(zzbvl zzbvlVar) {
        this.zzg.set(zzbvlVar);
    }

    public final void zzo(zzbwl zzbwlVar) {
        this.zzf.set(zzbwlVar);
    }

    @Override // com.google.android.gms.internal.ads.zzcvs
    public final void zzr(com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzezx zzezxVar = this.zzi;
        if (zzezxVar != null) {
            zzezxVar.zzr(zzeVar);
            return;
        }
        AtomicReference atomicReference = this.zzd;
        zzexz.zza(atomicReference, new zzezn(zzeVar));
        zzexz.zza(atomicReference, new zzezo(zzeVar));
    }

    @Override // com.google.android.gms.internal.ads.zzcwq
    public final void zzt() {
        zzezx zzezxVar = this.zzi;
        if (zzezxVar != null) {
            zzezxVar.zzt();
            return;
        }
        zzexz.zza(this.zzc, new zzezj());
        zzexz.zza(this.zze, new zzezk());
    }

    @Override // com.google.android.gms.internal.ads.zzddc
    public final void zzu() {
    }
}
