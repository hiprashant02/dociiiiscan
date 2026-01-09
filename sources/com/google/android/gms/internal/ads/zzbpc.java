package com.google.android.gms.internal.ads;

import android.os.IBinder;
import android.os.Parcel;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzbpc extends zzaxx implements zzbpe {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbpc(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.mediation.client.IMediationAdapterListener");
    }

    @Override // com.google.android.gms.internal.ads.zzbpe
    public final void zze() {
        zzda(1, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpe
    public final void zzf() {
        zzda(2, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpe
    public final void zzg(int i10) {
        Parcel zza = zza();
        zza.writeInt(i10);
        zzda(3, zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpe
    public final void zzh(com.google.android.gms.ads.internal.client.zze zzeVar) {
        Parcel zza = zza();
        zzaxz.zzd(zza, zzeVar);
        zzda(23, zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpe
    public final void zzi(int i10, String str) {
        Parcel zza = zza();
        zza.writeInt(i10);
        zza.writeString(str);
        zzda(22, zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpe
    public final void zzj(int i10) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbpe
    public final void zzk(com.google.android.gms.ads.internal.client.zze zzeVar) {
        Parcel zza = zza();
        zzaxz.zzd(zza, zzeVar);
        zzda(24, zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpe
    public final void zzl(String str) {
        Parcel zza = zza();
        zza.writeString(str);
        zzda(21, zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpe
    public final void zzm() {
        zzda(8, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpe
    public final void zzn() {
        zzda(4, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpe
    public final void zzo() {
        zzda(6, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpe
    public final void zzp() {
        zzda(5, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpe
    public final void zzq(String str, String str2) {
        Parcel zza = zza();
        zza.writeString(str);
        zza.writeString(str2);
        zzda(9, zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpe
    public final void zzr(zzbgn zzbgnVar, String str) {
        Parcel zza = zza();
        zzaxz.zzf(zza, zzbgnVar);
        zza.writeString(str);
        zzda(10, zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpe
    public final void zzs(zzbvw zzbvwVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.ads.zzbpe
    public final void zzt(zzbwa zzbwaVar) {
        Parcel zza = zza();
        zzaxz.zzf(zza, zzbwaVar);
        zzda(16, zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbpe
    public final void zzu() {
        zzda(25, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpe
    public final void zzv() {
        zzda(18, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpe
    public final void zzw() {
        zzda(11, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpe
    public final void zzx() {
        zzda(15, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpe
    public final void zzy() {
        zzda(20, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbpe
    public final void zzz() {
        zzda(13, zza());
    }
}
