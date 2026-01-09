package com.google.android.gms.internal.ads;

import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final class zzfqs {
    public static com.google.common.util.concurrent.f zza(Task task, CancellationTokenSource cancellationTokenSource) {
        zzfqr zzfqrVar = new zzfqr(task, null);
        task.addOnCompleteListener(zzgck.zzc(), new zzfqq(zzfqrVar));
        return zzfqrVar;
    }
}
