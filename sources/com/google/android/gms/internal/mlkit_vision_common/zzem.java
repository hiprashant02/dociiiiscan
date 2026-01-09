package com.google.android.gms.internal.mlkit_vision_common;

import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* loaded from: classes3.dex */
final class zzem implements c {
    static final zzem zza = new zzem();
    private static final b zzb;
    private static final b zzc;
    private static final b zzd;

    static {
        b.C0620b a10 = b.a("identifyLanguageConfidenceThreshold");
        zzae zzaeVar = new zzae();
        zzaeVar.zza(1);
        zzb = a10.b(zzaeVar.zzb()).a();
        b.C0620b a11 = b.a("identifyAllLanguagesConfidenceThreshold");
        zzae zzaeVar2 = new zzae();
        zzaeVar2.zza(2);
        zzc = a11.b(zzaeVar2.zzb()).a();
        b.C0620b a12 = b.a("confidenceThreshold");
        zzae zzaeVar3 = new zzae();
        zzaeVar3.zza(3);
        zzd = a12.b(zzaeVar3.zzb()).a();
    }

    private zzem() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        zzit zzitVar = (zzit) obj;
        d dVar = (d) obj2;
        throw null;
    }
}
