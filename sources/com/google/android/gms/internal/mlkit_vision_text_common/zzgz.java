package com.google.android.gms.internal.mlkit_vision_text_common;

import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes3.dex */
final class zzgz implements c {
    static final zzgz zza = new zzgz();
    private static final b zzb;
    private static final b zzc;
    private static final b zzd;
    private static final b zze;
    private static final b zzf;

    static {
        b.C0620b a10 = b.a("remoteModelOptions");
        zzcw zzcwVar = new zzcw();
        zzcwVar.zza(1);
        zzb = a10.b(zzcwVar.zzb()).a();
        b.C0620b a11 = b.a("localModelOptions");
        zzcw zzcwVar2 = new zzcw();
        zzcwVar2.zza(2);
        zzc = a11.b(zzcwVar2.zzb()).a();
        b.C0620b a12 = b.a("errorCodes");
        zzcw zzcwVar3 = new zzcw();
        zzcwVar3.zza(3);
        zzd = a12.b(zzcwVar3.zzb()).a();
        b.C0620b a13 = b.a("modelInitializationMs");
        zzcw zzcwVar4 = new zzcw();
        zzcwVar4.zza(4);
        zze = a13.b(zzcwVar4.zzb()).a();
        b.C0620b a14 = b.a("isNnApiEnabled");
        zzcw zzcwVar5 = new zzcw();
        zzcwVar5.zza(5);
        zzf = a14.b(zzcwVar5.zzb()).a();
    }

    private zzgz() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        zzlt zzltVar = (zzlt) obj;
        d dVar = (d) obj2;
        throw null;
    }
}
