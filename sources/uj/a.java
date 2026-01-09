package uj;

import java.io.Serializable;
/* compiled from: AffineTransform.java */
/* loaded from: classes5.dex */
public class a implements Cloneable, Serializable {

    /* renamed from: g  reason: collision with root package name */
    transient int f53746g = 0;

    /* renamed from: d  reason: collision with root package name */
    double f53743d = 1.0d;

    /* renamed from: a  reason: collision with root package name */
    double f53740a = 1.0d;

    /* renamed from: f  reason: collision with root package name */
    double f53745f = 0.0d;

    /* renamed from: e  reason: collision with root package name */
    double f53744e = 0.0d;

    /* renamed from: c  reason: collision with root package name */
    double f53742c = 0.0d;

    /* renamed from: b  reason: collision with root package name */
    double f53741b = 0.0d;

    public static a b(double d10, double d11) {
        a aVar = new a();
        aVar.c(d10, d11);
        return aVar;
    }

    public void a(double[] dArr) {
        dArr[0] = this.f53740a;
        dArr[1] = this.f53741b;
        dArr[2] = this.f53742c;
        dArr[3] = this.f53743d;
        if (dArr.length > 4) {
            dArr[4] = this.f53744e;
            dArr[5] = this.f53745f;
        }
    }

    public void c(double d10, double d11) {
        this.f53740a = d10;
        this.f53743d = d11;
        this.f53745f = 0.0d;
        this.f53744e = 0.0d;
        this.f53742c = 0.0d;
        this.f53741b = 0.0d;
        if (d10 == 1.0d && d11 == 1.0d) {
            this.f53746g = 0;
        } else {
            this.f53746g = -1;
        }
    }

    public Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f53740a == aVar.f53740a && this.f53742c == aVar.f53742c && this.f53744e == aVar.f53744e && this.f53741b == aVar.f53741b && this.f53743d == aVar.f53743d && this.f53745f == aVar.f53745f) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        c cVar = new c();
        cVar.a(this.f53740a);
        cVar.a(this.f53742c);
        cVar.a(this.f53744e);
        cVar.a(this.f53741b);
        cVar.a(this.f53743d);
        cVar.a(this.f53745f);
        return cVar.hashCode();
    }

    public String toString() {
        return getClass().getName() + "[[" + this.f53740a + ", " + this.f53742c + ", " + this.f53744e + "], [" + this.f53741b + ", " + this.f53743d + ", " + this.f53745f + "]]";
    }
}
