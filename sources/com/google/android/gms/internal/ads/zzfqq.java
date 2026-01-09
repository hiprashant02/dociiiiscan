package com.google.android.gms.internal.ads;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
/* compiled from: com.google.android.gms:play-services-ads@@24.2.0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class zzfqq implements OnCompleteListener {
    public final /* synthetic */ zzfqr zza;

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        zzfqr zzfqrVar = this.zza;
        if (task.isCanceled()) {
            zzfqrVar.cancel(false);
        } else if (task.isSuccessful()) {
            zzfqrVar.zzc(task.getResult());
        } else {
            Exception exception = task.getException();
            if (exception != null) {
                zzfqrVar.zzd(exception);
                return;
            }
            throw new IllegalStateException();
        }
    }
}
