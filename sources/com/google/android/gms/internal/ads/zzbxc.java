package com.google.android.gms.internal.ads;

import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzbxc implements zzgbo {
    final /* synthetic */ com.google.common.util.concurrent.f zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzbxc(zzbxd zzbxdVar, com.google.common.util.concurrent.f fVar) {
        this.zza = fVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgbo
    public final void zza(Throwable th2) {
        List list;
        list = zzbxd.zzc;
        list.remove(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzgbo
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        List list;
        Void r22 = (Void) obj;
        list = zzbxd.zzc;
        list.remove(this.zza);
    }
}
