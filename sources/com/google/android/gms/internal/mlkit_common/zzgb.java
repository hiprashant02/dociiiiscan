package com.google.android.gms.internal.mlkit_common;

import com.box.androidsdk.content.models.BoxEvent;
import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes3.dex */
final class zzgb implements c {
    static final zzgb zza = new zzgb();
    private static final b zzb;
    private static final b zzc;

    static {
        b.C0620b a10 = b.a(BoxEvent.FIELD_SOURCE);
        zzbk zzbkVar = new zzbk();
        zzbkVar.zza(1);
        zzb = a10.b(zzbkVar.zzb()).a();
        b.C0620b a11 = b.a("errorCode");
        zzbk zzbkVar2 = new zzbk();
        zzbkVar2.zza(2);
        zzc = a11.b(zzbkVar2.zzb()).a();
    }

    private zzgb() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        zzoo zzooVar = (zzoo) obj;
        d dVar = (d) obj2;
        throw null;
    }
}
