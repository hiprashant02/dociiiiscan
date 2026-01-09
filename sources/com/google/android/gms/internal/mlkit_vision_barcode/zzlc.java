package com.google.android.gms.internal.mlkit_vision_barcode;

import com.box.androidsdk.content.models.BoxUser;
import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes3.dex */
final class zzlc implements c {
    static final zzlc zza = new zzlc();
    private static final b zzb;
    private static final b zzc;
    private static final b zzd;

    static {
        b.C0620b a10 = b.a(BoxUser.FIELD_LANGUAGE);
        zzdg zzdgVar = new zzdg();
        zzdgVar.zza(1);
        zzb = a10.b(zzdgVar.zzb()).a();
        b.C0620b a11 = b.a("durationMs");
        zzdg zzdgVar2 = new zzdg();
        zzdgVar2.zza(2);
        zzc = a11.b(zzdgVar2.zzb()).a();
        b.C0620b a12 = b.a("errorCode");
        zzdg zzdgVar3 = new zzdg();
        zzdgVar3.zza(3);
        zzd = a12.b(zzdgVar3.zzb()).a();
    }

    private zzlc() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        zzqe zzqeVar = (zzqe) obj;
        d dVar = (d) obj2;
        throw null;
    }
}
