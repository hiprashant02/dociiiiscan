package com.google.android.gms.internal.ads;

import com.google.android.gms.ads.admanager.AppEventListener;
import com.google.android.gms.ads.rewarded.OnAdMetadataChangedListener;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzczm implements AppEventListener, OnAdMetadataChangedListener, zzcvc, com.google.android.gms.ads.internal.client.zza, zzcxo, zzcvw, zzcxb, com.google.android.gms.ads.internal.overlay.zzr, zzcvs, zzddc {
    private final zzczj zza = new zzczj(this, null);
    private zzejr zzb;
    private zzejv zzc;
    private zzews zzd;
    private zzezx zze;

    private static void zzn(Object obj, zzczk zzczkVar) {
        if (obj != null) {
            zzczkVar.zza(obj);
        }
    }

    @Override // com.google.android.gms.ads.internal.client.zza
    public final void onAdClicked() {
        zzn(this.zzb, new zzcyc());
        zzn(this.zzc, new zzcyd());
    }

    @Override // com.google.android.gms.ads.rewarded.OnAdMetadataChangedListener
    public final void onAdMetadataChanged() {
        zzn(this.zze, new zzcyi());
    }

    @Override // com.google.android.gms.ads.admanager.AppEventListener
    public final void onAppEvent(String str, String str2) {
        zzn(this.zzb, new zzcyo(str, str2));
    }

    @Override // com.google.android.gms.internal.ads.zzcvc
    public final void zza() {
        zzn(this.zzb, new zzczh());
        zzn(this.zze, new zzczi());
    }

    @Override // com.google.android.gms.internal.ads.zzcvc
    public final void zzb() {
        zzn(this.zzb, new zzcza());
        zzn(this.zze, new zzczb());
    }

    @Override // com.google.android.gms.internal.ads.zzcvc
    public final void zzc() {
        zzn(this.zzb, new zzcyj());
        zzn(this.zze, new zzcyk());
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdE() {
        zzn(this.zzd, new zzcyv());
    }

    @Override // com.google.android.gms.internal.ads.zzddc
    public final void zzdd() {
        zzn(this.zzb, new zzcyx());
        zzn(this.zzc, new zzczc());
        zzn(this.zze, new zzczd());
        zzn(this.zzd, new zzcze());
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdi() {
        zzn(this.zzd, new zzcyh());
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdo() {
        zzn(this.zzd, new zzcyu());
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdp() {
        zzn(this.zzd, new zzcyq());
    }

    @Override // com.google.android.gms.internal.ads.zzcvc
    public final void zzdq(zzbvk zzbvkVar, String str, String str2) {
        zzn(this.zzb, new zzcyl(zzbvkVar, str, str2));
        zzn(this.zze, new zzcyn(zzbvkVar, str, str2));
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzdr() {
        zzn(this.zzd, new zzcyw());
    }

    @Override // com.google.android.gms.ads.internal.overlay.zzr
    public final void zzds(int i10) {
        zzn(this.zzd, new zzcyy(i10));
    }

    @Override // com.google.android.gms.internal.ads.zzcvc
    public final void zze() {
        zzn(this.zzb, new zzcyb());
        zzn(this.zze, new zzcym());
    }

    @Override // com.google.android.gms.internal.ads.zzcvc
    public final void zzf() {
        zzn(this.zzb, new zzcye());
        zzn(this.zze, new zzcyf());
    }

    @Override // com.google.android.gms.internal.ads.zzcxb
    public final void zzg() {
        zzn(this.zzd, new zzcyz());
    }

    @Override // com.google.android.gms.internal.ads.zzcxo
    public final void zzh(com.google.android.gms.ads.internal.client.zzt zztVar) {
        zzn(this.zzb, new zzcyr(zztVar));
        zzn(this.zze, new zzcys(zztVar));
        zzn(this.zzd, new zzcyt(zztVar));
    }

    public final zzczj zzi() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzcvs
    public final void zzr(com.google.android.gms.ads.internal.client.zze zzeVar) {
        zzn(this.zze, new zzczf(zzeVar));
        zzn(this.zzb, new zzczg(zzeVar));
    }

    @Override // com.google.android.gms.internal.ads.zzcvw
    public final void zzs() {
        zzn(this.zzb, new zzcyg());
    }

    @Override // com.google.android.gms.internal.ads.zzddc
    public final void zzu() {
        zzn(this.zzb, new zzcyp());
    }
}
