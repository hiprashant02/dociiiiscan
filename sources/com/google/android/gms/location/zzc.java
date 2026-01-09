package com.google.android.gms.location;

import android.app.PendingIntent;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.tasks.TaskCompletionSource;
/* compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* loaded from: classes3.dex */
final /* synthetic */ class zzc implements RemoteCall {
    private final long zza;
    private final PendingIntent zzb;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzc(long j10, PendingIntent pendingIntent) {
        this.zza = j10;
        this.zzb = pendingIntent;
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final void accept(Object obj, Object obj2) {
        ((com.google.android.gms.internal.location.zzaz) obj).zzq(this.zza, this.zzb);
        ((TaskCompletionSource) obj2).setResult(null);
    }
}
