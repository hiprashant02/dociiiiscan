package qb;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.IInterface;
import java.util.concurrent.atomic.AtomicInteger;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* loaded from: classes3.dex */
public final class u extends q {

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ a0 f51047b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public u(a0 a0Var) {
        this.f51047b = a0Var;
    }

    @Override // qb.q
    public final void a() {
        Object obj;
        AtomicInteger atomicInteger;
        IInterface iInterface;
        p pVar;
        Context context;
        ServiceConnection serviceConnection;
        AtomicInteger atomicInteger2;
        p pVar2;
        obj = this.f51047b.f51016f;
        synchronized (obj) {
            atomicInteger = this.f51047b.f51021k;
            if (atomicInteger.get() > 0) {
                atomicInteger2 = this.f51047b.f51021k;
                if (atomicInteger2.decrementAndGet() > 0) {
                    pVar2 = this.f51047b.f51012b;
                    pVar2.c("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
            }
            a0 a0Var = this.f51047b;
            iInterface = a0Var.f51023m;
            if (iInterface != null) {
                pVar = a0Var.f51012b;
                pVar.c("Unbind from service.", new Object[0]);
                a0 a0Var2 = this.f51047b;
                context = a0Var2.f51011a;
                serviceConnection = a0Var2.f51022l;
                context.unbindService(serviceConnection);
                this.f51047b.f51017g = false;
                this.f51047b.f51023m = null;
                this.f51047b.f51022l = null;
            }
            this.f51047b.w();
        }
    }
}
