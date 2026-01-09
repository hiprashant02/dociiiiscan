package com.google.android.gms.internal.mlkit_vision_barcode;

import com.ironsource.b9;
import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes3.dex */
final class zzkx implements c {
    static final zzkx zza = new zzkx();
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
    private static final b zzl;
    private static final b zzm;
    private static final b zzn;
    private static final b zzo;

    static {
        b.C0620b a10 = b.a("appId");
        zzdg zzdgVar = new zzdg();
        zzdgVar.zza(1);
        zzb = a10.b(zzdgVar.zzb()).a();
        b.C0620b a11 = b.a(b9.i.W);
        zzdg zzdgVar2 = new zzdg();
        zzdgVar2.zza(2);
        zzc = a11.b(zzdgVar2.zzb()).a();
        b.C0620b a12 = b.a("firebaseProjectId");
        zzdg zzdgVar3 = new zzdg();
        zzdgVar3.zza(3);
        zzd = a12.b(zzdgVar3.zzb()).a();
        b.C0620b a13 = b.a("mlSdkVersion");
        zzdg zzdgVar4 = new zzdg();
        zzdgVar4.zza(4);
        zze = a13.b(zzdgVar4.zzb()).a();
        b.C0620b a14 = b.a("tfliteSchemaVersion");
        zzdg zzdgVar5 = new zzdg();
        zzdgVar5.zza(5);
        zzf = a14.b(zzdgVar5.zzb()).a();
        b.C0620b a15 = b.a("gcmSenderId");
        zzdg zzdgVar6 = new zzdg();
        zzdgVar6.zza(6);
        zzg = a15.b(zzdgVar6.zzb()).a();
        b.C0620b a16 = b.a("apiKey");
        zzdg zzdgVar7 = new zzdg();
        zzdgVar7.zza(7);
        zzh = a16.b(zzdgVar7.zzb()).a();
        b.C0620b a17 = b.a("languages");
        zzdg zzdgVar8 = new zzdg();
        zzdgVar8.zza(8);
        zzi = a17.b(zzdgVar8.zzb()).a();
        b.C0620b a18 = b.a("mlSdkInstanceId");
        zzdg zzdgVar9 = new zzdg();
        zzdgVar9.zza(9);
        zzj = a18.b(zzdgVar9.zzb()).a();
        b.C0620b a19 = b.a("isClearcutClient");
        zzdg zzdgVar10 = new zzdg();
        zzdgVar10.zza(10);
        zzk = a19.b(zzdgVar10.zzb()).a();
        b.C0620b a20 = b.a("isStandaloneMlkit");
        zzdg zzdgVar11 = new zzdg();
        zzdgVar11.zza(11);
        zzl = a20.b(zzdgVar11.zzb()).a();
        b.C0620b a21 = b.a("isJsonLogging");
        zzdg zzdgVar12 = new zzdg();
        zzdgVar12.zza(12);
        zzm = a21.b(zzdgVar12.zzb()).a();
        b.C0620b a22 = b.a("buildLevel");
        zzdg zzdgVar13 = new zzdg();
        zzdgVar13.zza(13);
        zzn = a22.b(zzdgVar13.zzb()).a();
        b.C0620b a23 = b.a("optionalModuleVersion");
        zzdg zzdgVar14 = new zzdg();
        zzdgVar14.zza(14);
        zzo = a23.b(zzdgVar14.zzb()).a();
    }

    private zzkx() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        zzpz zzpzVar = (zzpz) obj;
        d dVar = (d) obj2;
        dVar.add(zzb, zzpzVar.zzg());
        dVar.add(zzc, zzpzVar.zzh());
        dVar.add(zzd, (Object) null);
        dVar.add(zze, zzpzVar.zzj());
        dVar.add(zzf, zzpzVar.zzk());
        dVar.add(zzg, (Object) null);
        dVar.add(zzh, (Object) null);
        dVar.add(zzi, zzpzVar.zza());
        dVar.add(zzj, zzpzVar.zzi());
        dVar.add(zzk, zzpzVar.zzb());
        dVar.add(zzl, zzpzVar.zzd());
        dVar.add(zzm, zzpzVar.zzc());
        dVar.add(zzn, zzpzVar.zze());
        dVar.add(zzo, zzpzVar.zzf());
    }
}
