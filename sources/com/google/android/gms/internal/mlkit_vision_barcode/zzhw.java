package com.google.android.gms.internal.mlkit_vision_barcode;

import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes3.dex */
final class zzhw implements c {
    static final zzhw zza = new zzhw();
    private static final b zzb;
    private static final b zzc;
    private static final b zzd;
    private static final b zze;

    static {
        b.C0620b a10 = b.a("imageFormat");
        zzdg zzdgVar = new zzdg();
        zzdgVar.zza(1);
        zzb = a10.b(zzdgVar.zzb()).a();
        b.C0620b a11 = b.a("originalImageSize");
        zzdg zzdgVar2 = new zzdg();
        zzdgVar2.zza(2);
        zzc = a11.b(zzdgVar2.zzb()).a();
        b.C0620b a12 = b.a("compressedImageSize");
        zzdg zzdgVar3 = new zzdg();
        zzdgVar3.zza(3);
        zzd = a12.b(zzdgVar3.zzb()).a();
        b.C0620b a13 = b.a("isOdmlImage");
        zzdg zzdgVar4 = new zzdg();
        zzdgVar4.zza(4);
        zze = a13.b(zzdgVar4.zzb()).a();
    }

    private zzhw() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        zzmq zzmqVar = (zzmq) obj;
        d dVar = (d) obj2;
        dVar.add(zzb, zzmqVar.zza());
        dVar.add(zzc, zzmqVar.zzb());
        dVar.add(zzd, (Object) null);
        dVar.add(zze, (Object) null);
    }
}
