package androidx.lifecycle;

import android.os.Handler;
import androidx.lifecycle.Lifecycle;
/* compiled from: ServiceLifecycleDispatcher.kt */
/* loaded from: classes.dex */
public class h0 {

    /* renamed from: a  reason: collision with root package name */
    private final n f5735a;

    /* renamed from: b  reason: collision with root package name */
    private final Handler f5736b;

    /* renamed from: c  reason: collision with root package name */
    private a f5737c;

    /* compiled from: ServiceLifecycleDispatcher.kt */
    /* loaded from: classes.dex */
    public static final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        private final n f5738a;

        /* renamed from: b  reason: collision with root package name */
        private final Lifecycle.Event f5739b;

        /* renamed from: c  reason: collision with root package name */
        private boolean f5740c;

        public a(n registry, Lifecycle.Event event) {
            kotlin.jvm.internal.r.g(registry, "registry");
            kotlin.jvm.internal.r.g(event, "event");
            this.f5738a = registry;
            this.f5739b = event;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.f5740c) {
                this.f5738a.i(this.f5739b);
                this.f5740c = true;
            }
        }
    }

    public h0(l provider) {
        kotlin.jvm.internal.r.g(provider, "provider");
        this.f5735a = new n(provider);
        this.f5736b = new Handler();
    }

    private final void f(Lifecycle.Event event) {
        a aVar = this.f5737c;
        if (aVar != null) {
            aVar.run();
        }
        a aVar2 = new a(this.f5735a, event);
        this.f5737c = aVar2;
        Handler handler = this.f5736b;
        kotlin.jvm.internal.r.d(aVar2);
        handler.postAtFrontOfQueue(aVar2);
    }

    public Lifecycle a() {
        return this.f5735a;
    }

    public void b() {
        f(Lifecycle.Event.ON_START);
    }

    public void c() {
        f(Lifecycle.Event.ON_CREATE);
    }

    public void d() {
        f(Lifecycle.Event.ON_STOP);
        f(Lifecycle.Event.ON_DESTROY);
    }

    public void e() {
        f(Lifecycle.Event.ON_START);
    }
}
