package il;

import cl.i;
import java.util.List;
import kotlin.jvm.internal.j;
import yj.r;
/* compiled from: SerializersModule.kt */
/* loaded from: classes5.dex */
public abstract class c {
    private c() {
    }

    public /* synthetic */ c(j jVar) {
        this();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ cl.c c(c cVar, pk.c cVar2, List list, int i10, Object obj) {
        if (obj == null) {
            if ((i10 & 2) != 0) {
                list = r.j();
            }
            return cVar.b(cVar2, list);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContextual");
    }

    public abstract void a(e eVar);

    public abstract <T> cl.c<T> b(pk.c<T> cVar, List<? extends cl.c<?>> list);

    public abstract <T> cl.b<? extends T> d(pk.c<? super T> cVar, String str);

    public abstract <T> i<T> e(pk.c<? super T> cVar, T t10);
}
