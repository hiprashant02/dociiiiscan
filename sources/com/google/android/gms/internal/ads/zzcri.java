package com.google.android.gms.internal.ads;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzcri implements zzgbo {
    final /* synthetic */ zzcrk zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzcri(zzcrk zzcrkVar) {
        this.zza = zzcrkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgbo
    public final void zza(Throwable th2) {
        zzdak zzdakVar;
        zzdakVar = this.zza.zzf;
        zzdakVar.zzn(false);
    }

    @Override // com.google.android.gms.internal.ads.zzgbo
    public final /* bridge */ /* synthetic */ void zzb(@NullableDecl Object obj) {
        zzdak zzdakVar;
        zzbuy zzbuyVar = (zzbuy) obj;
        zzdakVar = this.zza.zzf;
        zzdakVar.zzn(true);
    }
}
