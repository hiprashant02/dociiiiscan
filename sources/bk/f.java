package bk;

import bk.i;
import kotlin.jvm.internal.r;
/* compiled from: ContinuationInterceptor.kt */
/* loaded from: classes5.dex */
public interface f extends i.b {
    public static final b V0 = b.f7724a;

    /* compiled from: ContinuationInterceptor.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        public static <E extends i.b> E a(f fVar, i.c<E> key) {
            r.g(key, "key");
            if (key instanceof bk.b) {
                bk.b bVar = (bk.b) key;
                if (!bVar.a(fVar.getKey())) {
                    return null;
                }
                E e10 = (E) bVar.b(fVar);
                if (!(e10 instanceof i.b)) {
                    return null;
                }
                return e10;
            } else if (f.V0 != key) {
                return null;
            } else {
                r.e(fVar, "null cannot be cast to non-null type E of kotlin.coroutines.ContinuationInterceptor.get");
                return fVar;
            }
        }

        public static i b(f fVar, i.c<?> key) {
            r.g(key, "key");
            if (key instanceof bk.b) {
                bk.b bVar = (bk.b) key;
                if (bVar.a(fVar.getKey()) && bVar.b(fVar) != null) {
                    return j.f7725a;
                }
                return fVar;
            } else if (f.V0 == key) {
                return j.f7725a;
            } else {
                return fVar;
            }
        }
    }

    /* compiled from: ContinuationInterceptor.kt */
    /* loaded from: classes5.dex */
    public static final class b implements i.c<f> {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ b f7724a = new b();

        private b() {
        }
    }

    <T> e<T> V(e<? super T> eVar);

    void r(e<?> eVar);
}
