package com.google.android.gms.internal.mlkit_vision_common;

import lc.b;
import lc.c;
import lc.d;
/* compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* loaded from: classes3.dex */
final class zzes implements c {
    static final zzes zza = new zzes();
    private static final b zzb;
    private static final b zzc;
    private static final b zzd;
    private static final b zze;

    static {
        b.C0620b a10 = b.a("isChargingRequired");
        zzae zzaeVar = new zzae();
        zzaeVar.zza(1);
        zzb = a10.b(zzaeVar.zzb()).a();
        b.C0620b a11 = b.a("isWifiRequired");
        zzae zzaeVar2 = new zzae();
        zzaeVar2.zza(2);
        zzc = a11.b(zzaeVar2.zzb()).a();
        b.C0620b a12 = b.a("isDeviceIdleRequired");
        zzae zzaeVar3 = new zzae();
        zzaeVar3.zza(3);
        zzd = a12.b(zzaeVar3.zzb()).a();
        b.C0620b a13 = b.a("canDownloadInBackground");
        zzae zzaeVar4 = new zzae();
        zzaeVar4.zza(4);
        zze = a13.b(zzaeVar4.zzb()).a();
    }

    private zzes() {
    }

    @Override // lc.c
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) {
        zzjb zzjbVar = (zzjb) obj;
        d dVar = (d) obj2;
        throw null;
    }
}
