package com.google.android.gms.internal.mlkit_common;

import android.os.SystemClock;
import com.google.android.gms.common.internal.GmsLogger;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.m;
import rd.b;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes3.dex */
public final class zzqd {
    private static final GmsLogger zza = new GmsLogger("RemoteModelUtils", "");

    public static zzlm zza(b bVar, m mVar, zzpt zzptVar) {
        zzlo zzloVar;
        ModelType zzb = zzptVar.zzb();
        String a10 = bVar.a();
        zzls zzlsVar = new zzls();
        zzln zzlnVar = new zzln();
        zzlnVar.zzc(bVar.b());
        zzlnVar.zzd(zzlp.CLOUD);
        zzlnVar.zza(zzag.zzb(a10));
        int ordinal = zzb.ordinal();
        if (ordinal != 2) {
            if (ordinal != 4) {
                if (ordinal != 5) {
                    zzloVar = zzlo.TYPE_UNKNOWN;
                } else {
                    zzloVar = zzlo.BASE_DIGITAL_INK;
                }
            } else {
                zzloVar = zzlo.CUSTOM;
            }
        } else {
            zzloVar = zzlo.BASE_TRANSLATE;
        }
        zzlnVar.zzb(zzloVar);
        zzlsVar.zzb(zzlnVar.zzg());
        zzlv zzc = zzlsVar.zzc();
        zzlj zzljVar = new zzlj();
        zzljVar.zzd(zzptVar.zzc());
        zzljVar.zzc(zzptVar.zzd());
        zzljVar.zzb(Long.valueOf(zzptVar.zza()));
        zzljVar.zzf(zzc);
        if (zzptVar.zzg()) {
            long b10 = mVar.b(bVar);
            if (b10 == 0) {
                zza.w("RemoteModelUtils", "Model downloaded without its beginning time recorded.");
            } else {
                long c10 = mVar.c(bVar);
                if (c10 == 0) {
                    c10 = SystemClock.elapsedRealtime();
                    mVar.d(bVar, c10);
                }
                zzljVar.zzg(Long.valueOf(c10 - b10));
            }
        }
        if (zzptVar.zzf()) {
            long b11 = mVar.b(bVar);
            if (b11 == 0) {
                zza.w("RemoteModelUtils", "Model downloaded without its beginning time recorded.");
            } else {
                zzljVar.zze(Long.valueOf(SystemClock.elapsedRealtime() - b11));
            }
        }
        return zzljVar.zzi();
    }
}
