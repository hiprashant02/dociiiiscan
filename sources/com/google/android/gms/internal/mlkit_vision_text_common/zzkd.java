package com.google.android.gms.internal.mlkit_vision_text_common;

import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes3.dex */
final class zzkd implements c {
    static final zzkd zza = new zzkd();
    private static final b zzb;
    private static final b zzc;
    private static final b zzd;

    static {
        b.C0620b a10 = b.a("languageOption");
        zzcw zzcwVar = new zzcw();
        zzcwVar.zza(3);
        zzb = a10.b(zzcwVar.zzb()).a();
        b.C0620b a11 = b.a("isUsingLegacyApi");
        zzcw zzcwVar2 = new zzcw();
        zzcwVar2.zza(4);
        zzc = a11.b(zzcwVar2.zzb()).a();
        b.C0620b a12 = b.a("sdkVersion");
        zzcw zzcwVar3 = new zzcw();
        zzcwVar3.zza(5);
        zzd = a12.b(zzcwVar3.zzb()).a();
    }

    private zzkd() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        d dVar = (d) obj2;
        dVar.add(zzb, ((zzpk) obj).zza());
        dVar.add(zzc, (Object) null);
        dVar.add(zzd, (Object) null);
    }
}
