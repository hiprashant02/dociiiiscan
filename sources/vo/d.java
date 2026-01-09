package vo;

import com.ironsource.b9;
import java.util.Arrays;
/* compiled from: Scalar.java */
/* loaded from: classes5.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public double[] f54032a;

    public d(double d10, double d11, double d12, double d13) {
        this.f54032a = new double[]{d10, d11, d12, d13};
    }

    public static d a(double d10) {
        return new d(d10, d10, d10, d10);
    }

    /* renamed from: b */
    public d clone() {
        return new d(this.f54032a);
    }

    public void c(double[] dArr) {
        double d10;
        double d11;
        double d12;
        double d13 = 0.0d;
        if (dArr != null) {
            double[] dArr2 = this.f54032a;
            if (dArr.length > 0) {
                d10 = dArr[0];
            } else {
                d10 = 0.0d;
            }
            dArr2[0] = d10;
            if (dArr.length > 1) {
                d11 = dArr[1];
            } else {
                d11 = 0.0d;
            }
            dArr2[1] = d11;
            if (dArr.length > 2) {
                d12 = dArr[2];
            } else {
                d12 = 0.0d;
            }
            dArr2[2] = d12;
            if (dArr.length > 3) {
                d13 = dArr[3];
            }
            dArr2[3] = d13;
            return;
        }
        double[] dArr3 = this.f54032a;
        dArr3[3] = 0.0d;
        dArr3[2] = 0.0d;
        dArr3[1] = 0.0d;
        dArr3[0] = 0.0d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof d) && Arrays.equals(this.f54032a, ((d) obj).f54032a)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return 31 + Arrays.hashCode(this.f54032a);
    }

    public String toString() {
        return b9.i.f23666d + this.f54032a[0] + ", " + this.f54032a[1] + ", " + this.f54032a[2] + ", " + this.f54032a[3] + b9.i.f23668e;
    }

    public d(double[] dArr) {
        if (dArr != null && dArr.length == 4) {
            this.f54032a = (double[]) dArr.clone();
            return;
        }
        this.f54032a = new double[4];
        c(dArr);
    }
}
