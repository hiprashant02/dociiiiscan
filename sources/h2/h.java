package h2;

import android.content.Context;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.jvm.internal.r;
import xj.e0;
import yj.z;
/* compiled from: ConstraintTracker.kt */
/* loaded from: classes.dex */
public abstract class h<T> {

    /* renamed from: a */
    private final k2.b f44116a;

    /* renamed from: b */
    private final Context f44117b;

    /* renamed from: c */
    private final Object f44118c;

    /* renamed from: d */
    private final LinkedHashSet<f2.a<T>> f44119d;

    /* renamed from: e */
    private T f44120e;

    public h(Context context, k2.b taskExecutor) {
        r.g(context, "context");
        r.g(taskExecutor, "taskExecutor");
        this.f44116a = taskExecutor;
        Context applicationContext = context.getApplicationContext();
        r.f(applicationContext, "context.applicationContext");
        this.f44117b = applicationContext;
        this.f44118c = new Object();
        this.f44119d = new LinkedHashSet<>();
    }

    public static final void b(List listenersList, h this$0) {
        r.g(listenersList, "$listenersList");
        r.g(this$0, "this$0");
        Iterator<T> it2 = listenersList.iterator();
        while (it2.hasNext()) {
            ((f2.a) it2.next()).a(this$0.f44120e);
        }
    }

    public final void c(f2.a<T> listener) {
        String str;
        r.g(listener, "listener");
        synchronized (this.f44118c) {
            if (this.f44119d.add(listener)) {
                if (this.f44119d.size() == 1) {
                    this.f44120e = e();
                    androidx.work.n e10 = androidx.work.n.e();
                    str = i.f44121a;
                    e10.a(str, getClass().getSimpleName() + ": initial state = " + this.f44120e);
                    h();
                }
                listener.a(this.f44120e);
            }
            e0 e0Var = e0.f54843a;
        }
    }

    public final Context d() {
        return this.f44117b;
    }

    public abstract T e();

    public final void f(f2.a<T> listener) {
        r.g(listener, "listener");
        synchronized (this.f44118c) {
            if (this.f44119d.remove(listener) && this.f44119d.isEmpty()) {
                i();
            }
            e0 e0Var = e0.f54843a;
        }
    }

    public final void g(T t10) {
        List i02;
        synchronized (this.f44118c) {
            T t11 = this.f44120e;
            if (t11 != null && r.b(t11, t10)) {
                return;
            }
            this.f44120e = t10;
            i02 = z.i0(this.f44119d);
            this.f44116a.a().execute(new g(i02, this));
            e0 e0Var = e0.f54843a;
        }
    }

    public abstract void h();

    public abstract void i();
}
