package com.google.android.gms.internal.mlkit_common;

import com.box.androidsdk.content.models.BoxEvent;
import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes3.dex */
final class zzgj implements c {
    static final zzgj zza = new zzgj();
    private static final b zzb;
    private static final b zzc;
    private static final b zzd;
    private static final b zze;
    private static final b zzf;
    private static final b zzg;
    private static final b zzh;
    private static final b zzi;
    private static final b zzj;

    static {
        b.C0620b a10 = b.a("name");
        zzbk zzbkVar = new zzbk();
        zzbkVar.zza(1);
        zzb = a10.b(zzbkVar.zzb()).a();
        b.C0620b a11 = b.a("version");
        zzbk zzbkVar2 = new zzbk();
        zzbkVar2.zza(2);
        zzc = a11.b(zzbkVar2.zzb()).a();
        b.C0620b a12 = b.a(BoxEvent.FIELD_SOURCE);
        zzbk zzbkVar3 = new zzbk();
        zzbkVar3.zza(3);
        zzd = a12.b(zzbkVar3.zzb()).a();
        b.C0620b a13 = b.a("uri");
        zzbk zzbkVar4 = new zzbk();
        zzbkVar4.zza(4);
        zze = a13.b(zzbkVar4.zzb()).a();
        b.C0620b a14 = b.a("hash");
        zzbk zzbkVar5 = new zzbk();
        zzbkVar5.zza(5);
        zzf = a14.b(zzbkVar5.zzb()).a();
        b.C0620b a15 = b.a("modelType");
        zzbk zzbkVar6 = new zzbk();
        zzbkVar6.zza(6);
        zzg = a15.b(zzbkVar6.zzb()).a();
        b.C0620b a16 = b.a("size");
        zzbk zzbkVar7 = new zzbk();
        zzbkVar7.zza(7);
        zzh = a16.b(zzbkVar7.zzb()).a();
        b.C0620b a17 = b.a("hasLabelMap");
        zzbk zzbkVar8 = new zzbk();
        zzbkVar8.zza(8);
        zzi = a17.b(zzbkVar8.zzb()).a();
        b.C0620b a18 = b.a("isManifestModel");
        zzbk zzbkVar9 = new zzbk();
        zzbkVar9.zza(9);
        zzj = a18.b(zzbkVar9.zzb()).a();
    }

    private zzgj() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        zzlr zzlrVar = (zzlr) obj;
        d dVar = (d) obj2;
        dVar.add(zzb, zzlrVar.zzd());
        dVar.add(zzc, (Object) null);
        dVar.add(zzd, zzlrVar.zzb());
        dVar.add(zze, (Object) null);
        dVar.add(zzf, zzlrVar.zzc());
        dVar.add(zzg, zzlrVar.zza());
        dVar.add(zzh, (Object) null);
        dVar.add(zzi, (Object) null);
        dVar.add(zzj, (Object) null);
    }
}
