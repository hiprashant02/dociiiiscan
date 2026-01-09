package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzbbn;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdpt implements zzcya, zzcwq, zzcvf, zzcvw, com.google.android.gms.ads.internal.client.zza, zzdam {
    private final zzbbg zza;
    private boolean zzb = false;

    public zzdpt(zzbbg zzbbgVar, zzeyp zzeypVar) {
        this.zza = zzbbgVar;
        zzbbgVar.zzc(2);
        if (zzeypVar != null) {
            zzbbgVar.zzc(IronSourceConstants.RV_API_HAS_AVAILABILITY_TRUE);
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final synchronized void onAdClicked() {
        if (!this.zzb) {
            this.zza.zzc(7);
            this.zzb = true;
            return;
        }
        this.zza.zzc(8);
    }

    @Override // com.google.android.gms.internal.ads.zzcya
    public final void zzdm(zzfbg zzfbgVar) {
        this.zza.zzb(new zzdpp(zzfbgVar));
    }

    @Override // com.google.android.gms.internal.ads.zzcvf
    public final void zzdz(com.google.android.gms.ads.internal.client.zze zzeVar) {
        switch (zzeVar.zza) {
            case 1:
                this.zza.zzc(101);
                return;
            case 2:
                this.zza.zzc(102);
                return;
            case 3:
                this.zza.zzc(5);
                return;
            case 4:
                this.zza.zzc(103);
                return;
            case 5:
                this.zza.zzc(104);
                return;
            case 6:
                this.zza.zzc(105);
                return;
            case 7:
                this.zza.zzc(106);
                return;
            default:
                this.zza.zzc(4);
                return;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzdam
    public final void zzh() {
        this.zza.zzc(1109);
    }

    @Override // com.google.android.gms.internal.ads.zzdam
    public final void zzi(zzbbn.zzb zzbVar) {
        zzdps zzdpsVar = new zzdps(zzbVar);
        zzbbg zzbbgVar = this.zza;
        zzbbgVar.zzb(zzdpsVar);
        zzbbgVar.zzc(1103);
    }

    @Override // com.google.android.gms.internal.ads.zzdam
    public final void zzj(zzbbn.zzb zzbVar) {
        zzdpq zzdpqVar = new zzdpq(zzbVar);
        zzbbg zzbbgVar = this.zza;
        zzbbgVar.zzb(zzdpqVar);
        zzbbgVar.zzc(IronSourceConstants.RV_API_HAS_AVAILABILITY_FALSE);
    }

    @Override // com.google.android.gms.internal.ads.zzdam
    public final void zzl(boolean z10) {
        int i10;
        if (true != z10) {
            i10 = 1108;
        } else {
            i10 = 1107;
        }
        this.zza.zzc(i10);
    }

    @Override // com.google.android.gms.internal.ads.zzdam
    public final void zzm(zzbbn.zzb zzbVar) {
        zzdpr zzdprVar = new zzdpr(zzbVar);
        zzbbg zzbbgVar = this.zza;
        zzbbgVar.zzb(zzdprVar);
        zzbbgVar.zzc(IronSourceConstants.RV_CHECK_PLACEMENT_CAPPED);
    }

    @Override // com.google.android.gms.internal.ads.zzdam
    public final void zzn(boolean z10) {
        int i10;
        if (true != z10) {
            i10 = 1106;
        } else {
            i10 = 1105;
        }
        this.zza.zzc(i10);
    }

    @Override // com.google.android.gms.internal.ads.zzcvw
    public final synchronized void zzs() {
        this.zza.zzc(6);
    }

    @Override // com.google.android.gms.internal.ads.zzcwq
    public final void zzt() {
        this.zza.zzc(3);
    }

    @Override // com.google.android.gms.internal.ads.zzcya
    public final void zzdl(zzbuy zzbuyVar) {
    }
}
