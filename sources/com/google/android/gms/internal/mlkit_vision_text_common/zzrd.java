package com.google.android.gms.internal.mlkit_vision_text_common;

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
import com.google.mlkit.vision.text.internal.n;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
/* compiled from: com.google.android.gms:play-services-mlkit-text-recognition-common@@19.0.0 */
/* loaded from: classes3.dex */
public final class zzrd {
    private static zzbn zza;
    private static final zzbp zzb = zzbp.zzc("optional-module-barcode", "com.google.android.gms.vision.barcode");
    private final String zzc;
    private final String zzd;
    private final zzqt zze;
    private final m zzf;
    private final Task zzg;
    private final Task zzh;
    private final String zzi;
    private final int zzj;
    private final Map zzk = new HashMap();
    private final Map zzl = new HashMap();

    public zzrd(Context context, m mVar, zzqt zzqtVar, String str) {
        int i10;
        this.zzc = context.getPackageName();
        this.zzd = c.a(context);
        this.zzf = mVar;
        this.zze = zzqtVar;
        zzrp.zza();
        this.zzi = str;
        this.zzg = g.a().b(new zzqx(this));
        g a10 = g.a();
        mVar.getClass();
        this.zzh = a10.b(new zzqy(mVar));
        zzbp zzbpVar = zzb;
        if (zzbpVar.containsKey(str)) {
            i10 = DynamiteModule.getRemoteVersion(context, (String) zzbpVar.get(str));
        } else {
            i10 = -1;
        }
        this.zzj = i10;
    }

    static long zza(List list, double d10) {
        return ((Long) list.get(Math.max(((int) Math.ceil((d10 / 100.0d) * list.size())) - 1, 0))).longValue();
    }

    private static synchronized zzbn zzi() {
        synchronized (zzrd.class) {
            zzbn zzbnVar = zza;
            if (zzbnVar != null) {
                return zzbnVar;
            }
            k a10 = f.a(Resources.getSystem().getConfiguration());
            zzbk zzbkVar = new zzbk();
            for (int i10 = 0; i10 < a10.f(); i10++) {
                zzbkVar.zza(c.b(a10.c(i10)));
            }
            zzbn zzb2 = zzbkVar.zzb();
            zza = zzb2;
            return zzb2;
        }
    }

    private final String zzj() {
        if (this.zzg.isSuccessful()) {
            return (String) this.zzg.getResult();
        }
        return LibraryVersion.getInstance().getVersion(this.zzi);
    }

    private final boolean zzk(zzmw zzmwVar, long j10, long j11) {
        if (this.zzk.get(zzmwVar) == null || j10 - ((Long) this.zzk.get(zzmwVar)).longValue() > TimeUnit.SECONDS.toMillis(30L)) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ String zzb() {
        return LibraryVersion.getInstance().getVersion(this.zzi);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void zzc(zzqs zzqsVar, zzmw zzmwVar, String str) {
        String a10;
        zzqsVar.zzb(zzmwVar);
        String zzd = zzqsVar.zzd();
        zzps zzpsVar = new zzps();
        zzpsVar.zzb(this.zzc);
        zzpsVar.zzc(this.zzd);
        zzpsVar.zzh(zzi());
        zzpsVar.zzg(Boolean.TRUE);
        zzpsVar.zzl(zzd);
        zzpsVar.zzj(str);
        if (this.zzh.isSuccessful()) {
            a10 = (String) this.zzh.getResult();
        } else {
            a10 = this.zzf.a();
        }
        zzpsVar.zzi(a10);
        zzpsVar.zzd(10);
        zzpsVar.zzk(Integer.valueOf(this.zzj));
        zzqsVar.zzc(zzpsVar);
        this.zze.zza(zzqsVar);
    }

    public final void zzd(zzqs zzqsVar, zzmw zzmwVar) {
        zze(zzqsVar, zzmwVar, zzj());
    }

    public final void zze(zzqs zzqsVar, zzmw zzmwVar, String str) {
        g.d().execute(new zzqz(this, zzqsVar, zzmwVar, str));
    }

    public final void zzf(zzrc zzrcVar, zzmw zzmwVar) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!zzk(zzmwVar, elapsedRealtime, 30L)) {
            return;
        }
        this.zzk.put(zzmwVar, Long.valueOf(elapsedRealtime));
        zze(zzrcVar.zza(), zzmwVar, zzj());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void zzg(zzmw zzmwVar, n nVar) {
        zzbs zzbsVar = (zzbs) this.zzl.get(zzmwVar);
        if (zzbsVar != null) {
            for (Object obj : zzbsVar.zzo()) {
                ArrayList<Long> arrayList = new ArrayList(zzbsVar.zzc(obj));
                Collections.sort(arrayList);
                zzlz zzlzVar = new zzlz();
                long j10 = 0;
                for (Long l10 : arrayList) {
                    j10 += l10.longValue();
                }
                zzlzVar.zza(Long.valueOf(j10 / arrayList.size()));
                zzlzVar.zzc(Long.valueOf(zza(arrayList, 100.0d)));
                zzlzVar.zzf(Long.valueOf(zza(arrayList, 75.0d)));
                zzlzVar.zzd(Long.valueOf(zza(arrayList, 50.0d)));
                zzlzVar.zzb(Long.valueOf(zza(arrayList, 25.0d)));
                zzlzVar.zze(Long.valueOf(zza(arrayList, 0.0d)));
                zze(nVar.a(obj, arrayList.size(), zzlzVar.zzg()), zzmwVar, zzj());
            }
            this.zzl.remove(zzmwVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void zzh(zzmw zzmwVar, Object obj, long j10, n nVar) {
        if (!this.zzl.containsKey(zzmwVar)) {
            this.zzl.put(zzmwVar, zzar.zzp());
        }
        ((zzbs) this.zzl.get(zzmwVar)).zzm(obj, Long.valueOf(j10));
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (!zzk(zzmwVar, elapsedRealtime, 30L)) {
            return;
        }
        this.zzk.put(zzmwVar, Long.valueOf(elapsedRealtime));
        g.d().execute(new zzrb(this, zzmwVar, nVar));
    }
}
