package gl;

import java.util.LinkedHashSet;
import java.util.Set;
/* compiled from: CollectionSerializers.kt */
/* loaded from: classes5.dex */
public final class x0<E> extends v<E, Set<? extends E>, LinkedHashSet<E>> {

    /* renamed from: b  reason: collision with root package name */
    private final el.f f43984b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(cl.c<E> eSerializer) {
        super(eSerializer);
        kotlin.jvm.internal.r.g(eSerializer, "eSerializer");
        this.f43984b = new w0(eSerializer.getDescriptor());
    }

    @Override // gl.u, cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return this.f43984b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: q */
    public LinkedHashSet<E> a() {
        return new LinkedHashSet<>();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: r */
    public int b(LinkedHashSet<E> linkedHashSet) {
        kotlin.jvm.internal.r.g(linkedHashSet, "<this>");
        return linkedHashSet.size();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: s */
    public void c(LinkedHashSet<E> linkedHashSet, int i10) {
        kotlin.jvm.internal.r.g(linkedHashSet, "<this>");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.u
    /* renamed from: t */
    public void n(LinkedHashSet<E> linkedHashSet, int i10, E e10) {
        kotlin.jvm.internal.r.g(linkedHashSet, "<this>");
        linkedHashSet.add(e10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: u */
    public LinkedHashSet<E> k(Set<? extends E> set) {
        LinkedHashSet<E> linkedHashSet;
        kotlin.jvm.internal.r.g(set, "<this>");
        if (set instanceof LinkedHashSet) {
            linkedHashSet = (LinkedHashSet) set;
        } else {
            linkedHashSet = null;
        }
        if (linkedHashSet == null) {
            return new LinkedHashSet<>(set);
        }
        return linkedHashSet;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: v */
    public Set<E> l(LinkedHashSet<E> linkedHashSet) {
        kotlin.jvm.internal.r.g(linkedHashSet, "<this>");
        return linkedHashSet;
    }
}
