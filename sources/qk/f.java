package qk;

import java.util.Iterator;
import xj.e0;
/* compiled from: SequenceBuilder.kt */
/* loaded from: classes5.dex */
public abstract class f<T> {
    public abstract Object a(T t10, bk.e<? super e0> eVar);

    public abstract Object b(Iterator<? extends T> it2, bk.e<? super e0> eVar);

    public final Object c(d<? extends T> dVar, bk.e<? super e0> eVar) {
        Object f10;
        Object b10 = b(dVar.iterator(), eVar);
        f10 = ck.c.f();
        if (b10 == f10) {
            return b10;
        }
        return e0.f54843a;
    }
}
