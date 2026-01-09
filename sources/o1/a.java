package o1;

import android.content.Context;
import androidx.privacysandbox.ads.adservices.topics.d;
import bk.e;
import ck.c;
import jk.p;
import kotlin.coroutines.jvm.internal.f;
import kotlin.coroutines.jvm.internal.l;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import sk.g;
import sk.g0;
import sk.h0;
import sk.u0;
import xj.e0;
import xj.q;
/* compiled from: TopicsManagerFutures.kt */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final b f49319a = new b(null);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TopicsManagerFutures.kt */
    /* renamed from: o1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0645a extends a {

        /* renamed from: b  reason: collision with root package name */
        private final d f49320b;

        /* compiled from: TopicsManagerFutures.kt */
        @f(c = "androidx.privacysandbox.ads.adservices.java.topics.TopicsManagerFutures$Api33Ext4JavaImpl$getTopicsAsync$1", f = "TopicsManagerFutures.kt", l = {56}, m = "invokeSuspend")
        /* renamed from: o1.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        static final class C0646a extends l implements p<g0, e<? super androidx.privacysandbox.ads.adservices.topics.b>, Object> {

            /* renamed from: f  reason: collision with root package name */
            int f49321f;

            /* renamed from: h  reason: collision with root package name */
            final /* synthetic */ androidx.privacysandbox.ads.adservices.topics.a f49323h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0646a(androidx.privacysandbox.ads.adservices.topics.a aVar, e<? super C0646a> eVar) {
                super(2, eVar);
                this.f49323h = aVar;
            }

            @Override // jk.p
            /* renamed from: b */
            public final Object invoke(g0 g0Var, e<? super androidx.privacysandbox.ads.adservices.topics.b> eVar) {
                return ((C0646a) create(g0Var, eVar)).invokeSuspend(e0.f54843a);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final e<e0> create(Object obj, e<?> eVar) {
                return new C0646a(this.f49323h, eVar);
            }

            @Override // kotlin.coroutines.jvm.internal.a
            public final Object invokeSuspend(Object obj) {
                Object f10;
                f10 = c.f();
                int i10 = this.f49321f;
                if (i10 != 0) {
                    if (i10 == 1) {
                        q.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    q.b(obj);
                    d dVar = C0645a.this.f49320b;
                    androidx.privacysandbox.ads.adservices.topics.a aVar = this.f49323h;
                    this.f49321f = 1;
                    obj = dVar.a(aVar, this);
                    if (obj == f10) {
                        return f10;
                    }
                }
                return obj;
            }
        }

        public C0645a(d mTopicsManager) {
            r.g(mTopicsManager, "mTopicsManager");
            this.f49320b = mTopicsManager;
        }

        @Override // o1.a
        public com.google.common.util.concurrent.f<androidx.privacysandbox.ads.adservices.topics.b> b(androidx.privacysandbox.ads.adservices.topics.a request) {
            r.g(request, "request");
            return m1.b.c(g.b(h0.a(u0.c()), null, null, new C0646a(request, null), 3, null), null, 1, null);
        }
    }

    /* compiled from: TopicsManagerFutures.kt */
    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(j jVar) {
            this();
        }

        public final a a(Context context) {
            r.g(context, "context");
            d a10 = d.f5990a.a(context);
            if (a10 != null) {
                return new C0645a(a10);
            }
            return null;
        }
    }

    public static final a a(Context context) {
        return f49319a.a(context);
    }

    public abstract com.google.common.util.concurrent.f<androidx.privacysandbox.ads.adservices.topics.b> b(androidx.privacysandbox.ads.adservices.topics.a aVar);
}
