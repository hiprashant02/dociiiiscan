package com.google.android.gms.internal.ads;

import java.util.concurrent.Executor;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzdjr implements zzcvw {
    private final zzdhq zza;
    private final zzdhv zzb;
    private final Executor zzc;
    private final Executor zzd;

    public zzdjr(zzdhq zzdhqVar, zzdhv zzdhvVar, Executor executor, Executor executor2) {
        this.zza = zzdhqVar;
        this.zzb = zzdhvVar;
        this.zzc = executor;
        this.zzd = executor2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzb(zzcel zzcelVar) {
        this.zzc.execute(new zzdjp(zzcelVar));
    }

    @Override // com.google.android.gms.internal.ads.zzcvw
    public final void zzs() {
        if (this.zzb.zzd()) {
            zzdhq zzdhqVar = this.zza;
            zzeca zzu = zzdhqVar.zzu();
            if (zzu == null && zzdhqVar.zzw() != null && ((Boolean) com.google.android.gms.ads.internal.client.zzbd.zzc().zzb(zzbci.zzft)).booleanValue()) {
                com.google.common.util.concurrent.f zzw = zzdhqVar.zzw();
                zzbzp zzp = zzdhqVar.zzp();
                if (zzw != null && zzp != null) {
                    zzgbs.zzr(zzgbs.zzl(zzw, zzp), new zzdjq(this), this.zzd);
                }
            } else if (zzu != null) {
                zzcel zzr = zzdhqVar.zzr();
                zzcel zzs = zzdhqVar.zzs();
                if (zzr == null) {
                    if (zzs == null) {
                        zzr = null;
                    } else {
                        zzr = zzs;
                    }
                }
                if (zzr != null) {
                    zzb(zzr);
                }
            }
        }
    }
}
