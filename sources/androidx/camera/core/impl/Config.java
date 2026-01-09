package androidx.camera.core.impl;

import java.util.Objects;
import java.util.Set;
/* loaded from: classes.dex */
public interface Config {

    /* loaded from: classes.dex */
    public enum OptionPriority {
        ALWAYS_OVERRIDE,
        HIGH_PRIORITY_REQUIRED,
        REQUIRED,
        OPTIONAL
    }

    /* loaded from: classes.dex */
    public static abstract class a<T> {
        public static <T> a<T> a(String str, Class<?> cls) {
            return b(str, cls, null);
        }

        public static <T> a<T> b(String str, Class<?> cls, Object obj) {
            return new d(str, cls, obj);
        }

        public abstract String c();

        public abstract Object d();

        public abstract Class<T> e();
    }

    /* loaded from: classes.dex */
    public interface b {
        boolean a(a<?> aVar);
    }

    static boolean A(OptionPriority optionPriority, OptionPriority optionPriority2) {
        OptionPriority optionPriority3 = OptionPriority.REQUIRED;
        if (optionPriority == optionPriority3 && optionPriority2 == optionPriority3) {
            return true;
        }
        return false;
    }

    static void F(h1 h1Var, Config config, Config config2, a<?> aVar) {
        if (Objects.equals(aVar, x0.f3132v)) {
            h1Var.p(aVar, config2.h(aVar), y.j.a((i0.c) config.g(aVar, null), (i0.c) config2.g(aVar, null)));
            return;
        }
        h1Var.p(aVar, config2.h(aVar), config2.a(aVar));
    }

    static Config O(Config config, Config config2) {
        h1 c02;
        if (config == null && config2 == null) {
            return m1.Z();
        }
        if (config2 != null) {
            c02 = h1.d0(config2);
        } else {
            c02 = h1.c0();
        }
        if (config != null) {
            for (a<?> aVar : config.e()) {
                F(c02, config2, config, aVar);
            }
        }
        return m1.a0(c02);
    }

    <ValueT> ValueT a(a<ValueT> aVar);

    boolean b(a<?> aVar);

    void c(String str, b bVar);

    <ValueT> ValueT d(a<ValueT> aVar, OptionPriority optionPriority);

    Set<a<?>> e();

    Set<OptionPriority> f(a<?> aVar);

    <ValueT> ValueT g(a<ValueT> aVar, ValueT valuet);

    OptionPriority h(a<?> aVar);
}
