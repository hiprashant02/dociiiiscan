package il;

import cl.i;
import java.util.List;
import jk.l;
import kotlin.jvm.internal.r;
import kotlin.jvm.internal.s;
/* compiled from: SerializersModuleCollector.kt */
/* loaded from: classes5.dex */
public interface e {

    /* compiled from: SerializersModuleCollector.kt */
    /* loaded from: classes5.dex */
    public static final class a {

        /* compiled from: SerializersModuleCollector.kt */
        /* renamed from: il.e$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        static final class C0580a extends s implements l<List<? extends cl.c<?>>, cl.c<?>> {

            /* renamed from: e  reason: collision with root package name */
            final /* synthetic */ cl.c<T> f45184e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0580a(cl.c<T> cVar) {
                super(1);
                this.f45184e = cVar;
            }

            @Override // jk.l
            /* renamed from: a */
            public final cl.c<?> invoke(List<? extends cl.c<?>> it2) {
                r.g(it2, "it");
                return this.f45184e;
            }
        }

        public static <T> void a(e eVar, pk.c<T> kClass, cl.c<T> serializer) {
            r.g(kClass, "kClass");
            r.g(serializer, "serializer");
            eVar.b(kClass, new C0580a(serializer));
        }
    }

    <T> void a(pk.c<T> cVar, cl.c<T> cVar2);

    <T> void b(pk.c<T> cVar, l<? super List<? extends cl.c<?>>, ? extends cl.c<?>> lVar);

    <Base> void c(pk.c<Base> cVar, l<? super String, ? extends cl.b<? extends Base>> lVar);

    <Base, Sub extends Base> void d(pk.c<Base> cVar, pk.c<Sub> cVar2, cl.c<Sub> cVar3);

    <Base> void e(pk.c<Base> cVar, l<? super Base, ? extends i<? super Base>> lVar);
}
