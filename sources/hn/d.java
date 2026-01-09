package hn;

import java.math.BigInteger;
/* loaded from: classes5.dex */
class d implements f {

    /* renamed from: a  reason: collision with root package name */
    protected final a f44675a;

    /* renamed from: b  reason: collision with root package name */
    protected final e f44676b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(a aVar, e eVar) {
        this.f44675a = aVar;
        this.f44676b = eVar;
    }

    @Override // hn.a
    public int a() {
        return this.f44675a.a() * this.f44676b.a();
    }

    @Override // hn.a
    public BigInteger b() {
        return this.f44675a.b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f44675a.equals(dVar.f44675a) && this.f44676b.equals(dVar.f44676b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.f44675a.hashCode() ^ oo.d.b(this.f44676b.hashCode(), 16);
    }
}
