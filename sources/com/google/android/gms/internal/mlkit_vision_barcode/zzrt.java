package com.google.android.gms.internal.mlkit_vision_barcode;

import ad.b;
import android.content.Context;
import com.google.android.datatransport.cct.a;
import ga.c;
import ga.e;
import ga.f;
import ia.t;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes3.dex */
public final class zzrt implements zzrb {
    private b zza;
    private final b zzb;
    private final zzrd zzc;

    public zzrt(Context context, zzrd zzrdVar) {
        this.zzc = zzrdVar;
        a aVar = a.f16460g;
        t.f(context);
        f g10 = t.c().g(aVar);
        if (aVar.a().contains(ga.b.b("json"))) {
            this.zza = new hc.t(new zzrq(g10));
        }
        this.zzb = new hc.t(new zzrr(g10));
    }

    static c zzb(zzrd zzrdVar, zzra zzraVar) {
        int zza = zzrdVar.zza();
        if (zzraVar.zza() != 0) {
            return c.d(zzraVar.zze(zza, false));
        }
        return c.e(zzraVar.zze(zza, false));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode.zzrb
    public final void zza(zzra zzraVar) {
        if (this.zzc.zza() == 0) {
            b bVar = this.zza;
            if (bVar != null) {
                ((e) bVar.get()).b(zzb(this.zzc, zzraVar));
                return;
            }
            return;
        }
        ((e) this.zzb.get()).b(zzb(this.zzc, zzraVar));
    }
}
