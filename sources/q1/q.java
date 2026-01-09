package q1;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import java.util.Arrays;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import q1.j;
import q1.k;
import q1.n;
/* compiled from: MultiInstanceInvalidationClient.kt */
/* loaded from: classes.dex */
public final class q {

    /* renamed from: a */
    private final String f50831a;

    /* renamed from: b */
    private final n f50832b;

    /* renamed from: c */
    private final Executor f50833c;

    /* renamed from: d */
    private final Context f50834d;

    /* renamed from: e */
    private int f50835e;

    /* renamed from: f */
    public n.c f50836f;

    /* renamed from: g */
    private k f50837g;

    /* renamed from: h */
    private final j f50838h;

    /* renamed from: i */
    private final AtomicBoolean f50839i;

    /* renamed from: j */
    private final ServiceConnection f50840j;

    /* renamed from: k */
    private final Runnable f50841k;

    /* renamed from: l */
    private final Runnable f50842l;

    /* compiled from: MultiInstanceInvalidationClient.kt */
    /* loaded from: classes.dex */
    public static final class a extends n.c {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String[] strArr) {
            super(strArr);
            q.this = r1;
        }

        @Override // q1.n.c
        public boolean b() {
            return true;
        }

        @Override // q1.n.c
        public void c(Set<String> tables) {
            kotlin.jvm.internal.r.g(tables, "tables");
            if (q.this.j().get()) {
                return;
            }
            try {
                k h10 = q.this.h();
                if (h10 != null) {
                    int c10 = q.this.c();
                    Object[] array = tables.toArray(new String[0]);
                    kotlin.jvm.internal.r.e(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                    h10.u(c10, (String[]) array);
                }
            } catch (RemoteException e10) {
                Log.w("ROOM", "Cannot broadcast invalidation", e10);
            }
        }
    }

    /* compiled from: MultiInstanceInvalidationClient.kt */
    /* loaded from: classes.dex */
    public static final class b extends j.a {
        b() {
            q.this = r1;
        }

        public static final void V(q this$0, String[] tables) {
            kotlin.jvm.internal.r.g(this$0, "this$0");
            kotlin.jvm.internal.r.g(tables, "$tables");
            this$0.e().l((String[]) Arrays.copyOf(tables, tables.length));
        }

        @Override // q1.j
        public void i(String[] tables) {
            kotlin.jvm.internal.r.g(tables, "tables");
            q.this.d().execute(new r(q.this, tables));
        }
    }

    /* compiled from: MultiInstanceInvalidationClient.kt */
    /* loaded from: classes.dex */
    public static final class c implements ServiceConnection {
        c() {
            q.this = r1;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName name, IBinder service) {
            kotlin.jvm.internal.r.g(name, "name");
            kotlin.jvm.internal.r.g(service, "service");
            q.this.m(k.a.T(service));
            q.this.d().execute(q.this.i());
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName name) {
            kotlin.jvm.internal.r.g(name, "name");
            q.this.d().execute(q.this.g());
            q.this.m(null);
        }
    }

    public q(Context context, String name, Intent serviceIntent, n invalidationTracker, Executor executor) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(name, "name");
        kotlin.jvm.internal.r.g(serviceIntent, "serviceIntent");
        kotlin.jvm.internal.r.g(invalidationTracker, "invalidationTracker");
        kotlin.jvm.internal.r.g(executor, "executor");
        this.f50831a = name;
        this.f50832b = invalidationTracker;
        this.f50833c = executor;
        Context applicationContext = context.getApplicationContext();
        this.f50834d = applicationContext;
        this.f50838h = new b();
        this.f50839i = new AtomicBoolean(false);
        c cVar = new c();
        this.f50840j = cVar;
        this.f50841k = new o(this);
        this.f50842l = new p(this);
        Object[] array = invalidationTracker.j().keySet().toArray(new String[0]);
        kotlin.jvm.internal.r.e(array, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        l(new a((String[]) array));
        applicationContext.bindService(serviceIntent, cVar, 1);
    }

    public static final void k(q this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.f50832b.o(this$0.f());
    }

    public static final void n(q this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        try {
            k kVar = this$0.f50837g;
            if (kVar != null) {
                this$0.f50835e = kVar.t(this$0.f50838h, this$0.f50831a);
                this$0.f50832b.b(this$0.f());
            }
        } catch (RemoteException e10) {
            Log.w("ROOM", "Cannot register multi-instance invalidation callback", e10);
        }
    }

    public final int c() {
        return this.f50835e;
    }

    public final Executor d() {
        return this.f50833c;
    }

    public final n e() {
        return this.f50832b;
    }

    public final n.c f() {
        n.c cVar = this.f50836f;
        if (cVar != null) {
            return cVar;
        }
        kotlin.jvm.internal.r.x("observer");
        return null;
    }

    public final Runnable g() {
        return this.f50842l;
    }

    public final k h() {
        return this.f50837g;
    }

    public final Runnable i() {
        return this.f50841k;
    }

    public final AtomicBoolean j() {
        return this.f50839i;
    }

    public final void l(n.c cVar) {
        kotlin.jvm.internal.r.g(cVar, "<set-?>");
        this.f50836f = cVar;
    }

    public final void m(k kVar) {
        this.f50837g = kVar;
    }
}
