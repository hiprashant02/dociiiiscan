package com.google.android.gms.internal.mlkit_vision_text_common;

import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes3.dex */
final class zzhq implements c {
    static final zzhq zza = new zzhq();
    private static final b zzb;
    private static final b zzc;
    private static final b zzd;
    private static final b zze;
    private static final b zzf;
    private static final b zzg;
    private static final b zzh;
    private static final b zzi;
    private static final b zzj;
    private static final b zzk;

    static {
        b.C0620b a10 = b.a("durationMs");
        zzcw zzcwVar = new zzcw();
        zzcwVar.zza(1);
        zzb = a10.b(zzcwVar.zzb()).a();
        b.C0620b a11 = b.a("errorCode");
        zzcw zzcwVar2 = new zzcw();
        zzcwVar2.zza(2);
        zzc = a11.b(zzcwVar2.zzb()).a();
        b.C0620b a12 = b.a("isColdCall");
        zzcw zzcwVar3 = new zzcw();
        zzcwVar3.zza(3);
        zzd = a12.b(zzcwVar3.zzb()).a();
        b.C0620b a13 = b.a("autoManageModelOnBackground");
        zzcw zzcwVar4 = new zzcw();
        zzcwVar4.zza(4);
        zze = a13.b(zzcwVar4.zzb()).a();
        b.C0620b a14 = b.a("autoManageModelOnLowMemory");
        zzcw zzcwVar5 = new zzcw();
        zzcwVar5.zza(5);
        zzf = a14.b(zzcwVar5.zzb()).a();
        b.C0620b a15 = b.a("isNnApiEnabled");
        zzcw zzcwVar6 = new zzcw();
        zzcwVar6.zza(6);
        zzg = a15.b(zzcwVar6.zzb()).a();
        b.C0620b a16 = b.a("eventsCount");
        zzcw zzcwVar7 = new zzcw();
        zzcwVar7.zza(7);
        zzh = a16.b(zzcwVar7.zzb()).a();
        b.C0620b a17 = b.a("otherErrors");
        zzcw zzcwVar8 = new zzcw();
        zzcwVar8.zza(8);
        zzi = a17.b(zzcwVar8.zzb()).a();
        b.C0620b a18 = b.a("remoteConfigValueForAcceleration");
        zzcw zzcwVar9 = new zzcw();
        zzcwVar9.zza(9);
        zzj = a18.b(zzcwVar9.zzb()).a();
        b.C0620b a19 = b.a("isAccelerated");
        zzcw zzcwVar10 = new zzcw();
        zzcwVar10.zza(10);
        zzk = a19.b(zzcwVar10.zzb()).a();
    }

    private zzhq() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        zzmo zzmoVar = (zzmo) obj;
        d dVar = (d) obj2;
        dVar.add(zzb, zzmoVar.zze());
        dVar.add(zzc, zzmoVar.zza());
        dVar.add(zzd, zzmoVar.zzd());
        dVar.add(zze, zzmoVar.zzb());
        dVar.add(zzf, zzmoVar.zzc());
        dVar.add(zzg, (Object) null);
        dVar.add(zzh, (Object) null);
        dVar.add(zzi, (Object) null);
        dVar.add(zzj, (Object) null);
        dVar.add(zzk, (Object) null);
    }
}
