package com.google.android.gms.internal.mlkit_vision_barcode;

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
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
/* compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.2.0 */
/* loaded from: classes3.dex */
public final class zzrl {
    private static zzcd zza;
    private static final zzcf zzb = zzcf.zzc("optional-module-barcode", "com.google.android.gms.vision.barcode");
    private final String zzc;
    private final String zzd;
    private final zzrb zze;
    private final m zzf;
    private final Task zzg;
    private final Task zzh;
    private final String zzi;
    private final int zzj;
    private final Map zzk = new HashMap();
    private final Map zzl = new HashMap();

    public zzrl(Context context, m mVar, zzrb zzrbVar, String str) {
        int i10;
        this.zzc = context.getPackageName();
        this.zzd = c.a(context);
        this.zzf = mVar;
        this.zze = zzrbVar;
        zzrx.zza();
        this.zzi = str;
        this.zzg = g.a().b(new zzrf(this));
        g a10 = g.a();
        mVar.getClass();
        this.zzh = a10.b(new zzrg(mVar));
        zzcf zzcfVar = zzb;
        if (zzcfVar.containsKey(str)) {
            i10 = DynamiteModule.getRemoteVersion(context, (String) zzcfVar.get(str));
        } else {
            i10 = -1;
        }
        this.zzj = i10;
    }

    static long zza(List list, double d10) {
        return ((Long) list.get(Math.max(((int) Math.ceil((d10 / 100.0d) * list.size())) - 1, 0))).longValue();
    }

    private static synchronized zzcd zzi() {
        synchronized (zzrl.class) {
            zzcd zzcdVar = zza;
            if (zzcdVar != null) {
                return zzcdVar;
            }
            k a10 = f.a(Resources.getSystem().getConfiguration());
            zzca zzcaVar = new zzca();
            for (int i10 = 0; i10 < a10.f(); i10++) {
                zzcaVar.zzd(c.b(a10.c(i10)));
            }
            zzcd zzf = zzcaVar.zzf();
            zza = zzf;
            return zzf;
        }
    }

    private final String zzj() {
        if (this.zzg.isSuccessful()) {
            return (String) this.zzg.getResult();
        }
        return LibraryVersion.getInstance().getVersion(this.zzi);
    }

    private final boolean zzk(zzne zzneVar, long j10, long j11) {
        if (this.zzk.get(zzneVar) == null || j10 - ((Long) this.zzk.get(zzneVar)).longValue() > TimeUnit.SECONDS.toMillis(30L)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ String zzb() {
        return LibraryVersion.getInstance().getVersion(this.zzi);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void zzc(zzra zzraVar, zzne zzneVar, String str) {
        String a10;
        zzraVar.zzb(zzneVar);
        String zzd = zzraVar.zzd();
        zzpx zzpxVar = new zzpx();
        zzpxVar.zzb(this.zzc);
        zzpxVar.zzc(this.zzd);
        zzpxVar.zzh(zzi());
        zzpxVar.zzg(Boolean.TRUE);
        zzpxVar.zzl(zzd);
        zzpxVar.zzj(str);
        if (this.zzh.isSuccessful()) {
            a10 = (String) this.zzh.getResult();
        } else {
            a10 = this.zzf.a();
        }
        zzpxVar.zzi(a10);
        zzpxVar.zzd(10);
        zzpxVar.zzk(Integer.valueOf(this.zzj));
        zzraVar.zzc(zzpxVar);
        this.zze.zza(zzraVar);
    }

    public final void zzd(zzra zzraVar, zzne zzneVar) {
        zze(zzraVar, zzneVar, zzj());
    }

    public final void zze(zzra zzraVar, zzne zzneVar, String str) {
        g.d().execute(new zzrh(this, zzraVar, zzneVar, str));
    }

    public final void zzf(zzrk zzrkVar, zzne zzneVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!zzk(zzneVar, elapsedRealtime, 30L)) {
            return;
        }
        this.zzk.put(zzneVar, Long.valueOf(elapsedRealtime));
        zze(zzrkVar.zza(), zzneVar, zzj());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void zzg(zzne zzneVar, com.google.mlkit.vision.barcode.internal.g gVar) {
        zzci zzciVar = (zzci) this.zzl.get(zzneVar);
        if (zzciVar != null) {
            for (Object obj : zzciVar.zzo()) {
                ArrayList<Long> arrayList = new ArrayList(zzciVar.zzc(obj));
                Collections.sort(arrayList);
                zzmh zzmhVar = new zzmh();
                long j10 = 0;
                for (Long l10 : arrayList) {
                    j10 += l10.longValue();
                }
                zzmhVar.zza(Long.valueOf(j10 / arrayList.size()));
                zzmhVar.zzc(Long.valueOf(zza(arrayList, 100.0d)));
                zzmhVar.zzf(Long.valueOf(zza(arrayList, 75.0d)));
                zzmhVar.zzd(Long.valueOf(zza(arrayList, 50.0d)));
                zzmhVar.zzb(Long.valueOf(zza(arrayList, 25.0d)));
                zzmhVar.zze(Long.valueOf(zza(arrayList, 0.0d)));
                zze(gVar.a(obj, arrayList.size(), zzmhVar.zzg()), zzneVar, zzj());
            }
            this.zzl.remove(zzneVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void zzh(zzne zzneVar, Object obj, long j10, com.google.mlkit.vision.barcode.internal.g gVar) {
        if (!this.zzl.containsKey(zzneVar)) {
            this.zzl.put(zzneVar, zzbh.zzp());
        }
        ((zzci) this.zzl.get(zzneVar)).zzm(obj, Long.valueOf(j10));
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!zzk(zzneVar, elapsedRealtime, 30L)) {
            return;
        }
        this.zzk.put(zzneVar, Long.valueOf(elapsedRealtime));
        g.d().execute(new zzrj(this, zzneVar, gVar));
    }
}
