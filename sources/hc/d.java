package hc;

import java.util.Set;
/* compiled from: ComponentContainer.java */
/* loaded from: classes2.dex */
public interface d {
    default <T> T a(Class<T> cls) {
        return (T) h(a0.b(cls));
    }

    <T> ad.b<T> b(a0<T> a0Var);

    default <T> Set<T> c(a0<T> a0Var) {
        return g(a0Var).get();
    }

    default <T> Set<T> d(Class<T> cls) {
        return c(a0.b(cls));
    }

    <T> ad.a<T> e(a0<T> a0Var);

    default <T> ad.b<T> f(Class<T> cls) {
        return b(a0.b(cls));
    }

    <T> ad.b<Set<T>> g(a0<T> a0Var);

    default <T> T h(a0<T> a0Var) {
        ad.b<T> b10 = b(a0Var);
        if (b10 == null) {
            return null;
        }
        return b10.get();
    }

    default <T> ad.a<T> i(Class<T> cls) {
        return e(a0.b(cls));
    }
}
