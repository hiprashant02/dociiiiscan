package com.google.android.gms.measurement.internal;

import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@21.1.1 */
/* loaded from: classes3.dex */
public final class zzfn implements com.google.android.gms.internal.measurement.zzr {
    final /* synthetic */ zzfp zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzfn(zzfp zzfpVar) {
        this.zza = zzfpVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzr
    public final void zza(int i10, String str, List list, boolean z10, boolean z11) {
        zzem zzc;
        int i11 = i10 - 1;
        if (i11 != 0) {
            if (i11 != 1) {
                if (i11 != 3) {
                    if (i11 != 4) {
                        zzc = this.zza.zzs.zzay().zzi();
                    } else if (z10) {
                        zzc = this.zza.zzs.zzay().zzm();
                    } else if (!z11) {
                        zzc = this.zza.zzs.zzay().zzl();
                    } else {
                        zzc = this.zza.zzs.zzay().zzk();
                    }
                } else {
                    zzc = this.zza.zzs.zzay().zzj();
                }
            } else if (z10) {
                zzc = this.zza.zzs.zzay().zzh();
            } else if (!z11) {
                zzc = this.zza.zzs.zzay().zze();
            } else {
                zzc = this.zza.zzs.zzay().zzd();
            }
        } else {
            zzc = this.zza.zzs.zzay().zzc();
        }
        int size = list.size();
        if (size != 1) {
            if (size != 2) {
                if (size != 3) {
                    zzc.zza(str);
                    return;
                } else {
                    zzc.zzd(str, list.get(0), list.get(1), list.get(2));
                    return;
                }
            }
            zzc.zzc(str, list.get(0), list.get(1));
            return;
        }
        zzc.zzb(str, list.get(0));
    }
}
