package sj;

import com.ironsource.b9;
import java.io.Serializable;
import uj.e;
/* compiled from: Point.java */
/* loaded from: classes5.dex */
public class c extends e implements Serializable {

    /* renamed from: a  reason: collision with root package name */
    public int f52518a;

    /* renamed from: b  reason: collision with root package name */
    public int f52519b;

    public c() {
        d(0, 0);
    }

    @Override // uj.e
    public double a() {
        return this.f52518a;
    }

    @Override // uj.e
    public double b() {
        return this.f52519b;
    }

    @Override // uj.e
    public void c(double d10, double d11) {
        if (d10 < -2.147483648E9d) {
            d10 = -2.147483648E9d;
        } else if (d10 > 2.147483647E9d) {
            d10 = 2.147483647E9d;
        }
        if (d11 < -2.147483648E9d) {
            d11 = -2.147483648E9d;
        } else if (d11 > 2.147483647E9d) {
            d11 = 2.147483647E9d;
        }
        d((int) Math.round(d10), (int) Math.round(d11));
    }

    public void d(int i10, int i11) {
        this.f52518a = i10;
        this.f52519b = i11;
    }

    @Override // uj.e
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f52518a == cVar.f52518a && this.f52519b == cVar.f52519b) {
            return true;
        }
        return false;
    }

    public String toString() {
        return getClass().getName() + "[x=" + this.f52518a + ",y=" + this.f52519b + b9.i.f23668e;
    }

    public c(int i10, int i11) {
        d(i10, i11);
    }
}
