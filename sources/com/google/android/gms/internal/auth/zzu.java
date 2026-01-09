package com.google.android.gms.internal.auth;

import com.google.android.gms.auth.AccountChangeEventsRequest;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.tasks.TaskCompletionSource;
/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzu implements RemoteCall {
    public final /* synthetic */ zzab zza;
    public final /* synthetic */ AccountChangeEventsRequest zzb;

    public /* synthetic */ zzu(zzab zzabVar, AccountChangeEventsRequest accountChangeEventsRequest) {
        this.zza = zzabVar;
        this.zzb = accountChangeEventsRequest;
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final void accept(Object obj, Object obj2) {
        zzab zzabVar = this.zza;
        AccountChangeEventsRequest accountChangeEventsRequest = this.zzb;
        ((zzp) ((zzi) obj).getService()).zze(new zzz(zzabVar, (TaskCompletionSource) obj2), accountChangeEventsRequest);
    }
}
