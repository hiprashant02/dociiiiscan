package com.google.android.gms.internal.mlkit_vision_barcode;

import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes3.dex */
final class zzgq implements c {
    static final zzgq zza = new zzgq();
    private static final b zzb;

    static {
        b.C0620b a10 = b.a("format");
        zzdg zzdgVar = new zzdg();
        zzdgVar.zza(1);
        zzb = a10.b(zzdgVar.zzb()).a();
    }

    private zzgq() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        ((d) obj2).add(zzb, ((zzqv) obj).zza());
    }
}
