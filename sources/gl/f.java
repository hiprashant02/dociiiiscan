package gl;

import java.util.ArrayList;
import java.util.List;
/* compiled from: CollectionSerializers.kt */
/* loaded from: classes5.dex */
public final class f<E> extends v<E, List<? extends E>, ArrayList<E>> {

    /* renamed from: b  reason: collision with root package name */
    private final el.f f43864b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(cl.c<E> element) {
        super(element);
        kotlin.jvm.internal.r.g(element, "element");
        this.f43864b = new e(element.getDescriptor());
    }

    @Override // gl.u, cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return this.f43864b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: q */
    public ArrayList<E> a() {
        return new ArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: r */
    public int b(ArrayList<E> arrayList) {
        kotlin.jvm.internal.r.g(arrayList, "<this>");
        return arrayList.size();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: s */
    public void c(ArrayList<E> arrayList, int i10) {
        kotlin.jvm.internal.r.g(arrayList, "<this>");
        arrayList.ensureCapacity(i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.u
    /* renamed from: t */
    public void n(ArrayList<E> arrayList, int i10, E e10) {
        kotlin.jvm.internal.r.g(arrayList, "<this>");
        arrayList.add(i10, e10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: u */
    public ArrayList<E> k(List<? extends E> list) {
        ArrayList<E> arrayList;
        kotlin.jvm.internal.r.g(list, "<this>");
        if (list instanceof ArrayList) {
            arrayList = (ArrayList) list;
        } else {
            arrayList = null;
        }
        if (arrayList == null) {
            return new ArrayList<>(list);
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: v */
    public List<E> l(ArrayList<E> arrayList) {
        kotlin.jvm.internal.r.g(arrayList, "<this>");
        return arrayList;
    }
}
