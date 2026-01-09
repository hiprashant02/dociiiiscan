package com.google.android.gms.internal.ads;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzddz implements Runnable {
    public final /* synthetic */ zzcel zza;

    public /* synthetic */ zzddz(zzcel zzcelVar) {
        this.zza = zzcelVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.destroy();
    }
}
