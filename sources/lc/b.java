package lc;

import java.lang.annotation.Annotation;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
/* compiled from: FieldDescriptor.java */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private final String f48457a;

    /* renamed from: b  reason: collision with root package name */
    private final Map<Class<?>, Object> f48458b;

    /* compiled from: FieldDescriptor.java */
    /* renamed from: lc.b$b  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0620b {

        /* renamed from: a  reason: collision with root package name */
        private final String f48459a;

        /* renamed from: b  reason: collision with root package name */
        private Map<Class<?>, Object> f48460b = null;

        C0620b(String str) {
            this.f48459a = str;
        }

        public b a() {
            Map unmodifiableMap;
            String str = this.f48459a;
            if (this.f48460b == null) {
                unmodifiableMap = Collections.emptyMap();
            } else {
                unmodifiableMap = Collections.unmodifiableMap(new HashMap(this.f48460b));
            }
            return new b(str, unmodifiableMap);
        }

        public <T extends Annotation> C0620b b(T t10) {
            if (this.f48460b == null) {
                this.f48460b = new HashMap();
            }
            this.f48460b.put(t10.annotationType(), t10);
            return this;
        }
    }

    public static C0620b a(String str) {
        return new C0620b(str);
    }

    public static b d(String str) {
        return new b(str, Collections.emptyMap());
    }

    public String b() {
        return this.f48457a;
    }

    public <T extends Annotation> T c(Class<T> cls) {
        return (T) this.f48458b.get(cls);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f48457a.equals(bVar.f48457a) && this.f48458b.equals(bVar.f48458b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (this.f48457a.hashCode() * 31) + this.f48458b.hashCode();
    }

    public String toString() {
        return "FieldDescriptor{name=" + this.f48457a + ", properties=" + this.f48458b.values() + "}";
    }

    private b(String str, Map<Class<?>, Object> map) {
        this.f48457a = str;
        this.f48458b = map;
    }
}
