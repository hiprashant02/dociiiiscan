package com.ironsource;

import android.os.Handler;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.testSuite.TestSuiteActivity;
import java.util.List;
/* loaded from: classes4.dex */
public final class zt {

    /* renamed from: a  reason: collision with root package name */
    private final c f28692a;

    /* renamed from: b  reason: collision with root package name */
    private final d f28693b;

    /* renamed from: c  reason: collision with root package name */
    private final b f28694c;

    /* loaded from: classes4.dex */
    public static final class a {

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.ironsource.zt$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C0424a extends kotlin.jvm.internal.s implements jk.a<iu> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ TestSuiteActivity f28695a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Handler f28696b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0424a(TestSuiteActivity testSuiteActivity, Handler handler) {
                super(0);
                this.f28695a = testSuiteActivity;
                this.f28696b = handler;
            }

            @Override // jk.a
            /* renamed from: a */
            public final iu invoke() {
                return new iu(this.f28695a, this.f28696b);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes4.dex */
        public static final class b extends kotlin.jvm.internal.s implements jk.a<pu> {

            /* renamed from: a  reason: collision with root package name */
            final /* synthetic */ TestSuiteActivity f28697a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ Handler f28698b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(TestSuiteActivity testSuiteActivity, Handler handler) {
                super(0);
                this.f28697a = testSuiteActivity;
                this.f28698b = handler;
            }

            @Override // jk.a
            /* renamed from: a */
            public final pu invoke() {
                return new pu(this.f28697a, this.f28698b);
            }
        }

        private static final iu a(xj.j<iu> jVar) {
            return jVar.getValue();
        }

        private static final pu b(xj.j<pu> jVar) {
            return jVar.getValue();
        }

        public final zt a(List<? extends IronSource.AD_UNIT> maduEnabledAdUnits, TestSuiteActivity activity, Handler handler) {
            xj.j a10;
            xj.j a11;
            kotlin.jvm.internal.r.g(maduEnabledAdUnits, "maduEnabledAdUnits");
            kotlin.jvm.internal.r.g(activity, "activity");
            kotlin.jvm.internal.r.g(handler, "handler");
            a10 = xj.l.a(new C0424a(activity, handler));
            a11 = xj.l.a(new b(activity, handler));
            return new zt(maduEnabledAdUnits.contains(IronSource.AD_UNIT.INTERSTITIAL) ? a(a10) : b(a11), maduEnabledAdUnits.contains(IronSource.AD_UNIT.REWARDED_VIDEO) ? a(a10) : b(a11), maduEnabledAdUnits.contains(IronSource.AD_UNIT.BANNER) ? a(a10) : b(a11), null);
        }
    }

    /* loaded from: classes4.dex */
    public interface b {
        void a(double d10);

        void a(fu fuVar, String str, int i10, int i11);

        void b();
    }

    /* loaded from: classes4.dex */
    public interface c {
        void a(fu fuVar);

        void c();

        boolean e();
    }

    /* loaded from: classes4.dex */
    public interface d {
        boolean a();

        void b(fu fuVar);

        void d();
    }

    private zt(c cVar, d dVar, b bVar) {
        this.f28692a = cVar;
        this.f28693b = dVar;
        this.f28694c = bVar;
    }

    public final b a() {
        return this.f28694c;
    }

    public final c b() {
        return this.f28692a;
    }

    public final d c() {
        return this.f28693b;
    }

    public /* synthetic */ zt(c cVar, d dVar, b bVar, kotlin.jvm.internal.j jVar) {
        this(cVar, dVar, bVar);
    }
}
