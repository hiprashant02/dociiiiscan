package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.android.gms.dynamic.IObjectWrapper;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzbsw extends zzaxx implements zzbsy {
    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbsw(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.ads.internal.overlay.client.IAdOverlay");
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    public final boolean zzH() {
        Parcel zzcZ = zzcZ(11, zza());
        boolean zzg = zzaxz.zzg(zzcZ);
        zzcZ.recycle();
        return zzg;
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    public final void zzh(int i10, int i11, Intent intent) {
        Parcel zza = zza();
        zza.writeInt(i10);
        zza.writeInt(i11);
        zzaxz.zzd(zza, intent);
        zzda(12, zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    public final void zzi() {
        zzda(10, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    public final void zzk(IObjectWrapper iObjectWrapper) {
        Parcel zza = zza();
        zzaxz.zzf(zza, iObjectWrapper);
        zzda(13, zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    public final void zzl(Bundle bundle) {
        Parcel zza = zza();
        zzaxz.zzd(zza, bundle);
        zzda(1, zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    public final void zzm() {
        zzda(8, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    public final void zzo() {
        zzda(5, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    public final void zzp(int i10, String[] strArr, int[] iArr) {
        Parcel zza = zza();
        zza.writeInt(i10);
        zza.writeStringArray(strArr);
        zza.writeIntArray(iArr);
        zzda(15, zza);
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    public final void zzq() {
        zzda(2, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    public final void zzr() {
        zzda(4, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    public final void zzs(Bundle bundle) {
        Parcel zza = zza();
        zzaxz.zzd(zza, bundle);
        Parcel zzcZ = zzcZ(6, zza);
        if (zzcZ.readInt() != 0) {
            bundle.readFromParcel(zzcZ);
        }
        zzcZ.recycle();
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    public final void zzt() {
        zzda(3, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    public final void zzu() {
        zzda(7, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    public final void zzv() {
        zzda(14, zza());
    }

    @Override // com.google.android.gms.internal.ads.zzbsy
    public final void zzx() {
        zzda(9, zza());
    }
}
