package com.google.android.gms.internal.mlkit_common;

import android.content.Context;
import androidx.core.content.k;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes3.dex */
final class zze extends zzs {
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.mlkit_common.zzs
    public final int zza(Context context, zzr zzrVar, boolean z10) {
        if (zzrVar.zza.getAuthority().lastIndexOf(64) >= 0 && k.b(context, "android.permission.INTERACT_ACROSS_USERS") == 0) {
            return 2;
        }
        return 3;
    }
}
