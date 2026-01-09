package com.google.android.gms.internal.mlkit_vision_common;

import com.box.androidsdk.content.models.BoxUser;
import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* loaded from: classes3.dex */
final class zzgy implements c {
    static final zzgy zza = new zzgy();
    private static final b zzb;
    private static final b zzc;

    static {
        b.C0620b a10 = b.a(BoxUser.FIELD_LANGUAGE);
        zzae zzaeVar = new zzae();
        zzaeVar.zza(1);
        zzb = a10.b(zzaeVar.zzb()).a();
        b.C0620b a11 = b.a("inferenceCommonLogEvent");
        zzae zzaeVar2 = new zzae();
        zzaeVar2.zza(2);
        zzc = a11.b(zzaeVar2.zzb()).a();
    }

    private zzgy() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        zzle zzleVar = (zzle) obj;
        d dVar = (d) obj2;
        throw null;
    }
}
