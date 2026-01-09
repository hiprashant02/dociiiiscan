package vo;
/* compiled from: Point.java */
/* loaded from: classes5.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    public double f54030a;

    /* renamed from: b  reason: collision with root package name */
    public double f54031b;

    public c(double d10, double d11) {
        this.f54030a = d10;
        this.f54031b = d11;
    }

    /* renamed from: a */
    public c clone() {
        return new c(this.f54030a, this.f54031b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f54030a == cVar.f54030a && this.f54031b == cVar.f54031b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f54030a);
        long doubleToLongBits2 = Double.doubleToLongBits(this.f54031b);
        return ((((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) + 31) * 31) + ((int) ((doubleToLongBits2 >>> 32) ^ doubleToLongBits2));
    }

    public String toString() {
        return "{" + this.f54030a + ", " + this.f54031b + "}";
    }

    public c() {
        this(0.0d, 0.0d);
    }
}
