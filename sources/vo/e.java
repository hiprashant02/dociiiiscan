package vo;
/* compiled from: Size.java */
/* loaded from: classes5.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public double f54033a;

    /* renamed from: b  reason: collision with root package name */
    public double f54034b;

    public e(double d10, double d11) {
        this.f54033a = d10;
        this.f54034b = d11;
    }

    /* renamed from: a */
    public e clone() {
        return new e(this.f54033a, this.f54034b);
    }

    public void b(double[] dArr) {
        double d10;
        double d11 = 0.0d;
        if (dArr != null) {
            if (dArr.length > 0) {
                d10 = dArr[0];
            } else {
                d10 = 0.0d;
            }
            this.f54033a = d10;
            if (dArr.length > 1) {
                d11 = dArr[1];
            }
            this.f54034b = d11;
            return;
        }
        this.f54033a = 0.0d;
        this.f54034b = 0.0d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (this.f54033a == eVar.f54033a && this.f54034b == eVar.f54034b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f54034b);
        long doubleToLongBits2 = Double.doubleToLongBits(this.f54033a);
        return ((((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) + 31) * 31) + ((int) ((doubleToLongBits2 >>> 32) ^ doubleToLongBits2));
    }

    public String toString() {
        return ((int) this.f54033a) + "x" + ((int) this.f54034b);
    }

    public e() {
        this(0.0d, 0.0d);
    }

    public e(double[] dArr) {
        b(dArr);
    }
}
