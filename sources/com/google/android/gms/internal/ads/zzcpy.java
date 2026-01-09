package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzcpy {
    private final zzcxv zza;
    private final zzdab zzb;

    public zzcpy(zzcxv zzcxvVar, zzdab zzdabVar) {
        this.zza = zzcxvVar;
        this.zzb = zzdabVar;
    }

    public final zzcxv zza() {
        return this.zza;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzdab zzb() {
        return this.zzb;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final zzdcu zzc() {
        zzdab zzdabVar = this.zzb;
        if (zzdabVar != null) {
            return new zzdcu(zzdabVar, zzbzk.zzg);
        }
        return new zzdcu(new zzcpx(this), zzbzk.zzg);
    }
}
