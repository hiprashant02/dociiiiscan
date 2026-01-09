package n1;

import android.content.Context;
import android.net.Uri;
import android.view.InputEvent;
import com.google.common.util.concurrent.f;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import jk.p;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import p1.c;
import sk.g;
import sk.g0;
import sk.h0;
import sk.u0;
import xj.e0;
import xj.q;
/* compiled from: MeasurementManagerFutures.kt */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final b f49005a = new b(null);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MeasurementManagerFutures.kt */
    /* renamed from: n1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0636a extends a {

        /* renamed from: b  reason: collision with root package name */
        private final p1.c f49006b;

        /* compiled from: MeasurementManagerFutures.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$deleteRegistrationsAsync$1", f = "MeasurementManagerFutures.kt", l = {122}, m = "invokeSuspend")
        /* renamed from: n1.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        static final class C0637a extends l implements p<g0, bk.e<? super e0>, Object> {

            /* renamed from: f  reason: collision with root package name */
            int f49007f;

            C0637a(p1.a aVar, bk.e<? super C0637a> eVar) {
                super(2, eVar);
            }

            @Override // jk.p
            /* renamed from: b */
            public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
                return ((C0637a) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
                return new C0637a(null, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object f10;
                f10 = ck.c.f();
                int i10 = this.f49007f;
                if (i10 != 0) {
                    if (i10 == 1) {
                        q.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    q.b(obj);
                    p1.c cVar = C0636a.this.f49006b;
                    this.f49007f = 1;
                    if (cVar.a(null, this) == f10) {
                        return f10;
                    }
                }
                return e0.f54843a;
            }
        }

        /* compiled from: MeasurementManagerFutures.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$getMeasurementApiStatusAsync$1", f = "MeasurementManagerFutures.kt", l = {169}, m = "invokeSuspend")
        /* renamed from: n1.a$a$b */
        /* loaded from: classes.dex */
        static final class b extends l implements p<g0, bk.e<? super Integer>, Object> {

            /* renamed from: f  reason: collision with root package name */
            int f49009f;

            b(bk.e<? super b> eVar) {
                super(2, eVar);
            }

            @Override // jk.p
            /* renamed from: b */
            public final Object invoke(g0 g0Var, bk.e<? super Integer> eVar) {
                return ((b) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
                return new b(eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object f10;
                f10 = ck.c.f();
                int i10 = this.f49009f;
                if (i10 != 0) {
                    if (i10 == 1) {
                        q.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    q.b(obj);
                    p1.c cVar = C0636a.this.f49006b;
                    this.f49009f = 1;
                    obj = cVar.b(this);
                    if (obj == f10) {
                        return f10;
                    }
                }
                return obj;
            }
        }

        /* compiled from: MeasurementManagerFutures.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerSourceAsync$1", f = "MeasurementManagerFutures.kt", l = {Sdk$SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE}, m = "invokeSuspend")
        /* renamed from: n1.a$a$c */
        /* loaded from: classes.dex */
        static final class c extends l implements p<g0, bk.e<? super e0>, Object> {

            /* renamed from: f  reason: collision with root package name */
            int f49011f;

            /* renamed from: h  reason: collision with root package name */
            final /* synthetic */ Uri f49013h;

            /* renamed from: i  reason: collision with root package name */
            final /* synthetic */ InputEvent f49014i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(Uri uri, InputEvent inputEvent, bk.e<? super c> eVar) {
                super(2, eVar);
                this.f49013h = uri;
                this.f49014i = inputEvent;
            }

            @Override // jk.p
            /* renamed from: b */
            public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
                return ((c) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
                return new c(this.f49013h, this.f49014i, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object f10;
                f10 = ck.c.f();
                int i10 = this.f49011f;
                if (i10 != 0) {
                    if (i10 == 1) {
                        q.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    q.b(obj);
                    p1.c cVar = C0636a.this.f49006b;
                    Uri uri = this.f49013h;
                    InputEvent inputEvent = this.f49014i;
                    this.f49011f = 1;
                    if (cVar.c(uri, inputEvent, this) == f10) {
                        return f10;
                    }
                }
                return e0.f54843a;
            }
        }

        /* compiled from: MeasurementManagerFutures.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerTriggerAsync$1", f = "MeasurementManagerFutures.kt", l = {141}, m = "invokeSuspend")
        /* renamed from: n1.a$a$d */
        /* loaded from: classes.dex */
        static final class d extends l implements p<g0, bk.e<? super e0>, Object> {

            /* renamed from: f  reason: collision with root package name */
            int f49015f;

            /* renamed from: h  reason: collision with root package name */
            final /* synthetic */ Uri f49017h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            d(Uri uri, bk.e<? super d> eVar) {
                super(2, eVar);
                this.f49017h = uri;
            }

            @Override // jk.p
            /* renamed from: b */
            public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
                return ((d) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
                return new d(this.f49017h, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object f10;
                f10 = ck.c.f();
                int i10 = this.f49015f;
                if (i10 != 0) {
                    if (i10 == 1) {
                        q.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    q.b(obj);
                    p1.c cVar = C0636a.this.f49006b;
                    Uri uri = this.f49017h;
                    this.f49015f = 1;
                    if (cVar.d(uri, this) == f10) {
                        return f10;
                    }
                }
                return e0.f54843a;
            }
        }

        /* compiled from: MeasurementManagerFutures.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerWebSourceAsync$1", f = "MeasurementManagerFutures.kt", l = {151}, m = "invokeSuspend")
        /* renamed from: n1.a$a$e */
        /* loaded from: classes.dex */
        static final class e extends l implements p<g0, bk.e<? super e0>, Object> {

            /* renamed from: f  reason: collision with root package name */
            int f49018f;

            e(p1.d dVar, bk.e<? super e> eVar) {
                super(2, eVar);
            }

            @Override // jk.p
            /* renamed from: b */
            public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
                return ((e) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
                return new e(null, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object f10;
                f10 = ck.c.f();
                int i10 = this.f49018f;
                if (i10 != 0) {
                    if (i10 == 1) {
                        q.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    q.b(obj);
                    p1.c cVar = C0636a.this.f49006b;
                    this.f49018f = 1;
                    if (cVar.e(null, this) == f10) {
                        return f10;
                    }
                }
                return e0.f54843a;
            }
        }

        /* compiled from: MeasurementManagerFutures.kt */
        @kotlin.coroutines.jvm.internal.f(c = "androidx.privacysandbox.ads.adservices.java.measurement.MeasurementManagerFutures$Api33Ext5JavaImpl$registerWebTriggerAsync$1", f = "MeasurementManagerFutures.kt", l = {161}, m = "invokeSuspend")
        /* renamed from: n1.a$a$f */
        /* loaded from: classes.dex */
        static final class f extends l implements p<g0, bk.e<? super e0>, Object> {

            /* renamed from: f  reason: collision with root package name */
            int f49020f;

            f(p1.e eVar, bk.e<? super f> eVar2) {
                super(2, eVar2);
            }

            @Override // jk.p
            /* renamed from: b */
            public final Object invoke(g0 g0Var, bk.e<? super e0> eVar) {
                return ((f) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final bk.e<e0> create(Object obj, bk.e<?> eVar) {
                return new f(null, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object f10;
                f10 = ck.c.f();
                int i10 = this.f49020f;
                if (i10 != 0) {
                    if (i10 == 1) {
                        q.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    q.b(obj);
                    p1.c cVar = C0636a.this.f49006b;
                    this.f49020f = 1;
                    if (cVar.f(null, this) == f10) {
                        return f10;
                    }
                }
                return e0.f54843a;
            }
        }

        public C0636a(p1.c mMeasurementManager) {
            r.g(mMeasurementManager, "mMeasurementManager");
            this.f49006b = mMeasurementManager;
        }

        @Override // n1.a
        public com.google.common.util.concurrent.f<Integer> b() {
            return m1.b.c(g.b(h0.a(u0.a()), null, null, new b(null), 3, null), null, 1, null);
        }

        @Override // n1.a
        public com.google.common.util.concurrent.f<e0> c(Uri attributionSource, InputEvent inputEvent) {
            r.g(attributionSource, "attributionSource");
            return m1.b.c(g.b(h0.a(u0.a()), null, null, new c(attributionSource, inputEvent, null), 3, null), null, 1, null);
        }

        public com.google.common.util.concurrent.f<e0> e(p1.a deletionRequest) {
            r.g(deletionRequest, "deletionRequest");
            return m1.b.c(g.b(h0.a(u0.a()), null, null, new C0637a(deletionRequest, null), 3, null), null, 1, null);
        }

        public com.google.common.util.concurrent.f<e0> f(Uri trigger) {
            r.g(trigger, "trigger");
            return m1.b.c(g.b(h0.a(u0.a()), null, null, new d(trigger, null), 3, null), null, 1, null);
        }

        public com.google.common.util.concurrent.f<e0> g(p1.d request) {
            r.g(request, "request");
            return m1.b.c(g.b(h0.a(u0.a()), null, null, new e(request, null), 3, null), null, 1, null);
        }

        public com.google.common.util.concurrent.f<e0> h(p1.e request) {
            r.g(request, "request");
            return m1.b.c(g.b(h0.a(u0.a()), null, null, new f(request, null), 3, null), null, 1, null);
        }
    }

    /* compiled from: MeasurementManagerFutures.kt */
    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(j jVar) {
            this();
        }

        public final a a(Context context) {
            r.g(context, "context");
            c a10 = c.f49978a.a(context);
            if (a10 != null) {
                return new C0636a(a10);
            }
            return null;
        }
    }

    public static final a a(Context context) {
        return f49005a.a(context);
    }

    public abstract f<Integer> b();

    public abstract f<e0> c(Uri uri, InputEvent inputEvent);
}
