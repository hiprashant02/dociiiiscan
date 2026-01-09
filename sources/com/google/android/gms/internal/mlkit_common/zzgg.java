package com.google.android.gms.internal.mlkit_common;

import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes3.dex */
final class zzgg implements c {
    static final zzgg zza = new zzgg();
    private static final b zzb;

    static {
        b.C0620b a10 = b.a("api");
        zzbk zzbkVar = new zzbk();
        zzbkVar.zza(1);
        zzb = a10.b(zzbkVar.zzb()).a();
    }

    private zzgg() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        ((d) obj2).add(zzb, ((zzld) obj).zza());
    }
}
