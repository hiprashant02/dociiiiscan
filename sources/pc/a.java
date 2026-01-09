package pc;
/* compiled from: Event.java */
/* loaded from: classes2.dex */
public class a<T> {

    /* renamed from: a  reason: collision with root package name */
    private final Class<T> f50239a;

    /* renamed from: b  reason: collision with root package name */
    private final T f50240b;

    public T a() {
        return this.f50240b;
    }

    public Class<T> b() {
        return this.f50239a;
    }

    public String toString() {
        return String.format("Event{type: %s, payload: %s}", this.f50239a, this.f50240b);
    }
}
