package com.google.android.gms.internal.mlkit_vision_barcode;

import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes3.dex */
final class zzfl implements c {
    static final zzfl zza = new zzfl();
    private static final b zzb;
    private static final b zzc;
    private static final b zzd;
    private static final b zze;
    private static final b zzf;
    private static final b zzg;
    private static final b zzh;

    static {
        b.C0620b a10 = b.a("errorCode");
        zzdg zzdgVar = new zzdg();
        zzdgVar.zza(1);
        zzb = a10.b(zzdgVar.zzb()).a();
        b.C0620b a11 = b.a("hasResult");
        zzdg zzdgVar2 = new zzdg();
        zzdgVar2.zza(2);
        zzc = a11.b(zzdgVar2.zzb()).a();
        b.C0620b a12 = b.a("isColdCall");
        zzdg zzdgVar3 = new zzdg();
        zzdgVar3.zza(3);
        zzd = a12.b(zzdgVar3.zzb()).a();
        b.C0620b a13 = b.a("imageInfo");
        zzdg zzdgVar4 = new zzdg();
        zzdgVar4.zza(4);
        zze = a13.b(zzdgVar4.zzb()).a();
        b.C0620b a14 = b.a("options");
        zzdg zzdgVar5 = new zzdg();
        zzdgVar5.zza(5);
        zzf = a14.b(zzdgVar5.zzb()).a();
        b.C0620b a15 = b.a("detectedBarcodeFormats");
        zzdg zzdgVar6 = new zzdg();
        zzdgVar6.zza(6);
        zzg = a15.b(zzdgVar6.zzb()).a();
        b.C0620b a16 = b.a("detectedBarcodeValueTypes");
        zzdg zzdgVar7 = new zzdg();
        zzdgVar7.zza(7);
        zzh = a16.b(zzdgVar7.zzb()).a();
    }

    private zzfl() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        zzdz zzdzVar = (zzdz) obj;
        d dVar = (d) obj2;
        dVar.add(zzb, zzdzVar.zzc());
        dVar.add(zzc, (Object) null);
        dVar.add(zzd, zzdzVar.zze());
        dVar.add(zze, (Object) null);
        dVar.add(zzf, zzdzVar.zzd());
        dVar.add(zzg, zzdzVar.zza());
        dVar.add(zzh, zzdzVar.zzb());
    }
}
