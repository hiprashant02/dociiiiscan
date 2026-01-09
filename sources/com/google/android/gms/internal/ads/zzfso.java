package com.google.android.gms.internal.ads;

import android.os.IBinder;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzfso implements IBinder.DeathRecipient {
    public final /* synthetic */ zzfsw zza;

    public /* synthetic */ zzfso(zzfsw zzfswVar) {
        this.zza = zzfswVar;
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        zzfsw.zzh(this.zza);
    }
}
