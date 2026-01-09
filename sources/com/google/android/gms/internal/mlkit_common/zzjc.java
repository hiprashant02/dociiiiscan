package com.google.android.gms.internal.mlkit_common;

import com.box.androidsdk.content.models.BoxUser;
import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes3.dex */
final class zzjc implements c {
    static final zzjc zza = new zzjc();
    private static final b zzb;
    private static final b zzc;

    static {
        b.C0620b a10 = b.a(BoxUser.FIELD_LANGUAGE);
        zzbk zzbkVar = new zzbk();
        zzbkVar.zza(1);
        zzb = a10.b(zzbkVar.zzb()).a();
        b.C0620b a11 = b.a("errorCode");
        zzbk zzbkVar2 = new zzbk();
        zzbkVar2.zza(2);
        zzc = a11.b(zzbkVar2.zzb()).a();
    }

    private zzjc() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        zzoi zzoiVar = (zzoi) obj;
        d dVar = (d) obj2;
        throw null;
    }
}
