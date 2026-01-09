package xk;
/* compiled from: ConcurrentLinkedList.kt */
/* loaded from: classes5.dex */
public final class d {

    /* renamed from: a */
    private static final g0 f54887a = new g0("CLOSED");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [xk.e] */
    public static final <N extends e<N>> N b(N n10) {
        while (true) {
            Object f10 = n10.f();
            if (f10 == f54887a) {
                return n10;
            }
            ?? r02 = (e) f10;
            if (r02 == 0) {
                if (n10.l()) {
                    return n10;
                }
            } else {
                n10 = r02;
            }
        }
    }

    public static final <S extends d0<S>> Object c(S s10, long j10, jk.p<? super Long, ? super S, ? extends S> pVar) {
        while (true) {
            if (s10.f54889c < j10 || s10.j()) {
                Object f10 = s10.f();
                if (f10 == f54887a) {
                    return e0.a(f54887a);
                }
                S s11 = (S) ((e) f10);
                if (s11 == null) {
                    s11 = pVar.invoke(Long.valueOf(s10.f54889c + 1), s10);
                    if (s10.n(s11)) {
                        if (s10.j()) {
                            s10.m();
                        }
                    }
                }
                s10 = s11;
            } else {
                return e0.a(s10);
            }
        }
    }
}
