package uh;
/* compiled from: Property.java */
/* loaded from: classes2.dex */
public abstract class c<T, V> {

    /* renamed from: a  reason: collision with root package name */
    private final String f53738a;

    /* renamed from: b  reason: collision with root package name */
    private final Class<V> f53739b;

    public c(Class<V> cls, String str) {
        this.f53738a = str;
        this.f53739b = cls;
    }

    public abstract V a(T t10);

    public String b() {
        return this.f53738a;
    }

    public void c(T t10, V v10) {
        throw new UnsupportedOperationException("Property " + b() + " is read-only");
    }
}
