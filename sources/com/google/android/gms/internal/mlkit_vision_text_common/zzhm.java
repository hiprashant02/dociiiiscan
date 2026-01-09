package com.google.android.gms.internal.mlkit_vision_text_common;

import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes3.dex */
final class zzhm implements c {
    static final zzhm zza = new zzhm();
    private static final b zzb;
    private static final b zzc;
    private static final b zzd;
    private static final b zze;

    static {
        b.C0620b a10 = b.a("imageFormat");
        zzcw zzcwVar = new zzcw();
        zzcwVar.zza(1);
        zzb = a10.b(zzcwVar.zzb()).a();
        b.C0620b a11 = b.a("originalImageSize");
        zzcw zzcwVar2 = new zzcw();
        zzcwVar2.zza(2);
        zzc = a11.b(zzcwVar2.zzb()).a();
        b.C0620b a12 = b.a("compressedImageSize");
        zzcw zzcwVar3 = new zzcw();
        zzcwVar3.zza(3);
        zzd = a12.b(zzcwVar3.zzb()).a();
        b.C0620b a13 = b.a("isOdmlImage");
        zzcw zzcwVar4 = new zzcw();
        zzcwVar4.zza(4);
        zze = a13.b(zzcwVar4.zzb()).a();
    }

    private zzhm() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        zzmi zzmiVar = (zzmi) obj;
        d dVar = (d) obj2;
        dVar.add(zzb, zzmiVar.zza());
        dVar.add(zzc, zzmiVar.zzb());
        dVar.add(zzd, (Object) null);
        dVar.add(zze, (Object) null);
    }
}
