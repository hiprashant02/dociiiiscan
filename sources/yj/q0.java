package yj;

import java.util.Collections;
import java.util.Set;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SetsJVM.kt */
/* loaded from: classes5.dex */
public class q0 {
    public static <E> Set<E> a(Set<E> builder) {
        kotlin.jvm.internal.r.g(builder, "builder");
        return ((zj.h) builder).b();
    }

    public static <E> Set<E> b() {
        return new zj.h();
    }

    public static <T> Set<T> c(T t10) {
        Set<T> singleton = Collections.singleton(t10);
        kotlin.jvm.internal.r.f(singleton, "singleton(...)");
        return singleton;
    }
}
