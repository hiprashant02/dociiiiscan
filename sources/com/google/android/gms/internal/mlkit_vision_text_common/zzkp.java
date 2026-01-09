package com.google.android.gms.internal.mlkit_vision_text_common;

import com.ironsource.b9;
import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes3.dex */
final class zzkp implements c {
    static final zzkp zza = new zzkp();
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
        zzcw zzcwVar = new zzcw();
        zzcwVar.zza(1);
        zzb = a10.b(zzcwVar.zzb()).a();
        b.C0620b a11 = b.a(b9.i.W);
        zzcw zzcwVar2 = new zzcw();
        zzcwVar2.zza(2);
        zzc = a11.b(zzcwVar2.zzb()).a();
        b.C0620b a12 = b.a("firebaseProjectId");
        zzcw zzcwVar3 = new zzcw();
        zzcwVar3.zza(3);
        zzd = a12.b(zzcwVar3.zzb()).a();
        b.C0620b a13 = b.a("mlSdkVersion");
        zzcw zzcwVar4 = new zzcw();
        zzcwVar4.zza(4);
        zze = a13.b(zzcwVar4.zzb()).a();
        b.C0620b a14 = b.a("tfliteSchemaVersion");
        zzcw zzcwVar5 = new zzcw();
        zzcwVar5.zza(5);
        zzf = a14.b(zzcwVar5.zzb()).a();
        b.C0620b a15 = b.a("gcmSenderId");
        zzcw zzcwVar6 = new zzcw();
        zzcwVar6.zza(6);
        zzg = a15.b(zzcwVar6.zzb()).a();
        b.C0620b a16 = b.a("apiKey");
        zzcw zzcwVar7 = new zzcw();
        zzcwVar7.zza(7);
        zzh = a16.b(zzcwVar7.zzb()).a();
        b.C0620b a17 = b.a("languages");
        zzcw zzcwVar8 = new zzcw();
        zzcwVar8.zza(8);
        zzi = a17.b(zzcwVar8.zzb()).a();
        b.C0620b a18 = b.a("mlSdkInstanceId");
        zzcw zzcwVar9 = new zzcw();
        zzcwVar9.zza(9);
        zzj = a18.b(zzcwVar9.zzb()).a();
        b.C0620b a19 = b.a("isClearcutClient");
        zzcw zzcwVar10 = new zzcw();
        zzcwVar10.zza(10);
        zzk = a19.b(zzcwVar10.zzb()).a();
        b.C0620b a20 = b.a("isStandaloneMlkit");
        zzcw zzcwVar11 = new zzcw();
        zzcwVar11.zza(11);
        zzl = a20.b(zzcwVar11.zzb()).a();
        b.C0620b a21 = b.a("isJsonLogging");
        zzcw zzcwVar12 = new zzcw();
        zzcwVar12.zza(12);
        zzm = a21.b(zzcwVar12.zzb()).a();
        b.C0620b a22 = b.a("buildLevel");
        zzcw zzcwVar13 = new zzcw();
        zzcwVar13.zza(13);
        zzn = a22.b(zzcwVar13.zzb()).a();
        b.C0620b a23 = b.a("optionalModuleVersion");
        zzcw zzcwVar14 = new zzcw();
        zzcwVar14.zza(14);
        zzo = a23.b(zzcwVar14.zzb()).a();
    }

    private zzkp() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        zzpu zzpuVar = (zzpu) obj;
        d dVar = (d) obj2;
        dVar.add(zzb, zzpuVar.zzg());
        dVar.add(zzc, zzpuVar.zzh());
        dVar.add(zzd, (Object) null);
        dVar.add(zze, zzpuVar.zzj());
        dVar.add(zzf, zzpuVar.zzk());
        dVar.add(zzg, (Object) null);
        dVar.add(zzh, (Object) null);
        dVar.add(zzi, zzpuVar.zza());
        dVar.add(zzj, zzpuVar.zzi());
        dVar.add(zzk, zzpuVar.zzb());
        dVar.add(zzl, zzpuVar.zzd());
        dVar.add(zzm, zzpuVar.zzc());
        dVar.add(zzn, zzpuVar.zze());
        dVar.add(zzo, zzpuVar.zzf());
    }
}
