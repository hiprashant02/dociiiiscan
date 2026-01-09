package com.google.android.gms.location;

import android.location.Location;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.tasks.TaskCompletionSource;
/* compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* loaded from: classes3.dex */
final /* synthetic */ class zzai implements RemoteCall {
    private final Location zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzai(Location location) {
        this.zza = location;
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final void accept(Object obj, Object obj2) {
        ((com.google.android.gms.internal.location.zzaz) obj).zzJ(this.zza);
        ((TaskCompletionSource) obj2).setResult(null);
    }
}
