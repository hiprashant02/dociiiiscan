package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzeso implements zzesv {
    private final boolean zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzeso(zzeyp zzeypVar) {
        boolean z10;
        if (zzeypVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.zza = z10;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 36;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        return zzgbs.zzh(new zzesm(this.zza, null));
    }
}
