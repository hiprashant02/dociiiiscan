package kotlinx.serialization.json;

import el.f;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.jvm.internal.g0;
/* compiled from: JsonElementSerializers.kt */
/* loaded from: classes5.dex */
public final class l {

    /* compiled from: JsonElementSerializers.kt */
    /* loaded from: classes5.dex */
    public static final class a implements el.f {

        /* renamed from: a  reason: collision with root package name */
        private final xj.j f48182a;

        a(jk.a<? extends el.f> aVar) {
            xj.j a10;
            a10 = xj.l.a(aVar);
            this.f48182a = a10;
        }

        private final el.f a() {
            return (el.f) this.f48182a.getValue();
        }

        @Override // el.f
        public boolean b() {
            return f.a.c(this);
        }

        @Override // el.f
        public int c(String name) {
            kotlin.jvm.internal.r.g(name, "name");
            return a().c(name);
        }

        @Override // el.f
        public el.j d() {
            return a().d();
        }

        @Override // el.f
        public int e() {
            return a().e();
        }

        @Override // el.f
        public String f(int i10) {
            return a().f(i10);
        }

        @Override // el.f
        public List<Annotation> g(int i10) {
            return a().g(i10);
        }

        @Override // el.f
        public List<Annotation> getAnnotations() {
            return f.a.a(this);
        }

        @Override // el.f
        public el.f h(int i10) {
            return a().h(i10);
        }

        @Override // el.f
        public String i() {
            return a().i();
        }

        @Override // el.f
        public boolean isInline() {
            return f.a.b(this);
        }

        @Override // el.f
        public boolean j(int i10) {
            return a().j(i10);
        }
    }

    public static final g d(fl.e eVar) {
        g gVar;
        kotlin.jvm.internal.r.g(eVar, "<this>");
        if (eVar instanceof g) {
            gVar = (g) eVar;
        } else {
            gVar = null;
        }
        if (gVar != null) {
            return gVar;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got " + g0.b(eVar.getClass()));
    }

    public static final m e(fl.f fVar) {
        m mVar;
        kotlin.jvm.internal.r.g(fVar, "<this>");
        if (fVar instanceof m) {
            mVar = (m) fVar;
        } else {
            mVar = null;
        }
        if (mVar != null) {
            return mVar;
        }
        throw new IllegalStateException("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got " + g0.b(fVar.getClass()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final el.f f(jk.a<? extends el.f> aVar) {
        return new a(aVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void g(fl.e eVar) {
        d(eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void h(fl.f fVar) {
        e(fVar);
    }
}
