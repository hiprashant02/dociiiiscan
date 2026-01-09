package dp;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;
/* compiled from: Invocation.java */
/* loaded from: classes5.dex */
public final class k {

    /* renamed from: a  reason: collision with root package name */
    private final Method f41586a;

    /* renamed from: b  reason: collision with root package name */
    private final List<?> f41587b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(Method method, List<?> list) {
        this.f41586a = method;
        this.f41587b = Collections.unmodifiableList(list);
    }

    public Method a() {
        return this.f41586a;
    }

    public String toString() {
        return String.format("%s.%s() %s", this.f41586a.getDeclaringClass().getName(), this.f41586a.getName(), this.f41587b);
    }
}
