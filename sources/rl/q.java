package rl;

import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class q extends ol.d {

    /* renamed from: a  reason: collision with root package name */
    private h f52018a;

    /* renamed from: b  reason: collision with root package name */
    private org.bouncycastle.asn1.r f52019b;

    private q(w wVar) {
        this.f52018a = h.h(wVar.v(0));
        this.f52019b = (org.bouncycastle.asn1.r) wVar.v(1);
    }

    public static q j(Object obj) {
        if (obj instanceof q) {
            return (q) obj;
        }
        if (obj != null) {
            return new q(w.t(obj));
        }
        return null;
    }

    @Override // ol.d, ol.c
    public org.bouncycastle.asn1.t d() {
        org.bouncycastle.asn1.e eVar = new org.bouncycastle.asn1.e(2);
        eVar.a(this.f52018a);
        eVar.a(this.f52019b);
        return new o1(eVar);
    }

    public org.bouncycastle.asn1.r h() {
        return this.f52019b;
    }

    public h i() {
        return this.f52018a;
    }
}
