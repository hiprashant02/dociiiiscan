package com.google.android.gms.fido.fido2;

import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.tasks.TaskCompletionSource;
/* compiled from: com.google.android.gms:play-services-fido@@20.0.1 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zzb implements RemoteCall {
    public final /* synthetic */ Fido2ApiClient zza;

    public /* synthetic */ zzb(Fido2ApiClient fido2ApiClient) {
        this.zza = fido2ApiClient;
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final void accept(Object obj, Object obj2) {
        ((com.google.android.gms.internal.fido.zzs) ((com.google.android.gms.internal.fido.zzp) obj).getService()).zze(new zzj(this.zza, (TaskCompletionSource) obj2));
    }
}
