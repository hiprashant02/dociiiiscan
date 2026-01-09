package hl;
/* compiled from: Composers.kt */
/* loaded from: classes5.dex */
public final class r extends k {

    /* renamed from: c  reason: collision with root package name */
    private final boolean f44632c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(m0 writer, boolean z10) {
        super(writer);
        kotlin.jvm.internal.r.g(writer, "writer");
        this.f44632c = z10;
    }

    @Override // hl.k
    public void d(byte b10) {
        boolean z10 = this.f44632c;
        String e10 = xj.v.e(xj.v.b(b10));
        if (z10) {
            m(e10);
        } else {
            j(e10);
        }
    }

    @Override // hl.k
    public void h(int i10) {
        boolean z10 = this.f44632c;
        int b10 = xj.x.b(i10);
        if (z10) {
            m(n.a(b10));
        } else {
            j(o.a(b10));
        }
    }

    @Override // hl.k
    public void i(long j10) {
        String a10;
        String a11;
        boolean z10 = this.f44632c;
        long b10 = xj.z.b(j10);
        if (z10) {
            a11 = q.a(b10, 10);
            m(a11);
            return;
        }
        a10 = p.a(b10, 10);
        j(a10);
    }

    @Override // hl.k
    public void k(short s10) {
        boolean z10 = this.f44632c;
        String e10 = xj.c0.e(xj.c0.b(s10));
        if (z10) {
            m(e10);
        } else {
            j(e10);
        }
    }
}
