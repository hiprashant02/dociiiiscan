package gl;

import java.util.HashSet;
import java.util.Set;
/* compiled from: CollectionSerializers.kt */
/* loaded from: classes5.dex */
public final class m0<E> extends v<E, Set<? extends E>, HashSet<E>> {

    /* renamed from: b  reason: collision with root package name */
    private final el.f f43916b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(cl.c<E> eSerializer) {
        super(eSerializer);
        kotlin.jvm.internal.r.g(eSerializer, "eSerializer");
        this.f43916b = new l0(eSerializer.getDescriptor());
    }

    @Override // gl.u, cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return this.f43916b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: q */
    public HashSet<E> a() {
        return new HashSet<>();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: r */
    public int b(HashSet<E> hashSet) {
        kotlin.jvm.internal.r.g(hashSet, "<this>");
        return hashSet.size();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: s */
    public void c(HashSet<E> hashSet, int i10) {
        kotlin.jvm.internal.r.g(hashSet, "<this>");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.u
    /* renamed from: t */
    public void n(HashSet<E> hashSet, int i10, E e10) {
        kotlin.jvm.internal.r.g(hashSet, "<this>");
        hashSet.add(e10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: u */
    public HashSet<E> k(Set<? extends E> set) {
        HashSet<E> hashSet;
        kotlin.jvm.internal.r.g(set, "<this>");
        if (set instanceof HashSet) {
            hashSet = (HashSet) set;
        } else {
            hashSet = null;
        }
        if (hashSet == null) {
            return new HashSet<>(set);
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: v */
    public Set<E> l(HashSet<E> hashSet) {
        kotlin.jvm.internal.r.g(hashSet, "<this>");
        return hashSet;
    }
}
