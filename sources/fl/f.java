package fl;

import cl.i;
import kotlin.jvm.internal.r;
/* compiled from: Encoding.kt */
/* loaded from: classes5.dex */
public interface f {
    <T> void B(i<? super T> iVar, T t10);

    void C(int i10);

    d D(el.f fVar, int i10);

    void G(String str);

    il.c a();

    d c(el.f fVar);

    void g(double d10);

    void h(byte b10);

    void o(long j10);

    void p();

    void q(short s10);

    void r(boolean z10);

    void u(float f10);

    void v(char c10);

    void w(el.f fVar, int i10);

    void x();

    f y(el.f fVar);

    /* compiled from: Encoding.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        public static d a(f fVar, el.f descriptor, int i10) {
            r.g(descriptor, "descriptor");
            return fVar.c(descriptor);
        }

        public static <T> void c(f fVar, i<? super T> serializer, T t10) {
            r.g(serializer, "serializer");
            if (serializer.getDescriptor().b()) {
                fVar.B(serializer, t10);
            } else if (t10 == null) {
                fVar.p();
            } else {
                fVar.x();
                fVar.B(serializer, t10);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static <T> void d(f fVar, i<? super T> serializer, T t10) {
            r.g(serializer, "serializer");
            serializer.serialize(fVar, t10);
        }

        public static void b(f fVar) {
        }
    }
}
