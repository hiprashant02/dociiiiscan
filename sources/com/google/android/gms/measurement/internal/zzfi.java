package com.google.android.gms.measurement.internal;

import com.ironsource.b9;
import com.ironsource.ge;
import java.util.HashMap;
import java.util.concurrent.Callable;
/* compiled from: com.google.android.gms:play-services-measurement@@21.1.1 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzfi implements Callable {
    public final /* synthetic */ zzfp zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzfi(zzfp zzfpVar, String str) {
        this.zza = zzfpVar;
        this.zzb = str;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        zzfp zzfpVar = this.zza;
        String str = this.zzb;
        zzh zzj = zzfpVar.zzf.zzi().zzj(str);
        HashMap hashMap = new HashMap();
        hashMap.put(ge.G, "android");
        hashMap.put(b9.h.V, str);
        zzfpVar.zzs.zzf().zzh();
        hashMap.put("gmp_version", 73000L);
        if (zzj != null) {
            String zzw = zzj.zzw();
            if (zzw != null) {
                hashMap.put("app_version", zzw);
            }
            hashMap.put("app_version_int", Long.valueOf(zzj.zzb()));
            hashMap.put("dynamite_version", Long.valueOf(zzj.zzk()));
        }
        return hashMap;
    }
}
