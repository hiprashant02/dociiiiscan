package s2;

import com.google.android.gms.internal.play_billing.zzb;
import java.util.concurrent.Future;
/* compiled from: com.android.billingclient:billing@@7.0.0 */
/* loaded from: classes.dex */
public final /* synthetic */ class l0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Future f52195a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Runnable f52196b;

    public /* synthetic */ l0(Future future, Runnable runnable) {
        this.f52195a = future;
        this.f52196b = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Future future = this.f52195a;
        if (!future.isDone() && !future.isCancelled()) {
            Runnable runnable = this.f52196b;
            future.cancel(true);
            zzb.zzk("BillingClient", "Async task is taking too long, cancel it!");
            if (runnable != null) {
                runnable.run();
            }
        }
    }
}
