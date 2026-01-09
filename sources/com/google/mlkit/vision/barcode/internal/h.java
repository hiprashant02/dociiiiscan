package com.google.mlkit.vision.barcode.internal;

import android.os.SystemClock;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_vision_barcode.zzca;
import com.google.android.gms.internal.mlkit_vision_barcode.zzdw;
import com.google.android.gms.internal.mlkit_vision_barcode.zzdx;
import com.google.android.gms.internal.mlkit_vision_barcode.zzdz;
import com.google.android.gms.internal.mlkit_vision_barcode.zzmj;
import com.google.android.gms.internal.mlkit_vision_barcode.zzmn;
import com.google.android.gms.internal.mlkit_vision_barcode.zzmo;
import com.google.android.gms.internal.mlkit_vision_barcode.zzmu;
import com.google.android.gms.internal.mlkit_vision_barcode.zznc;
import com.google.android.gms.internal.mlkit_vision_barcode.zznd;
import com.google.android.gms.internal.mlkit_vision_barcode.zzne;
import com.google.android.gms.internal.mlkit_vision_barcode.zznf;
import com.google.android.gms.internal.mlkit_vision_barcode.zznr;
import com.google.android.gms.internal.mlkit_vision_barcode.zzra;
import com.google.android.gms.internal.mlkit_vision_barcode.zzri;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrl;
import com.google.android.gms.internal.mlkit_vision_barcode.zzrn;
import com.google.android.gms.internal.mlkit_vision_barcode.zzro;
import com.google.mlkit.common.MlKitException;
import java.util.Iterator;
import java.util.List;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes2.dex */
public final class h extends com.google.mlkit.common.sdkinternal.f {

    /* renamed from: j  reason: collision with root package name */
    private static final yd.d f20259j = yd.d.b();

    /* renamed from: k  reason: collision with root package name */
    static boolean f20260k = true;

    /* renamed from: d  reason: collision with root package name */
    private final td.b f20261d;

    /* renamed from: e  reason: collision with root package name */
    private final i f20262e;

    /* renamed from: f  reason: collision with root package name */
    private final zzrl f20263f;

    /* renamed from: g  reason: collision with root package name */
    private final zzrn f20264g;

    /* renamed from: h  reason: collision with root package name */
    private final yd.a f20265h = new yd.a();

    /* renamed from: i  reason: collision with root package name */
    private boolean f20266i;

    public h(com.google.mlkit.common.sdkinternal.i iVar, td.b bVar, i iVar2, zzrl zzrlVar) {
        Preconditions.checkNotNull(iVar, "MlKitContext can not be null");
        Preconditions.checkNotNull(bVar, "BarcodeScannerOptions can not be null");
        this.f20261d = bVar;
        this.f20262e = iVar2;
        this.f20263f = zzrlVar;
        this.f20264g = zzrn.zza(iVar.b());
    }

    private final void m(zznd zzndVar, long j10, xd.a aVar, List list) {
        int i10;
        zzca zzcaVar = new zzca();
        zzca zzcaVar2 = new zzca();
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ud.a aVar2 = (ud.a) it2.next();
                zzcaVar.zzd(b.a(aVar2.f()));
                zzcaVar2.zzd(b.b(aVar2.k()));
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime() - j10;
        this.f20263f.zzf(new f(this, elapsedRealtime, zzndVar, zzcaVar, zzcaVar2, aVar), zzne.ON_DEVICE_BARCODE_DETECT);
        zzdx zzdxVar = new zzdx();
        zzdxVar.zze(zzndVar);
        zzdxVar.zzf(Boolean.valueOf(f20260k));
        zzdxVar.zzg(b.c(this.f20261d));
        zzdxVar.zzc(zzcaVar.zzf());
        zzdxVar.zzd(zzcaVar2.zzf());
        zzdz zzh = zzdxVar.zzh();
        g gVar = new g(this);
        com.google.mlkit.common.sdkinternal.g.d().execute(new zzri(this.f20263f, zzne.AGGREGATED_ON_DEVICE_BARCODE_DETECTION, zzh, elapsedRealtime, gVar));
        long currentTimeMillis = System.currentTimeMillis();
        boolean z10 = this.f20266i;
        long j11 = currentTimeMillis - elapsedRealtime;
        zzrn zzrnVar = this.f20264g;
        if (true != z10) {
            i10 = 24301;
        } else {
            i10 = 24302;
        }
        zzrnVar.zzc(i10, zzndVar.zza(), j11, currentTimeMillis);
    }

    @Override // com.google.mlkit.common.sdkinternal.k
    public final synchronized void b() {
        this.f20266i = this.f20262e.zzc();
    }

    @Override // com.google.mlkit.common.sdkinternal.k
    public final synchronized void d() {
        zznc zzncVar;
        this.f20262e.zzb();
        f20260k = true;
        zzrl zzrlVar = this.f20263f;
        zznf zznfVar = new zznf();
        if (this.f20266i) {
            zzncVar = zznc.TYPE_THICK;
        } else {
            zzncVar = zznc.TYPE_THIN;
        }
        zznfVar.zze(zzncVar);
        zznr zznrVar = new zznr();
        zznrVar.zzi(b.c(this.f20261d));
        zznfVar.zzg(zznrVar.zzj());
        zzrlVar.zzd(zzro.zzf(zznfVar), zzne.ON_DEVICE_BARCODE_CLOSE);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ zzra j(long j10, zznd zzndVar, zzca zzcaVar, zzca zzcaVar2, xd.a aVar) {
        zzmo zzmoVar;
        zznc zzncVar;
        zznr zznrVar = new zznr();
        zzmu zzmuVar = new zzmu();
        zzmuVar.zzc(Long.valueOf(j10));
        zzmuVar.zzd(zzndVar);
        zzmuVar.zze(Boolean.valueOf(f20260k));
        Boolean bool = Boolean.TRUE;
        zzmuVar.zza(bool);
        zzmuVar.zzb(bool);
        zznrVar.zzh(zzmuVar.zzf());
        zznrVar.zzi(b.c(this.f20261d));
        zznrVar.zze(zzcaVar.zzf());
        zznrVar.zzf(zzcaVar2.zzf());
        int g10 = aVar.g();
        int d10 = f20259j.d(aVar);
        zzmn zzmnVar = new zzmn();
        if (g10 != -1) {
            if (g10 != 35) {
                if (g10 != 842094169) {
                    if (g10 != 16) {
                        if (g10 != 17) {
                            zzmoVar = zzmo.UNKNOWN_FORMAT;
                        } else {
                            zzmoVar = zzmo.NV21;
                        }
                    } else {
                        zzmoVar = zzmo.NV16;
                    }
                } else {
                    zzmoVar = zzmo.YV12;
                }
            } else {
                zzmoVar = zzmo.YUV_420_888;
            }
        } else {
            zzmoVar = zzmo.BITMAP;
        }
        zzmnVar.zza(zzmoVar);
        zzmnVar.zzb(Integer.valueOf(d10));
        zznrVar.zzg(zzmnVar.zzd());
        zznf zznfVar = new zznf();
        if (this.f20266i) {
            zzncVar = zznc.TYPE_THICK;
        } else {
            zzncVar = zznc.TYPE_THIN;
        }
        zznfVar.zze(zzncVar);
        zznfVar.zzg(zznrVar.zzj());
        return zzro.zzf(zznfVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ zzra k(zzdz zzdzVar, int i10, zzmj zzmjVar) {
        zznc zzncVar;
        zznf zznfVar = new zznf();
        if (this.f20266i) {
            zzncVar = zznc.TYPE_THICK;
        } else {
            zzncVar = zznc.TYPE_THIN;
        }
        zznfVar.zze(zzncVar);
        zzdw zzdwVar = new zzdw();
        zzdwVar.zza(Integer.valueOf(i10));
        zzdwVar.zzc(zzdzVar);
        zzdwVar.zzb(zzmjVar);
        zznfVar.zzd(zzdwVar.zze());
        return zzro.zzf(zznfVar);
    }

    @Override // com.google.mlkit.common.sdkinternal.f
    /* renamed from: l */
    public final synchronized List i(xd.a aVar) {
        zznd zzndVar;
        List a10;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f20265h.a(aVar);
        try {
            a10 = this.f20262e.a(aVar);
            m(zznd.NO_ERROR, elapsedRealtime, aVar, a10);
            f20260k = false;
        } catch (MlKitException e10) {
            if (e10.a() == 14) {
                zzndVar = zznd.MODEL_NOT_DOWNLOADED;
            } else {
                zzndVar = zznd.UNKNOWN_ERROR;
            }
            m(zzndVar, elapsedRealtime, aVar, null);
            throw e10;
        }
        return a10;
    }
}
