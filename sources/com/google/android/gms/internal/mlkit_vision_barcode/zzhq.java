package com.google.android.gms.internal.mlkit_vision_barcode;

import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes3.dex */
final class zzhq implements c {
    static final zzhq zza = new zzhq();
    private static final b zzb;
    private static final b zzc;
    private static final b zzd;
    private static final b zze;
    private static final b zzf;
    private static final b zzg;

    static {
        b.C0620b a10 = b.a("maxMs");
        zzdg zzdgVar = new zzdg();
        zzdgVar.zza(1);
        zzb = a10.b(zzdgVar.zzb()).a();
        b.C0620b a11 = b.a("minMs");
        zzdg zzdgVar2 = new zzdg();
        zzdgVar2.zza(2);
        zzc = a11.b(zzdgVar2.zzb()).a();
        b.C0620b a12 = b.a("avgMs");
        zzdg zzdgVar3 = new zzdg();
        zzdgVar3.zza(3);
        zzd = a12.b(zzdgVar3.zzb()).a();
        b.C0620b a13 = b.a("firstQuartileMs");
        zzdg zzdgVar4 = new zzdg();
        zzdgVar4.zza(4);
        zze = a13.b(zzdgVar4.zzb()).a();
        b.C0620b a14 = b.a("medianMs");
        zzdg zzdgVar5 = new zzdg();
        zzdgVar5.zza(5);
        zzf = a14.b(zzdgVar5.zzb()).a();
        b.C0620b a15 = b.a("thirdQuartileMs");
        zzdg zzdgVar6 = new zzdg();
        zzdgVar6.zza(6);
        zzg = a15.b(zzdgVar6.zzb()).a();
    }

    private zzhq() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        zzmj zzmjVar = (zzmj) obj;
        d dVar = (d) obj2;
        dVar.add(zzb, zzmjVar.zzc());
        dVar.add(zzc, zzmjVar.zze());
        dVar.add(zzd, zzmjVar.zza());
        dVar.add(zze, zzmjVar.zzb());
        dVar.add(zzf, zzmjVar.zzd());
        dVar.add(zzg, zzmjVar.zzf());
    }
}
