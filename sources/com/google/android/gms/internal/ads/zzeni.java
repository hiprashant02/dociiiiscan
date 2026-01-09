package com.google.android.gms.internal.ads;

import com.google.android.gms.common.util.Strings;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzeni implements zzesv {
    private final zzexs zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzeni(zzexs zzexsVar) {
        this.zza = zzexsVar;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final int zza() {
        return 15;
    }

    @Override // com.google.android.gms.internal.ads.zzesv
    public final com.google.common.util.concurrent.f zzb() {
        zzexs zzexsVar = this.zza;
        if (zzexsVar == null) {
            return zzgbs.zzh(new zzenh(null));
        }
        String zza = zzexsVar.zza();
        if (Strings.isEmptyOrWhitespace(zza)) {
            return zzgbs.zzh(new zzenh(null));
        }
        return zzgbs.zzh(new zzenh(zza));
    }
}
