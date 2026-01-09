package com.google.android.gms.internal.p000authapiphone;

import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.tasks.TaskCompletionSource;
/* compiled from: com.google.android.gms:play-services-auth-api-phone@@17.5.1 */
/* renamed from: com.google.android.gms.internal.auth-api-phone.zzm  reason: invalid package */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzm implements RemoteCall {
    public final /* synthetic */ zzr zza;
    public final /* synthetic */ String zzb;

    public /* synthetic */ zzm(zzr zzrVar, String str) {
        this.zza = zzrVar;
        this.zzb = str;
    }

    @Override // com.google.android.gms.common.api.internal.RemoteCall
    public final void accept(Object obj, Object obj2) {
        zzr zzrVar = this.zza;
        ((zzh) ((zzw) obj).getService()).zzd(this.zzb, new zzq(zzrVar, (TaskCompletionSource) obj2));
    }
}
