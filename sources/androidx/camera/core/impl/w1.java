package androidx.camera.core.impl;

import androidx.camera.core.impl.Config;
import java.util.Set;
/* compiled from: ReadableConfig.java */
/* loaded from: classes.dex */
public interface w1 extends Config {
    @Override // androidx.camera.core.impl.Config
    default <ValueT> ValueT a(Config.a<ValueT> aVar) {
        return (ValueT) m().a(aVar);
    }

    @Override // androidx.camera.core.impl.Config
    default boolean b(Config.a<?> aVar) {
        return m().b(aVar);
    }

    @Override // androidx.camera.core.impl.Config
    default void c(String str, Config.b bVar) {
        m().c(str, bVar);
    }

    @Override // androidx.camera.core.impl.Config
    default <ValueT> ValueT d(Config.a<ValueT> aVar, Config.OptionPriority optionPriority) {
        return (ValueT) m().d(aVar, optionPriority);
    }

    @Override // androidx.camera.core.impl.Config
    default Set<Config.a<?>> e() {
        return m().e();
    }

    @Override // androidx.camera.core.impl.Config
    default Set<Config.OptionPriority> f(Config.a<?> aVar) {
        return m().f(aVar);
    }

    @Override // androidx.camera.core.impl.Config
    default <ValueT> ValueT g(Config.a<ValueT> aVar, ValueT valuet) {
        return (ValueT) m().g(aVar, valuet);
    }

    @Override // androidx.camera.core.impl.Config
    default Config.OptionPriority h(Config.a<?> aVar) {
        return m().h(aVar);
    }

    Config m();
}
