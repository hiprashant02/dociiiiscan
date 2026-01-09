package com.google.android.gms.internal.mlkit_common;

import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes3.dex */
final class zzgd implements c {
    static final zzgd zza = new zzgd();
    private static final b zzb;
    private static final b zzc;
    private static final b zzd;

    static {
        b.C0620b a10 = b.a("modelType");
        zzbk zzbkVar = new zzbk();
        zzbkVar.zza(1);
        zzb = a10.b(zzbkVar.zzb()).a();
        b.C0620b a11 = b.a("isDownloaded");
        zzbk zzbkVar2 = new zzbk();
        zzbkVar2.zza(2);
        zzc = a11.b(zzbkVar2.zzb()).a();
        b.C0620b a12 = b.a("modelName");
        zzbk zzbkVar3 = new zzbk();
        zzbkVar3.zza(3);
        zzd = a12.b(zzbkVar3.zzb()).a();
    }

    private zzgd() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        zzkx zzkxVar = (zzkx) obj;
        d dVar = (d) obj2;
        dVar.add(zzb, zzkxVar.zza());
        dVar.add(zzc, zzkxVar.zzb());
        dVar.add(zzd, (Object) null);
    }
}
