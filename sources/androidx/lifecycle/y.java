package androidx.lifecycle;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.z;
/* compiled from: ProcessLifecycleOwner.kt */
/* loaded from: classes.dex */
public final class y implements l {

    /* renamed from: i  reason: collision with root package name */
    public static final b f5780i = new b(null);

    /* renamed from: j  reason: collision with root package name */
    private static final y f5781j = new y();

    /* renamed from: a  reason: collision with root package name */
    private int f5782a;

    /* renamed from: b  reason: collision with root package name */
    private int f5783b;

    /* renamed from: e  reason: collision with root package name */
    private Handler f5786e;

    /* renamed from: c  reason: collision with root package name */
    private boolean f5784c = true;

    /* renamed from: d  reason: collision with root package name */
    private boolean f5785d = true;

    /* renamed from: f  reason: collision with root package name */
    private final n f5787f = new n(this);

    /* renamed from: g  reason: collision with root package name */
    private final Runnable f5788g = new Runnable() { // from class: androidx.lifecycle.w
        @Override // java.lang.Runnable
        public final void run() {
            y.i(y.this);
        }
    };

    /* renamed from: h  reason: collision with root package name */
    private final z.a f5789h = new d();

    /* compiled from: ProcessLifecycleOwner.kt */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f5790a = new a();

        private a() {
        }

        public static final void a(Activity activity, Application.ActivityLifecycleCallbacks callback) {
            kotlin.jvm.internal.r.g(activity, "activity");
            kotlin.jvm.internal.r.g(callback, "callback");
            activity.registerActivityLifecycleCallbacks(callback);
        }
    }

    /* compiled from: ProcessLifecycleOwner.kt */
    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final l a() {
            return y.f5781j;
        }

        public final void b(Context context) {
            kotlin.jvm.internal.r.g(context, "context");
            y.f5781j.h(context);
        }
    }

    /* compiled from: ProcessLifecycleOwner.kt */
    /* loaded from: classes.dex */
    public static final class c extends androidx.lifecycle.d {

        /* compiled from: ProcessLifecycleOwner.kt */
        /* loaded from: classes.dex */
        public static final class a extends androidx.lifecycle.d {
            final /* synthetic */ y this$0;

            a(y yVar) {
                this.this$0 = yVar;
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostResumed(Activity activity) {
                kotlin.jvm.internal.r.g(activity, "activity");
                this.this$0.e();
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public void onActivityPostStarted(Activity activity) {
                kotlin.jvm.internal.r.g(activity, "activity");
                this.this$0.f();
            }
        }

        c() {
        }

        @Override // androidx.lifecycle.d, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            kotlin.jvm.internal.r.g(activity, "activity");
            if (Build.VERSION.SDK_INT < 29) {
                z.f5792b.b(activity).f(y.this.f5789h);
            }
        }

        @Override // androidx.lifecycle.d, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            kotlin.jvm.internal.r.g(activity, "activity");
            y.this.d();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            kotlin.jvm.internal.r.g(activity, "activity");
            a.a(activity, new a(y.this));
        }

        @Override // androidx.lifecycle.d, android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            kotlin.jvm.internal.r.g(activity, "activity");
            y.this.g();
        }
    }

    private y() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(y this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        this$0.j();
        this$0.k();
    }

    public final void d() {
        int i10 = this.f5783b - 1;
        this.f5783b = i10;
        if (i10 == 0) {
            Handler handler = this.f5786e;
            kotlin.jvm.internal.r.d(handler);
            handler.postDelayed(this.f5788g, 700L);
        }
    }

    public final void e() {
        int i10 = this.f5783b + 1;
        this.f5783b = i10;
        if (i10 == 1) {
            if (this.f5784c) {
                this.f5787f.i(Lifecycle.Event.ON_RESUME);
                this.f5784c = false;
                return;
            }
            Handler handler = this.f5786e;
            kotlin.jvm.internal.r.d(handler);
            handler.removeCallbacks(this.f5788g);
        }
    }

    public final void f() {
        int i10 = this.f5782a + 1;
        this.f5782a = i10;
        if (i10 == 1 && this.f5785d) {
            this.f5787f.i(Lifecycle.Event.ON_START);
            this.f5785d = false;
        }
    }

    public final void g() {
        this.f5782a--;
        k();
    }

    @Override // androidx.lifecycle.l
    public Lifecycle getLifecycle() {
        return this.f5787f;
    }

    public final void h(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        this.f5786e = new Handler();
        this.f5787f.i(Lifecycle.Event.ON_CREATE);
        Context applicationContext = context.getApplicationContext();
        kotlin.jvm.internal.r.e(applicationContext, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext).registerActivityLifecycleCallbacks(new c());
    }

    public final void j() {
        if (this.f5783b == 0) {
            this.f5784c = true;
            this.f5787f.i(Lifecycle.Event.ON_PAUSE);
        }
    }

    public final void k() {
        if (this.f5782a == 0 && this.f5784c) {
            this.f5787f.i(Lifecycle.Event.ON_STOP);
            this.f5785d = true;
        }
    }

    /* compiled from: ProcessLifecycleOwner.kt */
    /* loaded from: classes.dex */
    public static final class d implements z.a {
        d() {
        }

        @Override // androidx.lifecycle.z.a
        public void onResume() {
            y.this.e();
        }

        @Override // androidx.lifecycle.z.a
        public void onStart() {
            y.this.f();
        }

        @Override // androidx.lifecycle.z.a
        public void onCreate() {
        }
    }
}
