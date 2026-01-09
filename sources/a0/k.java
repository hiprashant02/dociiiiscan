package a0;

import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.w1;
/* compiled from: TargetConfig.java */
/* loaded from: classes.dex */
public interface k<T> extends w1 {

    /* renamed from: b  reason: collision with root package name */
    public static final Config.a<String> f34b = Config.a.a("camerax.core.target.name", String.class);

    /* renamed from: c  reason: collision with root package name */
    public static final Config.a<Class<?>> f35c = Config.a.a("camerax.core.target.class", Class.class);

    default String Q() {
        return (String) a(f34b);
    }

    default String u(String str) {
        return (String) g(f34b, str);
    }
}
