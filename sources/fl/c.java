package fl;

import kotlin.jvm.internal.r;
/* compiled from: Decoding.kt */
/* loaded from: classes5.dex */
public interface c {

    /* compiled from: Decoding.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        public static int a(c cVar, el.f descriptor) {
            r.g(descriptor, "descriptor");
            return -1;
        }

        public static boolean b(c cVar) {
            return false;
        }

        public static /* synthetic */ Object c(c cVar, el.f fVar, int i10, cl.b bVar, Object obj, int i11, Object obj2) {
            if (obj2 == null) {
                if ((i11 & 8) != 0) {
                    obj = null;
                }
                return cVar.G(fVar, i10, bVar, obj);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: decodeSerializableElement");
        }
    }

    float A(el.f fVar, int i10);

    e B(el.f fVar, int i10);

    <T> T D(el.f fVar, int i10, cl.b<T> bVar, T t10);

    int E(el.f fVar);

    <T> T G(el.f fVar, int i10, cl.b<T> bVar, T t10);

    long H(el.f fVar, int i10);

    il.c a();

    void b(el.f fVar);

    int i(el.f fVar);

    String k(el.f fVar, int i10);

    byte l(el.f fVar, int i10);

    boolean m(el.f fVar, int i10);

    boolean n();

    char q(el.f fVar, int i10);

    short s(el.f fVar, int i10);

    double t(el.f fVar, int i10);

    int y(el.f fVar, int i10);
}
