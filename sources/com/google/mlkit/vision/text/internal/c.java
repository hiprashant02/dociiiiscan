package com.google.mlkit.vision.text.internal;

import android.os.SystemClock;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_vision_text_common.zzem;
import com.google.android.gms.internal.mlkit_vision_text_common.zzen;
import com.google.android.gms.internal.mlkit_vision_text_common.zzep;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmb;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmf;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmg;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmm;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmu;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmv;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmw;
import com.google.android.gms.internal.mlkit_vision_text_common.zzmx;
import com.google.android.gms.internal.mlkit_vision_text_common.zzpe;
import com.google.android.gms.internal.mlkit_vision_text_common.zzpg;
import com.google.android.gms.internal.mlkit_vision_text_common.zzph;
import com.google.android.gms.internal.mlkit_vision_text_common.zzqs;
import com.google.android.gms.internal.mlkit_vision_text_common.zzra;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrd;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrf;
import com.google.android.gms.internal.mlkit_vision_text_common.zzrg;
import com.google.mlkit.common.MlKitException;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes2.dex */
public class c extends com.google.mlkit.common.sdkinternal.f<zd.a, xd.a> {

    /* renamed from: i  reason: collision with root package name */
    static boolean f20297i = true;

    /* renamed from: d  reason: collision with root package name */
    private final j f20299d;

    /* renamed from: e  reason: collision with root package name */
    private final zzrd f20300e;

    /* renamed from: f  reason: collision with root package name */
    private final zzrf f20301f;

    /* renamed from: g  reason: collision with root package name */
    private final zd.d f20302g;

    /* renamed from: j  reason: collision with root package name */
    private static final yd.d f20298j = yd.d.b();
    @KeepForSdk

    /* renamed from: h  reason: collision with root package name */
    private static final com.google.mlkit.common.sdkinternal.n f20296h = new com.google.mlkit.common.sdkinternal.n();

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(zzrd zzrdVar, j jVar, zd.d dVar) {
        super(f20296h);
        this.f20300e = zzrdVar;
        this.f20299d = jVar;
        this.f20301f = zzrf.zza(com.google.mlkit.common.sdkinternal.i.c().b());
        this.f20302g = dVar;
    }

    private final void m(zzmv zzmvVar, long j10, xd.a aVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - j10;
        this.f20300e.zzf(new m(this, elapsedRealtime, zzmvVar, aVar), zzmw.ON_DEVICE_TEXT_DETECT);
        zzen zzenVar = new zzen();
        zzenVar.zza(zzmvVar);
        zzenVar.zzb(Boolean.valueOf(f20297i));
        zzph zzphVar = new zzph();
        zzphVar.zza(a.a(this.f20302g.h()));
        zzenVar.zzc(zzphVar.zzc());
        zzep zzd = zzenVar.zzd();
        n nVar = new n(this);
        com.google.mlkit.common.sdkinternal.g.d().execute(new zzra(this.f20300e, zzmw.AGGREGATED_ON_DEVICE_TEXT_DETECTION, zzd, elapsedRealtime, nVar));
        long currentTimeMillis = System.currentTimeMillis();
        this.f20301f.zzc(this.f20302g.e(), zzmvVar.zza(), currentTimeMillis - elapsedRealtime, currentTimeMillis);
    }

    @Override // com.google.mlkit.common.sdkinternal.k
    public final synchronized void b() {
        this.f20299d.zzb();
    }

    @Override // com.google.mlkit.common.sdkinternal.k
    public final synchronized void d() {
        f20297i = true;
        this.f20299d.zzc();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ zzqs j(long j10, zzmv zzmvVar, xd.a aVar) {
        zzmg zzmgVar;
        zzmu zzmuVar;
        zzpe zzpeVar = new zzpe();
        zzmm zzmmVar = new zzmm();
        zzmmVar.zzc(Long.valueOf(j10));
        zzmmVar.zzd(zzmvVar);
        zzmmVar.zze(Boolean.valueOf(f20297i));
        Boolean bool = Boolean.TRUE;
        zzmmVar.zza(bool);
        zzmmVar.zzb(bool);
        zzpeVar.zzd(zzmmVar.zzf());
        yd.d dVar = f20298j;
        int c10 = dVar.c(aVar);
        int d10 = dVar.d(aVar);
        zzmf zzmfVar = new zzmf();
        if (c10 != -1) {
            if (c10 != 35) {
                if (c10 != 842094169) {
                    if (c10 != 16) {
                        if (c10 != 17) {
                            zzmgVar = zzmg.UNKNOWN_FORMAT;
                        } else {
                            zzmgVar = zzmg.NV21;
                        }
                    } else {
                        zzmgVar = zzmg.NV16;
                    }
                } else {
                    zzmgVar = zzmg.YV12;
                }
            } else {
                zzmgVar = zzmg.YUV_420_888;
            }
        } else {
            zzmgVar = zzmg.BITMAP;
        }
        zzmfVar.zza(zzmgVar);
        zzmfVar.zzb(Integer.valueOf(d10));
        zzpeVar.zzc(zzmfVar.zzd());
        zzph zzphVar = new zzph();
        zzphVar.zza(a.a(this.f20302g.h()));
        zzpeVar.zze(zzphVar.zzc());
        zzpg zzf = zzpeVar.zzf();
        zzmx zzmxVar = new zzmx();
        if (this.f20302g.d()) {
            zzmuVar = zzmu.TYPE_THICK;
        } else {
            zzmuVar = zzmu.TYPE_THIN;
        }
        zzmxVar.zze(zzmuVar);
        zzmxVar.zzh(zzf);
        return zzrg.zzf(zzmxVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ zzqs k(zzep zzepVar, int i10, zzmb zzmbVar) {
        zzmu zzmuVar;
        zzmx zzmxVar = new zzmx();
        if (this.f20302g.d()) {
            zzmuVar = zzmu.TYPE_THICK;
        } else {
            zzmuVar = zzmu.TYPE_THIN;
        }
        zzmxVar.zze(zzmuVar);
        zzem zzemVar = new zzem();
        zzemVar.zza(Integer.valueOf(i10));
        zzemVar.zzc(zzepVar);
        zzemVar.zzb(zzmbVar);
        zzmxVar.zzd(zzemVar.zze());
        return zzrg.zzf(zzmxVar);
    }

    @Override // com.google.mlkit.common.sdkinternal.f
    /* renamed from: l */
    public final synchronized zd.a i(xd.a aVar) {
        zzmv zzmvVar;
        zd.a a10;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        try {
            a10 = this.f20299d.a(aVar);
            m(zzmv.NO_ERROR, elapsedRealtime, aVar);
            f20297i = false;
        } catch (MlKitException e10) {
            if (e10.a() == 14) {
                zzmvVar = zzmv.MODEL_NOT_DOWNLOADED;
            } else {
                zzmvVar = zzmv.UNKNOWN_ERROR;
            }
            m(zzmvVar, elapsedRealtime, aVar);
            throw e10;
        }
        return a10;
    }
}
