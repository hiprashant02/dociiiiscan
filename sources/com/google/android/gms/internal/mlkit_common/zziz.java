package com.google.android.gms.internal.mlkit_common;

import com.ironsource.b9;
import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes3.dex */
final class zziz implements c {
    static final zziz zza = new zziz();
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
        zzbk zzbkVar = new zzbk();
        zzbkVar.zza(1);
        zzb = a10.b(zzbkVar.zzb()).a();
        b.C0620b a11 = b.a(b9.i.W);
        zzbk zzbkVar2 = new zzbk();
        zzbkVar2.zza(2);
        zzc = a11.b(zzbkVar2.zzb()).a();
        b.C0620b a12 = b.a("firebaseProjectId");
        zzbk zzbkVar3 = new zzbk();
        zzbkVar3.zza(3);
        zzd = a12.b(zzbkVar3.zzb()).a();
        b.C0620b a13 = b.a("mlSdkVersion");
        zzbk zzbkVar4 = new zzbk();
        zzbkVar4.zza(4);
        zze = a13.b(zzbkVar4.zzb()).a();
        b.C0620b a14 = b.a("tfliteSchemaVersion");
        zzbk zzbkVar5 = new zzbk();
        zzbkVar5.zza(5);
        zzf = a14.b(zzbkVar5.zzb()).a();
        b.C0620b a15 = b.a("gcmSenderId");
        zzbk zzbkVar6 = new zzbk();
        zzbkVar6.zza(6);
        zzg = a15.b(zzbkVar6.zzb()).a();
        b.C0620b a16 = b.a("apiKey");
        zzbk zzbkVar7 = new zzbk();
        zzbkVar7.zza(7);
        zzh = a16.b(zzbkVar7.zzb()).a();
        b.C0620b a17 = b.a("languages");
        zzbk zzbkVar8 = new zzbk();
        zzbkVar8.zza(8);
        zzi = a17.b(zzbkVar8.zzb()).a();
        b.C0620b a18 = b.a("mlSdkInstanceId");
        zzbk zzbkVar9 = new zzbk();
        zzbkVar9.zza(9);
        zzj = a18.b(zzbkVar9.zzb()).a();
        b.C0620b a19 = b.a("isClearcutClient");
        zzbk zzbkVar10 = new zzbk();
        zzbkVar10.zza(10);
        zzk = a19.b(zzbkVar10.zzb()).a();
        b.C0620b a20 = b.a("isStandaloneMlkit");
        zzbk zzbkVar11 = new zzbk();
        zzbkVar11.zza(11);
        zzl = a20.b(zzbkVar11.zzb()).a();
        b.C0620b a21 = b.a("isJsonLogging");
        zzbk zzbkVar12 = new zzbk();
        zzbkVar12.zza(12);
        zzm = a21.b(zzbkVar12.zzb()).a();
        b.C0620b a22 = b.a("buildLevel");
        zzbk zzbkVar13 = new zzbk();
        zzbkVar13.zza(13);
        zzn = a22.b(zzbkVar13.zzb()).a();
        b.C0620b a23 = b.a("optionalModuleVersion");
        zzbk zzbkVar14 = new zzbk();
        zzbkVar14.zza(14);
        zzo = a23.b(zzbkVar14.zzb()).a();
    }

    private zziz() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        zzof zzofVar = (zzof) obj;
        d dVar = (d) obj2;
        dVar.add(zzb, zzofVar.zzg());
        dVar.add(zzc, zzofVar.zzh());
        dVar.add(zzd, (Object) null);
        dVar.add(zze, zzofVar.zzj());
        dVar.add(zzf, zzofVar.zzk());
        dVar.add(zzg, (Object) null);
        dVar.add(zzh, (Object) null);
        dVar.add(zzi, zzofVar.zza());
        dVar.add(zzj, zzofVar.zzi());
        dVar.add(zzk, zzofVar.zzb());
        dVar.add(zzl, zzofVar.zzd());
        dVar.add(zzm, zzofVar.zzc());
        dVar.add(zzn, zzofVar.zze());
        dVar.add(zzo, zzofVar.zzf());
    }
}
