package sl;

import km.u;
import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.e;
import org.bouncycastle.asn1.k1;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.q;
import org.bouncycastle.asn1.r;
import org.bouncycastle.asn1.r1;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class d extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private final q f52652a;

    /* renamed from: b  reason: collision with root package name */
    private final u f52653b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f52654c;

    private d(w wVar) {
        if (wVar.size() == 2) {
            this.f52652a = q.x(wVar.v(0));
            this.f52654c = r.s(wVar.v(1)).u();
            this.f52653b = null;
        } else if (wVar.size() == 3) {
            this.f52652a = q.x(wVar.v(0));
            this.f52653b = u.j(b0.z(wVar.v(1)), false);
            this.f52654c = r.s(wVar.v(2)).u();
        } else {
            throw new IllegalArgumentException("unknown sequence length: " + wVar.size());
        }
    }

    public static d j(b0 b0Var, boolean z10) {
        return new d(w.u(b0Var, z10));
    }

    @Override // ol.d, ol.c
    public t d() {
        e eVar = new e(3);
        eVar.a(this.f52652a);
        u uVar = this.f52653b;
        if (uVar != null) {
            eVar.a(new r1(false, 0, uVar));
        }
        eVar.a(new k1(this.f52654c));
        return new o1(eVar);
    }

    public q h() {
        return this.f52652a;
    }

    public u i() {
        return this.f52653b;
    }

    public byte[] k() {
        return oo.a.e(this.f52654c);
    }
}
