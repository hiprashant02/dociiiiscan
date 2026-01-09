package kotlin.properties;

import kotlin.jvm.internal.r;
import pk.j;
/* compiled from: ObservableProperty.kt */
/* loaded from: classes5.dex */
public abstract class b<V> implements c<Object, V> {
    private V value;

    public b(V v10) {
        this.value = v10;
    }

    protected void afterChange(j<?> property, V v10, V v11) {
        r.g(property, "property");
    }

    protected boolean beforeChange(j<?> property, V v10, V v11) {
        r.g(property, "property");
        return true;
    }

    public V getValue(Object obj, j<?> property) {
        r.g(property, "property");
        return this.value;
    }

    public void setValue(Object obj, j<?> property, V v10) {
        r.g(property, "property");
        V v11 = this.value;
        if (!beforeChange(property, v11, v10)) {
            return;
        }
        this.value = v10;
        afterChange(property, v11, v10);
    }

    public String toString() {
        return "ObservableProperty(value=" + this.value + ')';
    }
}
