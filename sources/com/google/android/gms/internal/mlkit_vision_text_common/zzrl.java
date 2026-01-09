package com.google.android.gms.internal.mlkit_vision_text_common;

import ad.b;
import android.content.Context;
import com.google.android.datatransport.cct.a;
import ga.c;
import ga.e;
import ga.f;
import ia.t;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes3.dex */
public final class zzrl implements zzqt {
    private b zza;
    private final b zzb;
    private final zzqv zzc;

    public zzrl(Context context, zzqv zzqvVar) {
        this.zzc = zzqvVar;
        a aVar = a.f16460g;
        t.f(context);
        f g10 = t.c().g(aVar);
        if (aVar.a().contains(ga.b.b("json"))) {
            this.zza = new hc.t(new zzri(g10));
        }
        this.zzb = new hc.t(new zzrj(g10));
    }

    static c zzb(zzqv zzqvVar, zzqs zzqsVar) {
        int zza = zzqvVar.zza();
        if (zzqsVar.zza() != 0) {
            return c.d(zzqsVar.zze(zza, false));
        }
        return c.e(zzqsVar.zze(zza, false));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_text_common.zzqt
    public final void zza(zzqs zzqsVar) {
        if (this.zzc.zza() == 0) {
            b bVar = this.zza;
            if (bVar != null) {
                ((e) bVar.get()).b(zzb(this.zzc, zzqsVar));
                return;
            }
            return;
        }
        ((e) this.zzb.get()).b(zzb(this.zzc, zzqsVar));
    }
}
