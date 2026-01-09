package dk;

import java.io.Serializable;
import java.lang.Enum;
import kotlin.jvm.internal.r;
import yj.n;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: EnumEntries.kt */
/* loaded from: classes5.dex */
public final class c<T extends Enum<T>> extends yj.c<T> implements a<T>, Serializable {

    /* renamed from: b  reason: collision with root package name */
    private final T[] f41521b;

    public c(T[] entries) {
        r.g(entries, "entries");
        this.f41521b = entries;
    }

    @Override // yj.b
    public int b() {
        return this.f41521b.length;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yj.b, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (!(obj instanceof Enum)) {
            return false;
        }
        return d((Enum) obj);
    }

    public boolean d(T element) {
        Object z10;
        r.g(element, "element");
        z10 = n.z(this.f41521b, element.ordinal());
        if (((Enum) z10) == element) {
            return true;
        }
        return false;
    }

    @Override // yj.c, java.util.List
    /* renamed from: f */
    public T get(int i10) {
        yj.c.f55355a.b(i10, this.f41521b.length);
        return this.f41521b[i10];
    }

    public int g(T element) {
        Object z10;
        r.g(element, "element");
        int ordinal = element.ordinal();
        z10 = n.z(this.f41521b, ordinal);
        if (((Enum) z10) != element) {
            return -1;
        }
        return ordinal;
    }

    public int h(T element) {
        r.g(element, "element");
        return indexOf(element);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yj.c, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        return g((Enum) obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // yj.c, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (!(obj instanceof Enum)) {
            return -1;
        }
        return h((Enum) obj);
    }
}
