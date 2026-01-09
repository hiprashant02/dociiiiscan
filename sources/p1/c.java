package p1;

import android.adservices.measurement.DeletionRequest;
import android.adservices.measurement.MeasurementManager;
import android.adservices.measurement.WebSourceRegistrationRequest;
import android.adservices.measurement.WebTriggerRegistrationRequest;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.view.InputEvent;
import androidx.core.os.o;
import kotlin.coroutines.jvm.internal.h;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import sk.n;
import xj.e0;
/* compiled from: MeasurementManager.kt */
/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    public static final b f49978a = new b(null);

    /* compiled from: MeasurementManager.kt */
    /* loaded from: classes.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(j jVar) {
            this();
        }

        public final c a(Context context) {
            r.g(context, "context");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("AdServicesInfo.version=");
            l1.b bVar = l1.b.f48222a;
            sb2.append(bVar.a());
            Log.d("MeasurementManager", sb2.toString());
            if (bVar.a() >= 5) {
                return new a(context);
            }
            return null;
        }
    }

    public abstract Object a(p1.a aVar, bk.e<? super e0> eVar);

    public abstract Object b(bk.e<? super Integer> eVar);

    public abstract Object c(Uri uri, InputEvent inputEvent, bk.e<? super e0> eVar);

    public abstract Object d(Uri uri, bk.e<? super e0> eVar);

    public abstract Object e(d dVar, bk.e<? super e0> eVar);

    public abstract Object f(e eVar, bk.e<? super e0> eVar2);

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: MeasurementManager.kt */
    /* loaded from: classes.dex */
    public static final class a extends c {

        /* renamed from: b  reason: collision with root package name */
        private final MeasurementManager f49979b;

        public a(MeasurementManager mMeasurementManager) {
            r.g(mMeasurementManager, "mMeasurementManager");
            this.f49979b = mMeasurementManager;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final DeletionRequest k(p1.a aVar) {
            new DeletionRequest.Builder();
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final WebSourceRegistrationRequest l(d dVar) {
            throw null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final WebTriggerRegistrationRequest m(e eVar) {
            throw null;
        }

        @Override // p1.c
        public Object a(p1.a aVar, bk.e<? super e0> eVar) {
            bk.e c10;
            Object f10;
            Object f11;
            c10 = ck.b.c(eVar);
            n nVar = new n(c10, 1);
            nVar.C();
            this.f49979b.deleteRegistrations(k(aVar), new p1.b(), o.a(nVar));
            Object v10 = nVar.v();
            f10 = ck.c.f();
            if (v10 == f10) {
                h.c(eVar);
            }
            f11 = ck.c.f();
            if (v10 == f11) {
                return v10;
            }
            return e0.f54843a;
        }

        @Override // p1.c
        public Object b(bk.e<? super Integer> eVar) {
            bk.e c10;
            Object f10;
            c10 = ck.b.c(eVar);
            n nVar = new n(c10, 1);
            nVar.C();
            this.f49979b.getMeasurementApiStatus(new p1.b(), o.a(nVar));
            Object v10 = nVar.v();
            f10 = ck.c.f();
            if (v10 == f10) {
                h.c(eVar);
            }
            return v10;
        }

        @Override // p1.c
        public Object c(Uri uri, InputEvent inputEvent, bk.e<? super e0> eVar) {
            bk.e c10;
            Object f10;
            Object f11;
            c10 = ck.b.c(eVar);
            n nVar = new n(c10, 1);
            nVar.C();
            this.f49979b.registerSource(uri, inputEvent, new p1.b(), o.a(nVar));
            Object v10 = nVar.v();
            f10 = ck.c.f();
            if (v10 == f10) {
                h.c(eVar);
            }
            f11 = ck.c.f();
            if (v10 == f11) {
                return v10;
            }
            return e0.f54843a;
        }

        @Override // p1.c
        public Object d(Uri uri, bk.e<? super e0> eVar) {
            bk.e c10;
            Object f10;
            Object f11;
            c10 = ck.b.c(eVar);
            n nVar = new n(c10, 1);
            nVar.C();
            this.f49979b.registerTrigger(uri, new p1.b(), o.a(nVar));
            Object v10 = nVar.v();
            f10 = ck.c.f();
            if (v10 == f10) {
                h.c(eVar);
            }
            f11 = ck.c.f();
            if (v10 == f11) {
                return v10;
            }
            return e0.f54843a;
        }

        @Override // p1.c
        public Object e(d dVar, bk.e<? super e0> eVar) {
            bk.e c10;
            Object f10;
            Object f11;
            c10 = ck.b.c(eVar);
            n nVar = new n(c10, 1);
            nVar.C();
            this.f49979b.registerWebSource(l(dVar), new p1.b(), o.a(nVar));
            Object v10 = nVar.v();
            f10 = ck.c.f();
            if (v10 == f10) {
                h.c(eVar);
            }
            f11 = ck.c.f();
            if (v10 == f11) {
                return v10;
            }
            return e0.f54843a;
        }

        @Override // p1.c
        public Object f(e eVar, bk.e<? super e0> eVar2) {
            bk.e c10;
            Object f10;
            Object f11;
            c10 = ck.b.c(eVar2);
            n nVar = new n(c10, 1);
            nVar.C();
            this.f49979b.registerWebTrigger(m(eVar), new p1.b(), o.a(nVar));
            Object v10 = nVar.v();
            f10 = ck.c.f();
            if (v10 == f10) {
                h.c(eVar2);
            }
            f11 = ck.c.f();
            if (v10 == f11) {
                return v10;
            }
            return e0.f54843a;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public a(android.content.Context r2) {
            /*
                r1 = this;
                java.lang.String r0 = "context"
                kotlin.jvm.internal.r.g(r2, r0)
                java.lang.Class<android.adservices.measurement.MeasurementManager> r0 = android.adservices.measurement.MeasurementManager.class
                java.lang.Object r2 = r2.getSystemService(r0)
                java.lang.String r0 = "context.getSystemService…:class.java\n            )"
                kotlin.jvm.internal.r.f(r2, r0)
                android.adservices.measurement.MeasurementManager r2 = (android.adservices.measurement.MeasurementManager) r2
                r1.<init>(r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: p1.c.a.<init>(android.content.Context):void");
        }
    }
}
