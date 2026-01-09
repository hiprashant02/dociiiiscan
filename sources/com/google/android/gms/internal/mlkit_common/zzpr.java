package com.google.android.gms.internal.mlkit_common;

import android.content.Context;
import android.content.res.Resources;
import androidx.core.os.f;
import androidx.core.os.k;
import com.google.android.gms.common.internal.LibraryVersion;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.tasks.Task;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.c;
import com.google.mlkit.common.sdkinternal.g;
import com.google.mlkit.common.sdkinternal.m;
import java.util.HashMap;
import java.util.Map;
import rd.b;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes3.dex */
public final class zzpr {
    private static zzar zza;
    private static final zzau zzb = zzau.zzc("optional-module-barcode", "com.google.android.gms.vision.barcode");
    private final String zzc;
    private final String zzd;
    private final zzpj zze;
    private final m zzf;
    private final Task zzg;
    private final Task zzh;
    private final String zzi;
    private final int zzj;
    private final Map zzk = new HashMap();
    private final Map zzl = new HashMap();

    public zzpr(Context context, m mVar, zzpj zzpjVar, String str) {
        int i10;
        this.zzc = context.getPackageName();
        this.zzd = c.a(context);
        this.zzf = mVar;
        this.zze = zzpjVar;
        zzqf.zza();
        this.zzi = str;
        this.zzg = g.a().b(new zzpn(this));
        g a10 = g.a();
        mVar.getClass();
        this.zzh = a10.b(new zzpo(mVar));
        zzau zzauVar = zzb;
        if (zzauVar.containsKey(str)) {
            i10 = DynamiteModule.getRemoteVersion(context, (String) zzauVar.get(str));
        } else {
            i10 = -1;
        }
        this.zzj = i10;
    }

    private static synchronized zzar zzh() {
        synchronized (zzpr.class) {
            zzar zzarVar = zza;
            if (zzarVar != null) {
                return zzarVar;
            }
            k a10 = f.a(Resources.getSystem().getConfiguration());
            zzao zzaoVar = new zzao();
            for (int i10 = 0; i10 < a10.f(); i10++) {
                zzaoVar.zzb(c.b(a10.c(i10)));
            }
            zzar zzc = zzaoVar.zzc();
            zza = zzc;
            return zzc;
        }
    }

    private final zzod zzi(String str, String str2) {
        String a10;
        zzod zzodVar = new zzod();
        zzodVar.zzb(this.zzc);
        zzodVar.zzc(this.zzd);
        zzodVar.zzh(zzh());
        zzodVar.zzg(Boolean.TRUE);
        zzodVar.zzl(str);
        zzodVar.zzj(str2);
        if (this.zzh.isSuccessful()) {
            a10 = (String) this.zzh.getResult();
        } else {
            a10 = this.zzf.a();
        }
        zzodVar.zzi(a10);
        zzodVar.zzd(10);
        zzodVar.zzk(Integer.valueOf(this.zzj));
        return zzodVar;
    }

    private final String zzj() {
        if (this.zzg.isSuccessful()) {
            return (String) this.zzg.getResult();
        }
        return LibraryVersion.getInstance().getVersion(this.zzi);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ String zza() {
        return LibraryVersion.getInstance().getVersion(this.zzi);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void zzb(zzpi zzpiVar, zzlf zzlfVar, String str) {
        zzpiVar.zza(zzlfVar);
        zzpiVar.zzc(zzi(zzpiVar.zzd(), str));
        this.zze.zza(zzpiVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void zzc(zzpi zzpiVar, zzpt zzptVar, b bVar) {
        zzpiVar.zza(zzlf.MODEL_DOWNLOAD);
        zzpiVar.zzc(zzi(zzptVar.zze(), zzj()));
        zzpiVar.zzb(zzqd.zza(bVar, this.zzf, zzptVar));
        this.zze.zza(zzpiVar);
    }

    public final void zzd(zzpi zzpiVar, zzlf zzlfVar) {
        g.d().execute(new zzpp(this, zzpiVar, zzlfVar, zzj()));
    }

    public final void zze(zzpi zzpiVar, b bVar, boolean z10, int i10) {
        zzps zzh = zzpt.zzh();
        zzh.zzf(false);
        zzh.zzd(bVar.c());
        zzh.zza(zzlk.FAILED);
        zzh.zzb(zzle.DOWNLOAD_FAILED);
        zzh.zzc(i10);
        zzg(zzpiVar, bVar, zzh.zzh());
    }

    public final void zzf(zzpi zzpiVar, b bVar, zzle zzleVar, boolean z10, ModelType modelType, zzlk zzlkVar) {
        zzps zzh = zzpt.zzh();
        zzh.zzf(z10);
        zzh.zzd(modelType);
        zzh.zzb(zzleVar);
        zzh.zza(zzlkVar);
        zzg(zzpiVar, bVar, zzh.zzh());
    }

    public final void zzg(zzpi zzpiVar, b bVar, zzpt zzptVar) {
        g.d().execute(new zzpq(this, zzpiVar, zzptVar, bVar));
    }
}
