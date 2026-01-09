package com.google.android.gms.internal.consent_sdk;

import java.util.concurrent.Executor;
/* compiled from: com.google.android.ump:user-messaging-platform@@3.2.0 */
/* loaded from: classes3.dex */
public final class zze {
    private final Executor zza;

    /* JADX INFO: Access modifiers changed from: package-private */
    public zze(Executor executor) {
        this.zza = executor;
    }

    public final Executor zza() {
        return this.zza;
    }

    public final void zzb(String str, String str2, zzd... zzdVarArr) {
        this.zza.execute(new zzc(str, str2, zzdVarArr));
    }
}
