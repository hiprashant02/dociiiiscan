package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzbwe extends zzaxx implements zzbwg {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbwe(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.rewarded.client.IRewardedAdCallback");
    }

    @Override // com.google.android.gms.internal.ads.zzbwg
    public final void zze() {
        zzda(7, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbwg
    public final void zzf() {
        zzda(6, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbwg
    public final void zzg() {
        zzda(2, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbwg
    public final void zzh(int i10) {
        Parcel zza = zza();
        zza.writeInt(i10);
        zzda(4, zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbwg
    public final void zzi(com.google.android.gms.ads.internal.client.zze zzeVar) {
        Parcel zza = zza();
        zzaxz.zzd(zza, zzeVar);
        zzda(5, zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbwg
    public final void zzj() {
        zzda(1, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbwg
    public final void zzk(zzbwa zzbwaVar) {
        Parcel zza = zza();
        zzaxz.zzf(zza, zzbwaVar);
        zzda(3, zza);
    }
}
