package xk;

import kotlinx.coroutines.internal.UndeliveredElementException;
/*  JADX ERROR: JadxRuntimeException in pass: ClassModifier
    jadx.core.utils.exceptions.JadxRuntimeException: Not class type: E
    	at jadx.core.dex.info.ClassInfo.checkClassType(ClassInfo.java:53)
    	at jadx.core.dex.info.ClassInfo.fromType(ClassInfo.java:31)
    	at jadx.core.dex.visitors.ClassModifier.removeSyntheticFields(ClassModifier.java:83)
    	at jadx.core.dex.visitors.ClassModifier.visit(ClassModifier.java:61)
    	at jadx.core.dex.visitors.ClassModifier.visit(ClassModifier.java:55)
    */
/* compiled from: OnUndeliveredElement.kt */
/* loaded from: classes5.dex */
public final class y {

    /* compiled from: OnUndeliveredElement.kt */
    /* loaded from: classes5.dex */
    static final class a extends kotlin.jvm.internal.s implements jk.l<Throwable, xj.e0> {

        /* renamed from: e  reason: collision with root package name */
        final /* synthetic */ jk.l<E, xj.e0> f54951e;

        /* renamed from: f  reason: collision with root package name */
        final /* synthetic */ E f54952f;

        /* renamed from: g  reason: collision with root package name */
        final /* synthetic */ bk.i f54953g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(jk.l<? super E, xj.e0> lVar, E e10, bk.i iVar) {
            super(1);
            this.f54951e = lVar;
            this.f54952f = e10;
            this.f54953g = iVar;
        }

        public final void b(Throwable th2) {
            y.b(this.f54951e, this.f54952f, this.f54953g);
        }

        @Override // jk.l
        public /* bridge */ /* synthetic */ xj.e0 invoke(Throwable th2) {
            b(th2);
            return xj.e0.f54843a;
        }
    }

    public static final <E> jk.l<Throwable, xj.e0> a(jk.l<? super E, xj.e0> lVar, E e10, bk.i iVar) {
        return new a(lVar, e10, iVar);
    }

    public static final <E> void b(jk.l<? super E, xj.e0> lVar, E e10, bk.i iVar) {
        UndeliveredElementException c10 = c(lVar, e10, null);
        if (c10 != null) {
            sk.f0.a(iVar, c10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <E> UndeliveredElementException c(jk.l<? super E, xj.e0> lVar, E e10, UndeliveredElementException undeliveredElementException) {
        try {
            lVar.invoke(e10);
        } catch (Throwable th2) {
            if (undeliveredElementException != null && undeliveredElementException.getCause() != th2) {
                xj.f.a(undeliveredElementException, th2);
            } else {
                return new UndeliveredElementException("Exception in undelivered element handler for " + e10, th2);
            }
        }
        return undeliveredElementException;
    }

    public static /* synthetic */ UndeliveredElementException d(jk.l lVar, Object obj, UndeliveredElementException undeliveredElementException, int i10, Object obj2) {
        if ((i10 & 2) != 0) {
            undeliveredElementException = null;
        }
        return c(lVar, obj, undeliveredElementException);
    }
}
