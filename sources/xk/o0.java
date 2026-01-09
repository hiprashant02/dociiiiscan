package xk;

import sk.i2;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ThreadContext.kt */
/* loaded from: classes5.dex */
public final class o0 {

    /* renamed from: a  reason: collision with root package name */
    public final bk.i f54925a;

    /* renamed from: b  reason: collision with root package name */
    private final Object[] f54926b;

    /* renamed from: c  reason: collision with root package name */
    private final i2<Object>[] f54927c;

    /* renamed from: d  reason: collision with root package name */
    private int f54928d;

    public o0(bk.i iVar, int i10) {
        this.f54925a = iVar;
        this.f54926b = new Object[i10];
        this.f54927c = new i2[i10];
    }

    public final void a(i2<?> i2Var, Object obj) {
        Object[] objArr = this.f54926b;
        int i10 = this.f54928d;
        objArr[i10] = obj;
        i2<Object>[] i2VarArr = this.f54927c;
        this.f54928d = i10 + 1;
        kotlin.jvm.internal.r.e(i2Var, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        i2VarArr[i10] = i2Var;
    }

    public final void b(bk.i iVar) {
        int length = this.f54927c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i10 = length - 1;
            i2<Object> i2Var = this.f54927c[length];
            kotlin.jvm.internal.r.d(i2Var);
            i2Var.v(iVar, this.f54926b[length]);
            if (i10 >= 0) {
                length = i10;
            } else {
                return;
            }
        }
    }
}
