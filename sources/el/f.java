package el;

import java.lang.annotation.Annotation;
import java.util.List;
import yj.p;
/* compiled from: SerialDescriptor.kt */
/* loaded from: classes5.dex */
public interface f {

    /* compiled from: SerialDescriptor.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        public static List<Annotation> a(f fVar) {
            return p.j();
        }

        public static boolean b(f fVar) {
            return false;
        }

        public static boolean c(f fVar) {
            return false;
        }
    }

    boolean b();

    int c(String str);

    j d();

    int e();

    String f(int i10);

    List<Annotation> g(int i10);

    List<Annotation> getAnnotations();

    f h(int i10);

    String i();

    boolean isInline();

    boolean j(int i10);
}
