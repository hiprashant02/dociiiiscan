package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzgag;
import com.ironsource.b9;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
final class zzgci extends zzgag.zzf implements Runnable {
    private final Runnable zza;

    public zzgci(Runnable runnable) {
        runnable.getClass();
        this.zza = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zza.run();
        } catch (Throwable th2) {
            zzd(th2);
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.ads.zzgag
    public final String zza() {
        String obj = this.zza.toString();
        return "task=[" + obj + b9.i.f23668e;
    }
}
