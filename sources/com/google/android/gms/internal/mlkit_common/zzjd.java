package com.google.android.gms.internal.mlkit_common;

import com.box.androidsdk.content.models.BoxUser;
import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes3.dex */
final class zzjd implements c {
    static final zzjd zza = new zzjd();
    private static final b zzb;
    private static final b zzc;

    static {
        b.C0620b a10 = b.a(BoxUser.FIELD_LANGUAGE);
        zzbk zzbkVar = new zzbk();
        zzbkVar.zza(1);
        zzb = a10.b(zzbkVar.zzb()).a();
        b.C0620b a11 = b.a("inferenceCommonLogEvent");
        zzbk zzbkVar2 = new zzbk();
        zzbkVar2.zza(2);
        zzc = a11.b(zzbkVar2.zzb()).a();
    }

    private zzjd() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        zzoj zzojVar = (zzoj) obj;
        d dVar = (d) obj2;
        throw null;
    }
}
