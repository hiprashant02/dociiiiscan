package com.google.android.gms.internal.mlkit_vision_text_common;

import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes3.dex */
final class zzkc implements c {
    static final zzkc zza = new zzkc();
    private static final b zzb;
    private static final b zzc;
    private static final b zzd;

    static {
        b.C0620b a10 = b.a("inferenceCommonLogEvent");
        zzcw zzcwVar = new zzcw();
        zzcwVar.zza(1);
        zzb = a10.b(zzcwVar.zzb()).a();
        b.C0620b a11 = b.a("imageInfo");
        zzcw zzcwVar2 = new zzcw();
        zzcwVar2.zza(2);
        zzc = a11.b(zzcwVar2.zzb()).a();
        b.C0620b a12 = b.a("recognizerOptions");
        zzcw zzcwVar3 = new zzcw();
        zzcwVar3.zza(3);
        zzd = a12.b(zzcwVar3.zzb()).a();
    }

    private zzkc() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        zzpg zzpgVar = (zzpg) obj;
        d dVar = (d) obj2;
        dVar.add(zzb, zzpgVar.zzb());
        dVar.add(zzc, zzpgVar.zza());
        dVar.add(zzd, zzpgVar.zzc());
    }
}
