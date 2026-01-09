package com.google.android.gms.internal.mlkit_vision_text_common;

import com.box.androidsdk.content.models.BoxUser;
import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes3.dex */
final class zzks implements c {
    static final zzks zza = new zzks();
    private static final b zzb;
    private static final b zzc;

    static {
        b.C0620b a10 = b.a(BoxUser.FIELD_LANGUAGE);
        zzcw zzcwVar = new zzcw();
        zzcwVar.zza(1);
        zzb = a10.b(zzcwVar.zzb()).a();
        b.C0620b a11 = b.a("errorCode");
        zzcw zzcwVar2 = new zzcw();
        zzcwVar2.zza(2);
        zzc = a11.b(zzcwVar2.zzb()).a();
    }

    private zzks() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        zzpx zzpxVar = (zzpx) obj;
        d dVar = (d) obj2;
        throw null;
    }
}
