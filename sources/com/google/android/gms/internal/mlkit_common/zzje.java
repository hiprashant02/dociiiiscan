package com.google.android.gms.internal.mlkit_common;

import com.box.androidsdk.content.models.BoxUser;
import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes3.dex */
final class zzje implements c {
    static final zzje zza = new zzje();
    private static final b zzb;
    private static final b zzc;
    private static final b zzd;

    static {
        b.C0620b a10 = b.a(BoxUser.FIELD_LANGUAGE);
        zzbk zzbkVar = new zzbk();
        zzbkVar.zza(1);
        zzb = a10.b(zzbkVar.zzb()).a();
        b.C0620b a11 = b.a("durationMs");
        zzbk zzbkVar2 = new zzbk();
        zzbkVar2.zza(2);
        zzc = a11.b(zzbkVar2.zzb()).a();
        b.C0620b a12 = b.a("errorCode");
        zzbk zzbkVar3 = new zzbk();
        zzbkVar3.zza(3);
        zzd = a12.b(zzbkVar3.zzb()).a();
    }

    private zzje() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        zzok zzokVar = (zzok) obj;
        d dVar = (d) obj2;
        throw null;
    }
}
