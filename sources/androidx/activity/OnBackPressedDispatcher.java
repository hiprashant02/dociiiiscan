package androidx.activity;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.Lifecycle;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Objects;
/* loaded from: classes.dex */
public final class OnBackPressedDispatcher {

    /* renamed from: a  reason: collision with root package name */
    private final Runnable f665a;

    /* renamed from: c  reason: collision with root package name */
    private androidx.core.util.a<Boolean> f667c;

    /* renamed from: d  reason: collision with root package name */
    private OnBackInvokedCallback f668d;

    /* renamed from: e  reason: collision with root package name */
    private OnBackInvokedDispatcher f669e;

    /* renamed from: b  reason: collision with root package name */
    final ArrayDeque<h> f666b = new ArrayDeque<>();

    /* renamed from: f  reason: collision with root package name */
    private boolean f670f = false;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class LifecycleOnBackPressedCancellable implements androidx.lifecycle.i, androidx.activity.a {

        /* renamed from: a  reason: collision with root package name */
        private final Lifecycle f671a;

        /* renamed from: b  reason: collision with root package name */
        private final h f672b;

        /* renamed from: c  reason: collision with root package name */
        private androidx.activity.a f673c;

        LifecycleOnBackPressedCancellable(Lifecycle lifecycle, h hVar) {
            this.f671a = lifecycle;
            this.f672b = hVar;
            lifecycle.a(this);
        }

        @Override // androidx.activity.a
        public void cancel() {
            this.f671a.d(this);
            this.f672b.removeCancellable(this);
            androidx.activity.a aVar = this.f673c;
            if (aVar != null) {
                aVar.cancel();
                this.f673c = null;
            }
        }

        @Override // androidx.lifecycle.i
        public void onStateChanged(androidx.lifecycle.l lVar, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_START) {
                this.f673c = OnBackPressedDispatcher.this.c(this.f672b);
            } else if (event == Lifecycle.Event.ON_STOP) {
                androidx.activity.a aVar = this.f673c;
                if (aVar != null) {
                    aVar.cancel();
                }
            } else if (event == Lifecycle.Event.ON_DESTROY) {
                cancel();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class a {
        static OnBackInvokedCallback a(Runnable runnable) {
            Objects.requireNonNull(runnable);
            return new o(runnable);
        }

        static void b(Object obj, int i10, Object obj2) {
            k.a(obj).registerOnBackInvokedCallback(i10, l.a(obj2));
        }

        static void c(Object obj, Object obj2) {
            k.a(obj).unregisterOnBackInvokedCallback(l.a(obj2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public class b implements androidx.activity.a {

        /* renamed from: a  reason: collision with root package name */
        private final h f675a;

        b(h hVar) {
            this.f675a = hVar;
        }

        @Override // androidx.activity.a
        public void cancel() {
            OnBackPressedDispatcher.this.f666b.remove(this.f675a);
            this.f675a.removeCancellable(this);
            if (androidx.core.os.a.c()) {
                this.f675a.setIsEnabledConsumer(null);
                OnBackPressedDispatcher.this.h();
            }
        }
    }

    public OnBackPressedDispatcher(Runnable runnable) {
        this.f665a = runnable;
        if (androidx.core.os.a.c()) {
            this.f667c = new androidx.core.util.a() { // from class: androidx.activity.i
                @Override // androidx.core.util.a
                public final void accept(Object obj) {
                    OnBackPressedDispatcher.this.e((Boolean) obj);
                }
            };
            this.f668d = a.a(new Runnable() { // from class: androidx.activity.j
                @Override // java.lang.Runnable
                public final void run() {
                    OnBackPressedDispatcher.this.f();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(Boolean bool) {
        if (androidx.core.os.a.c()) {
            h();
        }
    }

    public void b(androidx.lifecycle.l lVar, h hVar) {
        Lifecycle lifecycle = lVar.getLifecycle();
        if (lifecycle.b() == Lifecycle.State.DESTROYED) {
            return;
        }
        hVar.addCancellable(new LifecycleOnBackPressedCancellable(lifecycle, hVar));
        if (androidx.core.os.a.c()) {
            h();
            hVar.setIsEnabledConsumer(this.f667c);
        }
    }

    androidx.activity.a c(h hVar) {
        this.f666b.add(hVar);
        b bVar = new b(hVar);
        hVar.addCancellable(bVar);
        if (androidx.core.os.a.c()) {
            h();
            hVar.setIsEnabledConsumer(this.f667c);
        }
        return bVar;
    }

    public boolean d() {
        Iterator<h> descendingIterator = this.f666b.descendingIterator();
        while (descendingIterator.hasNext()) {
            if (descendingIterator.next().isEnabled()) {
                return true;
            }
        }
        return false;
    }

    public void f() {
        Iterator<h> descendingIterator = this.f666b.descendingIterator();
        while (descendingIterator.hasNext()) {
            h next = descendingIterator.next();
            if (next.isEnabled()) {
                next.handleOnBackPressed();
                return;
            }
        }
        Runnable runnable = this.f665a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public void g(OnBackInvokedDispatcher onBackInvokedDispatcher) {
        this.f669e = onBackInvokedDispatcher;
        h();
    }

    void h() {
        boolean d10 = d();
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f669e;
        if (onBackInvokedDispatcher != null) {
            if (d10 && !this.f670f) {
                a.b(onBackInvokedDispatcher, 0, this.f668d);
                this.f670f = true;
            } else if (!d10 && this.f670f) {
                a.c(onBackInvokedDispatcher, this.f668d);
                this.f670f = false;
            }
        }
    }
}
