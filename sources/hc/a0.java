package hc;

import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import java.lang.annotation.Annotation;
/* compiled from: Qualified.java */
/* loaded from: classes2.dex */
public final class a0<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Class<? extends Annotation> f44398a;

    /* renamed from: b  reason: collision with root package name */
    private final Class<T> f44399b;

    /* compiled from: Qualified.java */
    /* loaded from: classes2.dex */
    private @interface a {
    }

    public a0(Class<? extends Annotation> cls, Class<T> cls2) {
        this.f44398a = cls;
        this.f44399b = cls2;
    }

    public static <T> a0<T> a(Class<? extends Annotation> cls, Class<T> cls2) {
        return new a0<>(cls, cls2);
    }

    public static <T> a0<T> b(Class<T> cls) {
        return new a0<>(a.class, cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a0.class != obj.getClass()) {
            return false;
        }
        a0 a0Var = (a0) obj;
        if (!this.f44399b.equals(a0Var.f44399b)) {
            return false;
        }
        return this.f44398a.equals(a0Var.f44398a);
    }

    public int hashCode() {
        return (this.f44399b.hashCode() * 31) + this.f44398a.hashCode();
    }

    public String toString() {
        if (this.f44398a == a.class) {
            return this.f44399b.getName();
        }
        return "@" + this.f44398a.getName() + TokenAuthenticationScheme.SCHEME_DELIMITER + this.f44399b.getName();
    }
}
