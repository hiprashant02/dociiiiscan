package fl;

import cl.i;
import kotlin.jvm.internal.r;
/* compiled from: Encoding.kt */
/* loaded from: classes5.dex */
public interface d {

    /* compiled from: Encoding.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        public static boolean a(d dVar, el.f descriptor, int i10) {
            r.g(descriptor, "descriptor");
            return true;
        }
    }

    void E(el.f fVar, int i10, double d10);

    void F(el.f fVar, int i10, long j10);

    void b(el.f fVar);

    void e(el.f fVar, int i10, float f10);

    void f(el.f fVar, int i10, boolean z10);

    void i(el.f fVar, int i10, int i11);

    void j(el.f fVar, int i10, byte b10);

    <T> void k(el.f fVar, int i10, i<? super T> iVar, T t10);

    void l(el.f fVar, int i10, String str);

    boolean m(el.f fVar, int i10);

    void n(el.f fVar, int i10, char c10);

    void s(el.f fVar, int i10, short s10);

    f t(el.f fVar, int i10);

    <T> void z(el.f fVar, int i10, i<? super T> iVar, T t10);
}
