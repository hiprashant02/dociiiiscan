package qb;

import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.atomic.AtomicInteger;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes3.dex */
public final class t extends q {

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ TaskCompletionSource f51044b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ q f51045c;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ a0 f51046d;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(a0 a0Var, TaskCompletionSource taskCompletionSource, TaskCompletionSource taskCompletionSource2, q qVar) {
        super(taskCompletionSource);
        this.f51046d = a0Var;
        this.f51044b = taskCompletionSource2;
        this.f51045c = qVar;
    }

    @Override // qb.q
    public final void a() {
        Object obj;
        AtomicInteger atomicInteger;
        p pVar;
        obj = this.f51046d.f51016f;
        synchronized (obj) {
            a0.n(this.f51046d, this.f51044b);
            atomicInteger = this.f51046d.f51021k;
            if (atomicInteger.getAndIncrement() > 0) {
                pVar = this.f51046d.f51012b;
                pVar.c("Already connected to the service.", new Object[0]);
            }
            a0.p(this.f51046d, this.f51045c);
        }
    }
}
