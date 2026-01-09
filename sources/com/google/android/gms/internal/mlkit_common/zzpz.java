package com.google.android.gms.internal.mlkit_common;

import ad.b;
import android.content.Context;
import com.google.android.datatransport.cct.a;
import ga.c;
import ga.e;
import ga.f;
import ia.t;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes3.dex */
public final class zzpz implements zzpj {
    private b zza;
    private final b zzb;
    private final zzpl zzc;

    public zzpz(Context context, zzpl zzplVar) {
        this.zzc = zzplVar;
        a aVar = a.f16460g;
        t.f(context);
        f g10 = t.c().g(aVar);
        if (aVar.a().contains(ga.b.b("json"))) {
            this.zza = new hc.t(new zzpw(g10));
        }
        this.zzb = new hc.t(new zzpx(g10));
    }

    static c zzb(zzpl zzplVar, zzpi zzpiVar) {
        return c.e(zzpiVar.zze(zzplVar.zza(), false));
    }

    @Override // com.google.android.gms.internal.mlkit_common.zzpj
    public final void zza(zzpi zzpiVar) {
        if (this.zzc.zza() == 0) {
            b bVar = this.zza;
            if (bVar != null) {
                ((e) bVar.get()).b(zzb(this.zzc, zzpiVar));
                return;
            }
            return;
        }
        ((e) this.zzb.get()).b(zzb(this.zzc, zzpiVar));
    }
}
