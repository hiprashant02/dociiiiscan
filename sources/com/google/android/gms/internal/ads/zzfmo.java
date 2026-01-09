package com.google.android.gms.internal.ads;

import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzfmo implements Continuation {
    public final /* synthetic */ zzarf zza;
    public final /* synthetic */ int zzb;

    public /* synthetic */ zzfmo(zzarf zzarfVar, int i10) {
        this.zza = zzarfVar;
        this.zzb = i10;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        int i10 = zzfmr.zza;
        if (task.isSuccessful()) {
            int i11 = this.zzb;
            zzfop zza = ((zzfor) task.getResult()).zza(((zzarj) this.zza.zzbr()).zzaV());
            zza.zza(i11);
            zza.zzc();
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }
}
