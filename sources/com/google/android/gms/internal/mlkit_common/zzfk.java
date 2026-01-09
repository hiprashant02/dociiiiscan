package com.google.android.gms.internal.mlkit_common;

import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes3.dex */
final class zzfk implements c {
    static final zzfk zza = new zzfk();
    private static final b zzb;
    private static final b zzc;
    private static final b zzd;

    static {
        b.C0620b a10 = b.a("modelType");
        zzbk zzbkVar = new zzbk();
        zzbkVar.zza(1);
        zzb = a10.b(zzbkVar.zzb()).a();
        b.C0620b a11 = b.a("isSuccessful");
        zzbk zzbkVar2 = new zzbk();
        zzbkVar2.zza(2);
        zzc = a11.b(zzbkVar2.zzb()).a();
        b.C0620b a12 = b.a("modelName");
        zzbk zzbkVar3 = new zzbk();
        zzbkVar3.zza(3);
        zzd = a12.b(zzbkVar3.zzb()).a();
    }

    private zzfk() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        zzkg zzkgVar = (zzkg) obj;
        d dVar = (d) obj2;
        dVar.add(zzb, zzkgVar.zza());
        dVar.add(zzc, zzkgVar.zzb());
        dVar.add(zzd, (Object) null);
    }
}
