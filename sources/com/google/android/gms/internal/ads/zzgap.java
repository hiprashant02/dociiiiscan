package com.google.android.gms.internal.ads;

import com.ironsource.b9;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public abstract class zzgap extends zzgbi implements Runnable {
    public static final /* synthetic */ int zzc = 0;
    com.google.common.util.concurrent.f zza;
    Object zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzgap(com.google.common.util.concurrent.f fVar, Object obj) {
        fVar.getClass();
        this.zza = fVar;
        this.zzb = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z10;
        com.google.common.util.concurrent.f fVar = this.zza;
        Object obj = this.zzb;
        boolean isCancelled = isCancelled();
        boolean z11 = true;
        if (fVar == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z12 = isCancelled | z10;
        if (obj != null) {
            z11 = false;
        }
        if (z12 | z11) {
            return;
        }
        this.zza = null;
        if (!fVar.isCancelled()) {
            try {
                try {
                    Object zze = zze(obj, zzgbs.zzp(fVar));
                    this.zzb = null;
                    zzf(zze);
                    return;
                } catch (Throwable th2) {
                    try {
                        zzgcl.zza(th2);
                        zzd(th2);
                        return;
                    } finally {
                        this.zzb = null;
                    }
                }
            } catch (Error e10) {
                zzd(e10);
                return;
            } catch (CancellationException unused) {
                cancel(false);
                return;
            } catch (ExecutionException e11) {
                zzd(e11.getCause());
                return;
            } catch (Exception e12) {
                zzd(e12);
                return;
            }
        }
        zzn(fVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.ads.zzgag
    public final String zza() {
        String str;
        com.google.common.util.concurrent.f fVar = this.zza;
        Object obj = this.zzb;
        String zza = super.zza();
        if (fVar != null) {
            str = "inputFuture=[" + fVar.toString() + "], ";
        } else {
            str = "";
        }
        if (obj != null) {
            return str + "function=[" + obj.toString() + b9.i.f23668e;
        } else if (zza != null) {
            return str.concat(zza);
        } else {
            return null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgag
    protected final void zzb() {
        zzl(this.zza);
        this.zza = null;
        this.zzb = null;
    }

    abstract Object zze(Object obj, Object obj2);

    abstract void zzf(Object obj);
}
