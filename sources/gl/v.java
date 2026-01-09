package gl;

import java.util.Collection;
import java.util.Iterator;
/* compiled from: CollectionSerializers.kt */
/* loaded from: classes5.dex */
public abstract class v<E, C extends Collection<? extends E>, B> extends u<E, C, B> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(cl.c<E> element) {
        super(element, null);
        kotlin.jvm.internal.r.g(element, "element");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: o */
    public Iterator<E> d(C c10) {
        kotlin.jvm.internal.r.g(c10, "<this>");
        return c10.iterator();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // gl.a
    /* renamed from: p */
    public int e(C c10) {
        kotlin.jvm.internal.r.g(c10, "<this>");
        return c10.size();
    }
}
