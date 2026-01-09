package com.google.android.gms.internal.mlkit_vision_barcode;

import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes3.dex */
final class zzia implements c {
    static final zzia zza = new zzia();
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
        zzdg zzdgVar = new zzdg();
        zzdgVar.zza(1);
        zzb = a10.b(zzdgVar.zzb()).a();
        b.C0620b a11 = b.a("errorCode");
        zzdg zzdgVar2 = new zzdg();
        zzdgVar2.zza(2);
        zzc = a11.b(zzdgVar2.zzb()).a();
        b.C0620b a12 = b.a("isColdCall");
        zzdg zzdgVar3 = new zzdg();
        zzdgVar3.zza(3);
        zzd = a12.b(zzdgVar3.zzb()).a();
        b.C0620b a13 = b.a("autoManageModelOnBackground");
        zzdg zzdgVar4 = new zzdg();
        zzdgVar4.zza(4);
        zze = a13.b(zzdgVar4.zzb()).a();
        b.C0620b a14 = b.a("autoManageModelOnLowMemory");
        zzdg zzdgVar5 = new zzdg();
        zzdgVar5.zza(5);
        zzf = a14.b(zzdgVar5.zzb()).a();
        b.C0620b a15 = b.a("isNnApiEnabled");
        zzdg zzdgVar6 = new zzdg();
        zzdgVar6.zza(6);
        zzg = a15.b(zzdgVar6.zzb()).a();
        b.C0620b a16 = b.a("eventsCount");
        zzdg zzdgVar7 = new zzdg();
        zzdgVar7.zza(7);
        zzh = a16.b(zzdgVar7.zzb()).a();
        b.C0620b a17 = b.a("otherErrors");
        zzdg zzdgVar8 = new zzdg();
        zzdgVar8.zza(8);
        zzi = a17.b(zzdgVar8.zzb()).a();
        b.C0620b a18 = b.a("remoteConfigValueForAcceleration");
        zzdg zzdgVar9 = new zzdg();
        zzdgVar9.zza(9);
        zzj = a18.b(zzdgVar9.zzb()).a();
        b.C0620b a19 = b.a("isAccelerated");
        zzdg zzdgVar10 = new zzdg();
        zzdgVar10.zza(10);
        zzk = a19.b(zzdgVar10.zzb()).a();
    }

    private zzia() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        zzmw zzmwVar = (zzmw) obj;
        d dVar = (d) obj2;
        dVar.add(zzb, zzmwVar.zze());
        dVar.add(zzc, zzmwVar.zza());
        dVar.add(zzd, zzmwVar.zzd());
        dVar.add(zze, zzmwVar.zzb());
        dVar.add(zzf, zzmwVar.zzc());
        dVar.add(zzg, (Object) null);
        dVar.add(zzh, (Object) null);
        dVar.add(zzi, (Object) null);
        dVar.add(zzj, (Object) null);
        dVar.add(zzk, (Object) null);
    }
}
