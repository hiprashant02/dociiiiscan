package com.google.android.gms.internal.ads;

import java.util.Set;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzddx extends zzdat {
    private boolean zzb;

    /* JADX INFO: Access modifiers changed from: protected */
    public zzddx(Set set) {
        super(set);
    }

    public final void zza() {
        zzq(new zzddu());
    }

    public final void zzb() {
        zzq(new zzddt());
    }

    public final synchronized void zzc() {
        if (!this.zzb) {
            zzq(new zzddv());
            this.zzb = true;
        }
        zzq(new zzddw());
    }

    public final synchronized void zzd() {
        zzq(new zzddv());
        this.zzb = true;
    }
}
