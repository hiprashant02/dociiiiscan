package com.google.android.gms.internal.ads;

import org.checkerframework.checker.nullness.compatqual.NullableDecl;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzeyd implements zzftl {
    final /* synthetic */ zzeyh zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzeyd(zzeyh zzeyhVar) {
        this.zza = zzeyhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzftl
    @NullableDecl
    public final /* bridge */ /* synthetic */ Object apply(@NullableDecl Object obj) {
        zzfdm zze;
        zzeyf zzeyfVar;
        int i10 = com.google.android.gms.ads.internal.util.zze.zza;
        com.google.android.gms.ads.internal.util.client.zzo.zzh("", (zzdxq) obj);
        com.google.android.gms.ads.internal.util.zze.zza("Failed to get a cache key, reverting to legacy flow.");
        zzeyh zzeyhVar = this.zza;
        zze = zzeyhVar.zze();
        zzeyhVar.zzd = new zzeyf(null, zze, null);
        zzeyfVar = zzeyhVar.zzd;
        return zzeyfVar;
    }
}
