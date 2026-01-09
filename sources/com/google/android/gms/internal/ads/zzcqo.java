package com.google.android.gms.internal.ads;

import java.util.Collections;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzcqo implements zzefv {
    public final List zza;

    public zzcqo(List list) {
        this.zza = list;
    }

    @Override // com.google.android.gms.internal.ads.zzefv
    public final void zzq() {
        for (com.google.common.util.concurrent.f fVar : this.zza) {
            zzgbs.zzr(fVar, new zzcqn(this), zzgck.zzc());
        }
    }

    public zzcqo(zzcqg zzcqgVar) {
        this.zza = Collections.singletonList(zzgbs.zzh(zzcqgVar));
    }
}
