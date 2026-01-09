package uk;

import xj.e0;
/* compiled from: Channel.kt */
/* loaded from: classes5.dex */
public interface r<E> {

    /* compiled from: Channel.kt */
    /* loaded from: classes5.dex */
    public static final class a {
        public static /* synthetic */ boolean a(r rVar, Throwable th2, int i10, Object obj) {
            if (obj == null) {
                if ((i10 & 1) != 0) {
                    th2 = null;
                }
                return rVar.p(th2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: close");
        }
    }

    Object a(E e10, bk.e<? super e0> eVar);

    void g(jk.l<? super Throwable, e0> lVar);

    Object i(E e10);

    boolean p(Throwable th2);

    boolean z();
}
