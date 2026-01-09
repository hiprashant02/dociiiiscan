package gl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* compiled from: CollectionSerializers.kt */
/* loaded from: classes5.dex */
public final class y1<ElementKlass, Element extends ElementKlass> extends u<Element, Element[], ArrayList<Element>> {

    /* renamed from: b  reason: collision with root package name */
    private final pk.c<ElementKlass> f43990b;

    /* renamed from: c  reason: collision with root package name */
    private final el.f f43991c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y1(pk.c<ElementKlass> kClass, cl.c<Element> eSerializer) {
        super(eSerializer, null);
        kotlin.jvm.internal.r.g(kClass, "kClass");
        kotlin.jvm.internal.r.g(eSerializer, "eSerializer");
        this.f43990b = kClass;
        this.f43991c = new d(eSerializer.getDescriptor());
    }

    @Override // gl.u, cl.c, cl.i, cl.b
    public el.f getDescriptor() {
        return this.f43991c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: o */
    public ArrayList<Element> a() {
        return new ArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: p */
    public int b(ArrayList<Element> arrayList) {
        kotlin.jvm.internal.r.g(arrayList, "<this>");
        return arrayList.size();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: q */
    public void c(ArrayList<Element> arrayList, int i10) {
        kotlin.jvm.internal.r.g(arrayList, "<this>");
        arrayList.ensureCapacity(i10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: r */
    public Iterator<Element> d(Element[] elementArr) {
        kotlin.jvm.internal.r.g(elementArr, "<this>");
        return kotlin.jvm.internal.b.a(elementArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: s */
    public int e(Element[] elementArr) {
        kotlin.jvm.internal.r.g(elementArr, "<this>");
        return elementArr.length;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.u
    /* renamed from: t */
    public void n(ArrayList<Element> arrayList, int i10, Element element) {
        kotlin.jvm.internal.r.g(arrayList, "<this>");
        arrayList.add(i10, element);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: u */
    public ArrayList<Element> k(Element[] elementArr) {
        List c10;
        kotlin.jvm.internal.r.g(elementArr, "<this>");
        c10 = yj.l.c(elementArr);
        return new ArrayList<>(c10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: v */
    public Element[] l(ArrayList<Element> arrayList) {
        kotlin.jvm.internal.r.g(arrayList, "<this>");
        return (Element[]) n1.n(arrayList, this.f43990b);
    }
}
