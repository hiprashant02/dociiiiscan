package com.google.android.gms.internal.mlkit_vision_common;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import androidx.core.os.f;
import androidx.core.os.k;
import com.google.android.gms.common.internal.LibraryVersion;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.sdkinternal.c;
import com.google.mlkit.common.sdkinternal.g;
import com.google.mlkit.common.sdkinternal.m;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
/* compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* loaded from: classes3.dex */
public final class zzmj {
    private static zzp zza;
    private static final zzr zzb = zzr.zzc("optional-module-barcode", "com.google.android.gms.vision.barcode");
    private final String zzc;
    private final String zzd;
    private final zzmc zze;
    private final m zzf;
    private final Task zzg;
    private final Task zzh;
    private final String zzi;
    private final int zzj;
    private final Map zzk = new HashMap();
    private final Map zzl = new HashMap();

    public zzmj(Context context, m mVar, zzmc zzmcVar, String str) {
        int i10;
        this.zzc = context.getPackageName();
        this.zzd = c.a(context);
        this.zzf = mVar;
        this.zze = zzmcVar;
        zzmw.zza();
        this.zzi = str;
        this.zzg = g.a().b(new zzmg(this));
        g a10 = g.a();
        mVar.getClass();
        this.zzh = a10.b(new zzmh(mVar));
        zzr zzrVar = zzb;
        if (zzrVar.containsKey(str)) {
            i10 = DynamiteModule.getRemoteVersion(context, (String) zzrVar.get(str));
        } else {
            i10 = -1;
        }
        this.zzj = i10;
    }

    private static synchronized zzp zzd() {
        synchronized (zzmj.class) {
            zzp zzpVar = zza;
            if (zzpVar != null) {
                return zzpVar;
            }
            k a10 = f.a(Resources.getSystem().getConfiguration());
            zzm zzmVar = new zzm();
            for (int i10 = 0; i10 < a10.f(); i10++) {
                zzmVar.zzb(c.b(a10.c(i10)));
            }
            zzp zzc = zzmVar.zzc();
            zza = zzc;
            return zzc;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ String zza() {
        return LibraryVersion.getInstance().getVersion(this.zzi);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void zzb(zzmb zzmbVar, zziv zzivVar, String str) {
        String a10;
        zzmbVar.zza(zzivVar);
        String zzc = zzmbVar.zzc();
        zzky zzkyVar = new zzky();
        zzkyVar.zzb(this.zzc);
        zzkyVar.zzc(this.zzd);
        zzkyVar.zzh(zzd());
        zzkyVar.zzg(Boolean.TRUE);
        zzkyVar.zzl(zzc);
        zzkyVar.zzj(str);
        if (this.zzh.isSuccessful()) {
            a10 = (String) this.zzh.getResult();
        } else {
            a10 = this.zzf.a();
        }
        zzkyVar.zzi(a10);
        zzkyVar.zzd(10);
        zzkyVar.zzk(Integer.valueOf(this.zzj));
        zzmbVar.zzb(zzkyVar);
        this.zze.zza(zzmbVar);
    }

    public final void zzc(zzmt zzmtVar, zziv zzivVar) {
        zzii zziiVar;
        zzio zzioVar;
        String version;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (this.zzk.get(zzivVar) != null && elapsedRealtime - ((Long) this.zzk.get(zzivVar)).longValue() <= TimeUnit.SECONDS.toMillis(30L)) {
            return;
        }
        this.zzk.put(zzivVar, Long.valueOf(elapsedRealtime));
        int i10 = zzmtVar.zza;
        int i11 = zzmtVar.zzb;
        int i12 = zzmtVar.zzc;
        int i13 = zzmtVar.zzd;
        int i14 = zzmtVar.zze;
        long j10 = zzmtVar.zzf;
        int i15 = zzmtVar.zzg;
        zzin zzinVar = new zzin();
        if (i10 != -1) {
            if (i10 != 35) {
                if (i10 != 842094169) {
                    if (i10 != 16) {
                        if (i10 != 17) {
                            zziiVar = zzii.UNKNOWN_FORMAT;
                        } else {
                            zziiVar = zzii.NV21;
                        }
                    } else {
                        zziiVar = zzii.NV16;
                    }
                } else {
                    zziiVar = zzii.YV12;
                }
            } else {
                zziiVar = zzii.YUV_420_888;
            }
        } else {
            zziiVar = zzii.BITMAP;
        }
        zzinVar.zzd(zziiVar);
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        zzioVar = zzio.ANDROID_MEDIA_IMAGE;
                    } else {
                        zzioVar = zzio.FILEPATH;
                    }
                } else {
                    zzioVar = zzio.BYTEBUFFER;
                }
            } else {
                zzioVar = zzio.BYTEARRAY;
            }
        } else {
            zzioVar = zzio.BITMAP;
        }
        zzinVar.zzf(zzioVar);
        zzinVar.zzc(Integer.valueOf(i12));
        zzinVar.zze(Integer.valueOf(i13));
        zzinVar.zzg(Integer.valueOf(i14));
        zzinVar.zzb(Long.valueOf(j10));
        zzinVar.zzh(Integer.valueOf(i15));
        zziq zzj = zzinVar.zzj();
        zziw zziwVar = new zziw();
        zziwVar.zzd(zzj);
        zzmb zze = zzmk.zze(zziwVar);
        if (this.zzg.isSuccessful()) {
            version = (String) this.zzg.getResult();
        } else {
            version = LibraryVersion.getInstance().getVersion(this.zzi);
        }
        g.d().execute(new zzmi(this, zze, zzivVar, version));
    }
}
