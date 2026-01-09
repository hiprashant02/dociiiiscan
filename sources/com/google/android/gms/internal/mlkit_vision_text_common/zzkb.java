package com.google.android.gms.internal.mlkit_vision_text_common;

import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes3.dex */
final class zzkb implements c {
    static final zzkb zza = new zzkb();
    private static final b zzb;

    static {
        b.C0620b a10 = b.a("errorCode");
        zzcw zzcwVar = new zzcw();
        zzcwVar.zza(1);
        zzb = a10.b(zzcwVar.zzb()).a();
    }

    private zzkb() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        ((d) obj2).add(zzb, ((zzpd) obj).zza());
    }
}
