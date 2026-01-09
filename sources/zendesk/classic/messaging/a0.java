package zendesk.classic.messaging;

import com.zendesk.logger.Logger;
import java.util.concurrent.atomic.AtomicBoolean;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SingleLiveEvent.java */
/* loaded from: classes5.dex */
public class a0<T> extends androidx.lifecycle.t<T> {

    /* renamed from: l  reason: collision with root package name */
    private final AtomicBoolean f56142l = new AtomicBoolean(false);

    /* compiled from: SingleLiveEvent.java */
    /* loaded from: classes5.dex */
    class a implements androidx.lifecycle.u<T> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ androidx.lifecycle.u f56143a;

        a(androidx.lifecycle.u uVar) {
            this.f56143a = uVar;
        }

        @Override // androidx.lifecycle.u
        public void a(T t10) {
            if (a0.this.f56142l.compareAndSet(true, false)) {
                this.f56143a.a(t10);
            }
        }
    }

    @Override // androidx.lifecycle.LiveData
    public void i(androidx.lifecycle.l lVar, androidx.lifecycle.u<? super T> uVar) {
        if (h()) {
            Logger.k("SingleLiveEvent", "Multiple observers registered but only one will be notified of changes.", new Object[0]);
        }
        super.i(lVar, new a(uVar));
    }

    @Override // androidx.lifecycle.t, androidx.lifecycle.LiveData
    public void o(T t10) {
        this.f56142l.set(true);
        super.o(t10);
    }
}
