package im;

import java.util.Enumeration;
import org.bouncycastle.asn1.b0;
import org.bouncycastle.asn1.o1;
import org.bouncycastle.asn1.t;
import org.bouncycastle.asn1.w;
/* loaded from: classes5.dex */
public class c extends ol.d implements ol.b {

    /* renamed from: f  reason: collision with root package name */
    private static d f45189f = jm.b.Q;

    /* renamed from: a  reason: collision with root package name */
    private boolean f45190a;

    /* renamed from: b  reason: collision with root package name */
    private int f45191b;

    /* renamed from: c  reason: collision with root package name */
    private d f45192c;

    /* renamed from: d  reason: collision with root package name */
    private b[] f45193d;

    /* renamed from: e  reason: collision with root package name */
    private o1 f45194e;

    private c(d dVar, w wVar) {
        this.f45192c = dVar;
        this.f45193d = new b[wVar.size()];
        Enumeration w10 = wVar.w();
        boolean z10 = true;
        int i10 = 0;
        while (w10.hasMoreElements()) {
            Object nextElement = w10.nextElement();
            b i11 = b.i(nextElement);
            z10 &= i11 == nextElement;
            this.f45193d[i10] = i11;
            i10++;
        }
        this.f45194e = z10 ? o1.C(wVar) : new o1(this.f45193d);
    }

    public static c h(Object obj) {
        if (obj instanceof c) {
            return (c) obj;
        }
        if (obj != null) {
            return new c(w.t(obj));
        }
        return null;
    }

    public static c i(b0 b0Var, boolean z10) {
        return h(w.u(b0Var, true));
    }

    @Override // ol.d, ol.c
    public t d() {
        return this.f45194e;
    }

    @Override // ol.d
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c) && !(obj instanceof w)) {
            return false;
        }
        if (d().n(((ol.c) obj).d())) {
            return true;
        }
        try {
            return this.f45192c.c(this, new c(w.t(((ol.c) obj).d())));
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // ol.d
    public int hashCode() {
        if (this.f45190a) {
            return this.f45191b;
        }
        this.f45190a = true;
        int a10 = this.f45192c.a(this);
        this.f45191b = a10;
        return a10;
    }

    public b[] j() {
        return (b[]) this.f45193d.clone();
    }

    public String toString() {
        return this.f45192c.b(this);
    }

    private c(w wVar) {
        this(f45189f, wVar);
    }
}
