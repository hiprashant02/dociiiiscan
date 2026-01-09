package com.google.android.gms.location;

import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.tasks.TaskCompletionSource;
/* compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* loaded from: classes3.dex */
final /* synthetic */ class zzah implements RemoteCall {
    private final boolean zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zzah(boolean z10) {
        this.zza = z10;
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final void accept(Object obj, Object obj2) {
        ((com.google.android.gms.internal.location.zzaz) obj).zzI(this.zza);
        ((TaskCompletionSource) obj2).setResult(null);
    }
}
