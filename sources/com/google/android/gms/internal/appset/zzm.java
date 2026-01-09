package com.google.android.gms.internal.appset;

import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.tasks.TaskCompletionSource;
/* compiled from: com.google.android.gms:play-services-appset@@16.0.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzm implements RemoteCall {
    public final /* synthetic */ zzp zza;

    public /* synthetic */ zzm(zzp zzpVar) {
        this.zza = zzpVar;
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final void accept(Object obj, Object obj2) {
        ((zzg) ((zzd) obj).getService()).zzc(new com.google.android.gms.appset.zza(null, null), new zzo(this.zza, (TaskCompletionSource) obj2));
    }
}
