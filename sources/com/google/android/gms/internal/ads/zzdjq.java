package com.google.android.gms.internal.ads;

import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzdjq implements zzgbo {
    final /* synthetic */ zzdjr zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzdjq(zzdjr zzdjrVar) {
        this.zza = zzdjrVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgbo
    public final void zza(Throwable th2) {
        if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzfu)).booleanValue()) {
            com.google.android.gms.ads.internal.zzv.zzp().zzw(th2, "omid native display exp");
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgbo
    /* renamed from: zzc */
    public final void zzb(List list) {
        try {
            zzcel zzcelVar = (zzcel) list.get(0);
            if (zzcelVar != null) {
                this.zza.zzb(zzcelVar);
            }
        } catch (ClassCastException | IndexOutOfBoundsException e10) {
            if (((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzfu)).booleanValue()) {
                com.google.android.gms.ads.internal.zzv.zzp().zzw(e10, "omid native display exp");
            }
        }
    }
}
