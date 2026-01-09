package com.google.android.gms.internal.p000authapiphone;

import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.tasks.TaskCompletionSource;
/* compiled from: com.google.android.gms:play-services-auth-api-phone@@17.5.1 */
/* renamed from: com.google.android.gms.internal.auth-api-phone.zzy  reason: invalid package */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzy implements RemoteCall {
    public final /* synthetic */ zzab zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzy(zzab zzabVar, String str) {
        this.zza = zzabVar;
        this.zzb = str;
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final void accept(Object obj, Object obj2) {
        zzab zzabVar = this.zza;
        ((zzh) ((zzw) obj).getService()).zzh(this.zzb, new zzaa(zzabVar, (TaskCompletionSource) obj2));
    }
}
