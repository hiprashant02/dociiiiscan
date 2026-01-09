package com.google.android.gms.internal.mlkit_vision_common;

import ad.b;
import android.content.Context;
import com.google.android.datatransport.cct.a;
import ga.c;
import ga.e;
import ga.f;
import ia.t;
/* compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* loaded from: classes3.dex */
public final class zzmp implements zzmc {
    private b zza;
    private final b zzb;
    private final zzme zzc;

    public zzmp(Context context, zzme zzmeVar) {
        this.zzc = zzmeVar;
        a aVar = a.f16460g;
        t.f(context);
        f g10 = t.c().g(aVar);
        if (aVar.a().contains(ga.b.b("json"))) {
            this.zza = new hc.t(new zzmm(g10));
        }
        this.zzb = new hc.t(new zzmn(g10));
    }

    static c zzb(zzme zzmeVar, zzmb zzmbVar) {
        return c.e(zzmbVar.zzd(zzmeVar.zza(), false));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.zzmc
    public final void zza(zzmb zzmbVar) {
        if (this.zzc.zza() == 0) {
            b bVar = this.zza;
            if (bVar != null) {
                ((e) bVar.get()).b(zzb(this.zzc, zzmbVar));
                return;
            }
            return;
        }
        ((e) this.zzb.get()).b(zzb(this.zzc, zzmbVar));
    }
}
