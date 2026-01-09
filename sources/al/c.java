package al;

import jk.l;
import jk.q;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.selects.TrySelectDetailedResult;
import sk.m;
import xj.e0;
import xk.g0;
/* compiled from: Select.kt */
/* loaded from: classes5.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private static final q<Object, Object, Object, Object> f541a = a.f547e;

    /* renamed from: b  reason: collision with root package name */
    private static final g0 f542b = new g0("STATE_REG");

    /* renamed from: c  reason: collision with root package name */
    private static final g0 f543c = new g0("STATE_COMPLETED");

    /* renamed from: d  reason: collision with root package name */
    private static final g0 f544d = new g0("STATE_CANCELLED");

    /* renamed from: e  reason: collision with root package name */
    private static final g0 f545e = new g0("NO_RESULT");

    /* renamed from: f  reason: collision with root package name */
    private static final g0 f546f = new g0("PARAM_CLAUSE_0");

    /* compiled from: Select.kt */
    /* loaded from: classes5.dex */
    static final class a extends s implements q {

        /* renamed from: e  reason: collision with root package name */
        public static final a f547e = new a();

        a() {
            super(3);
        }

        @Override // jk.q
        /* renamed from: a */
        public final Void invoke(Object obj, Object obj2, Object obj3) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TrySelectDetailedResult a(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        return TrySelectDetailedResult.ALREADY_SELECTED;
                    }
                    throw new IllegalStateException(("Unexpected internal result: " + i10).toString());
                }
                return TrySelectDetailedResult.CANCELLED;
            }
            return TrySelectDetailedResult.REREGISTER;
        }
        return TrySelectDetailedResult.SUCCESSFUL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean h(m<? super e0> mVar, l<? super Throwable, e0> lVar) {
        Object j10 = mVar.j(e0.f54843a, null, lVar);
        if (j10 == null) {
            return false;
        }
        mVar.A(j10);
        return true;
    }
}
