package com.ironsource;
/* loaded from: classes4.dex */
public final class e8 implements ef {

    /* renamed from: a  reason: collision with root package name */
    private final Boolean f24096a;

    /* renamed from: b  reason: collision with root package name */
    private final Integer f24097b;

    /* renamed from: c  reason: collision with root package name */
    private final m8 f24098c;

    public e8(Boolean bool, Integer num, m8 m8Var) {
        this.f24096a = bool;
        this.f24097b = num;
        this.f24098c = m8Var;
    }

    @Override // com.ironsource.ef
    public Object a() {
        ma maVar;
        Throwable e10 = xj.p.e(new na(this.f24096a).a());
        if (e10 != null) {
            return xj.p.b(xj.q.a(e10));
        }
        Boolean bool = this.f24096a;
        if (bool != null) {
            bool.booleanValue();
            maVar = new ma(this.f24096a.booleanValue());
        } else {
            maVar = null;
        }
        return xj.p.b(maVar);
    }

    @Override // com.ironsource.ef
    public Object b() {
        zo zoVar;
        Integer num;
        m8 m8Var = m8.Second;
        Throwable e10 = xj.p.e(a(m8Var));
        if (e10 != null) {
            return xj.p.b(xj.q.a(e10));
        }
        if (kotlin.jvm.internal.r.b(this.f24096a, Boolean.TRUE) && (num = this.f24097b) != null) {
            num.intValue();
            zoVar = new zo(m8Var.a(this.f24097b), null, 2, null);
        } else {
            zoVar = null;
        }
        return xj.p.b(zoVar);
    }

    @Override // com.ironsource.ef
    public Object c() {
        kt ktVar;
        Integer num;
        Throwable e10 = xj.p.e(a(this.f24098c));
        if (e10 != null) {
            return xj.p.b(xj.q.a(e10));
        }
        if (kotlin.jvm.internal.r.b(this.f24096a, Boolean.TRUE) && (num = this.f24097b) != null) {
            int intValue = num.intValue();
            m8 m8Var = this.f24098c;
            if (m8Var != null) {
                ktVar = new kt(intValue, m8Var);
                return xj.p.b(ktVar);
            }
        }
        ktVar = null;
        return xj.p.b(ktVar);
    }

    public final Boolean d() {
        return this.f24096a;
    }

    public final Integer e() {
        return this.f24097b;
    }

    public final m8 f() {
        return this.f24098c;
    }

    public /* synthetic */ e8(Boolean bool, Integer num, m8 m8Var, int i10, kotlin.jvm.internal.j jVar) {
        this(bool, (i10 & 2) != 0 ? null : num, (i10 & 4) != 0 ? null : m8Var);
    }

    private final Object a(m8 m8Var) {
        return new f8(this.f24096a, this.f24097b, m8Var).a();
    }
}
