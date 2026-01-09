package uj;

import com.ironsource.b9;
/* compiled from: Point2D.java */
/* loaded from: classes5.dex */
public abstract class e implements Cloneable {

    /* compiled from: Point2D.java */
    /* loaded from: classes5.dex */
    public static class a extends e {

        /* renamed from: a  reason: collision with root package name */
        public double f53749a;

        /* renamed from: b  reason: collision with root package name */
        public double f53750b;

        public a(double d10, double d11) {
            this.f53749a = d10;
            this.f53750b = d11;
        }

        @Override // uj.e
        public double a() {
            return this.f53749a;
        }

        @Override // uj.e
        public double b() {
            return this.f53750b;
        }

        @Override // uj.e
        public void c(double d10, double d11) {
            this.f53749a = d10;
            this.f53750b = d11;
        }

        public String toString() {
            return getClass().getName() + "[x=" + this.f53749a + ",y=" + this.f53750b + b9.i.f23668e;
        }
    }

    public abstract double a();

    public abstract double b();

    public abstract void c(double d10, double d11);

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
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (a() == eVar.a() && b() == eVar.b()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        c cVar = new c();
        cVar.a(a());
        cVar.a(b());
        return cVar.hashCode();
    }
}
