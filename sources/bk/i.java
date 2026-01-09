package bk;

import bk.f;
import bk.i;
import jk.p;
import kotlin.jvm.internal.r;
/* compiled from: CoroutineContext.kt */
/* loaded from: classes5.dex */
public interface i {

    /* compiled from: CoroutineContext.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        public static i b(i iVar, i context) {
            r.g(context, "context");
            if (context != j.f7725a) {
                return (i) context.t(iVar, new p() { // from class: bk.h
                    @Override // jk.p
                    public final Object invoke(Object obj, Object obj2) {
                        i c10;
                        c10 = i.a.c((i) obj, (i.b) obj2);
                        return c10;
                    }
                });
            }
            return iVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static i c(i acc, b element) {
            d dVar;
            r.g(acc, "acc");
            r.g(element, "element");
            i o02 = acc.o0(element.getKey());
            j jVar = j.f7725a;
            if (o02 != jVar) {
                f.b bVar = f.V0;
                f fVar = (f) o02.c(bVar);
                if (fVar == null) {
                    dVar = new d(o02, element);
                } else {
                    i o03 = o02.o0(bVar);
                    if (o03 == jVar) {
                        return new d(element, fVar);
                    }
                    dVar = new d(new d(o03, element), fVar);
                }
                return dVar;
            }
            return element;
        }
    }

    /* compiled from: CoroutineContext.kt */
    /* loaded from: classes5.dex */
    public interface b extends i {

        /* compiled from: CoroutineContext.kt */
        /* loaded from: classes5.dex */
        public static final class a {
            public static <R> R a(b bVar, R r10, p<? super R, ? super b, ? extends R> operation) {
                r.g(operation, "operation");
                return operation.invoke(r10, bVar);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static <E extends b> E b(b bVar, c<E> key) {
                r.g(key, "key");
                if (r.b(bVar.getKey(), key)) {
                    r.e(bVar, "null cannot be cast to non-null type E of kotlin.coroutines.CoroutineContext.Element.get");
                    return bVar;
                }
                return null;
            }

            public static i c(b bVar, c<?> key) {
                r.g(key, "key");
                if (r.b(bVar.getKey(), key)) {
                    return j.f7725a;
                }
                return bVar;
            }

            public static i d(b bVar, i context) {
                r.g(context, "context");
                return a.b(bVar, context);
            }
        }

        @Override // bk.i
        <E extends b> E c(c<E> cVar);

        c<?> getKey();
    }

    /* compiled from: CoroutineContext.kt */
    /* loaded from: classes5.dex */
    public interface c<E extends b> {
    }

    i a0(i iVar);

    <E extends b> E c(c<E> cVar);

    i o0(c<?> cVar);

    <R> R t(R r10, p<? super R, ? super b, ? extends R> pVar);
}
