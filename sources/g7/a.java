package g7;

import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.Parcelable;
/* compiled from: ConversionRect.java */
/* loaded from: classes2.dex */
public class a implements Parcelable {
    public static final Parcelable.Creator<a> CREATOR = new C0547a();

    /* renamed from: a  reason: collision with root package name */
    protected double f43710a;

    /* renamed from: b  reason: collision with root package name */
    protected double f43711b;

    /* renamed from: c  reason: collision with root package name */
    protected double f43712c;

    /* renamed from: d  reason: collision with root package name */
    protected double f43713d;

    /* renamed from: e  reason: collision with root package name */
    protected double f43714e;

    /* renamed from: f  reason: collision with root package name */
    protected double f43715f;

    /* renamed from: g  reason: collision with root package name */
    protected double f43716g;

    /* renamed from: h  reason: collision with root package name */
    protected double f43717h;

    /* renamed from: i  reason: collision with root package name */
    protected double f43718i;

    /* compiled from: ConversionRect.java */
    /* renamed from: g7.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    class C0547a implements Parcelable.Creator<a> {
        C0547a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public a createFromParcel(Parcel parcel) {
            return new a(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public a[] newArray(int i10) {
            return new a[i10];
        }
    }

    public a() {
        this.f43710a = 0.0d;
        this.f43711b = 0.0d;
        this.f43712c = 0.0d;
        this.f43713d = 0.0d;
        this.f43714e = 0.0d;
        this.f43715f = 0.0d;
        this.f43716g = 1.0d;
        this.f43717h = 1.0d;
        this.f43718i = 1.0d;
    }

    private double a(float f10) {
        return (f10 - this.f43714e) / this.f43716g;
    }

    private float e(double d10) {
        return (float) ((d10 * this.f43716g) + this.f43714e);
    }

    private double f(float f10) {
        return (f10 - this.f43715f) / this.f43717h;
    }

    private float g(double d10) {
        return (float) ((d10 * this.f43717h) + this.f43715f);
    }

    public boolean A(double d10, double d11, double d12, double d13) {
        if (Math.abs(d10 - this.f43710a) <= 0.0010000000474974513d && Math.abs(d11 - this.f43711b) <= 0.0010000000474974513d && Math.abs(d12 - this.f43712c) <= 0.0010000000474974513d && Math.abs(d13 - this.f43713d) <= 0.0010000000474974513d) {
            return true;
        }
        return false;
    }

    public final double B() {
        return this.f43712c - this.f43710a;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (Double.compare(aVar.f43710a, this.f43710a) == 0 && Double.compare(aVar.f43711b, this.f43711b) == 0 && Double.compare(aVar.f43712c, this.f43712c) == 0 && Double.compare(aVar.f43713d, this.f43713d) == 0) {
            return true;
        }
        return false;
    }

    public final double h() {
        return (this.f43710a + this.f43712c) / 2.0d;
    }

    public int hashCode() {
        long doubleToLongBits = Double.doubleToLongBits(this.f43710a);
        long doubleToLongBits2 = Double.doubleToLongBits(this.f43711b);
        long doubleToLongBits3 = Double.doubleToLongBits(this.f43712c);
        long doubleToLongBits4 = Double.doubleToLongBits(this.f43713d);
        return (((((((int) (doubleToLongBits ^ (doubleToLongBits >>> 32))) * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)))) * 31) + ((int) (doubleToLongBits3 ^ (doubleToLongBits3 >>> 32)))) * 31) + ((int) ((doubleToLongBits4 >>> 32) ^ doubleToLongBits4));
    }

    public final double i() {
        return (this.f43711b + this.f43713d) / 2.0d;
    }

    public c j(c cVar, Rect rect) {
        p(rect);
        cVar.set(e(this.f43710a), g(this.f43711b), e(this.f43712c), g(this.f43713d));
        return cVar;
    }

    public final double l() {
        return this.f43713d - this.f43711b;
    }

    public void m(double d10, double d11, double d12, double d13) {
        this.f43710a = d10;
        this.f43711b = d11;
        this.f43712c = d12;
        this.f43713d = d13;
    }

    public void n(Rect rect, float f10, float f11, float f12, float f13) {
        p(rect);
        this.f43710a = a(f10);
        this.f43711b = f(f11);
        this.f43712c = a(f12);
        this.f43713d = f(f13);
    }

    public void o(Rect rect, RectF rectF) {
        n(rect, rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    protected void p(Rect rect) {
        double width;
        if (rect != null && rect.width() > 0 && rect.height() > 0) {
            this.f43714e = rect.left;
            this.f43715f = rect.top;
            double d10 = 1.0d;
            if (rect.width() == 0) {
                width = 1.0d;
            } else {
                width = rect.width();
            }
            this.f43716g = width;
            if (rect.height() != 0) {
                d10 = rect.height();
            }
            this.f43717h = d10;
            this.f43718i = rect.width() / rect.height();
        }
    }

    public String toString() {
        return "RelativeRect(" + this.f43710a + ", " + this.f43711b + ", " + this.f43712c + ", " + this.f43713d + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i10) {
        parcel.writeSerializable(Double.valueOf(this.f43710a));
        parcel.writeSerializable(Double.valueOf(this.f43711b));
        parcel.writeSerializable(Double.valueOf(this.f43712c));
        parcel.writeSerializable(Double.valueOf(this.f43713d));
        parcel.writeSerializable(Double.valueOf(this.f43714e));
        parcel.writeSerializable(Double.valueOf(this.f43715f));
        parcel.writeSerializable(Double.valueOf(this.f43716g));
        parcel.writeSerializable(Double.valueOf(this.f43717h));
        parcel.writeSerializable(Double.valueOf(this.f43718i));
    }

    public boolean z(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        if (Math.abs(aVar.f43710a - this.f43710a) <= 0.0010000000474974513d && Math.abs(aVar.f43711b - this.f43711b) <= 0.0010000000474974513d && Math.abs(aVar.f43712c - this.f43712c) <= 0.0010000000474974513d && Math.abs(aVar.f43713d - this.f43713d) <= 0.0010000000474974513d) {
            return true;
        }
        return false;
    }

    public a(double d10, double d11, double d12, double d13, double d14) {
        this.f43714e = 0.0d;
        this.f43715f = 0.0d;
        this.f43716g = 1.0d;
        this.f43717h = 1.0d;
        this.f43710a = d10;
        this.f43711b = d11;
        this.f43712c = d12;
        this.f43713d = d13;
        this.f43718i = d14;
    }

    protected a(Parcel parcel) {
        this.f43710a = 0.0d;
        this.f43711b = 0.0d;
        this.f43712c = 0.0d;
        this.f43713d = 0.0d;
        this.f43714e = 0.0d;
        this.f43715f = 0.0d;
        this.f43716g = 1.0d;
        this.f43717h = 1.0d;
        this.f43718i = 1.0d;
        this.f43710a = ((Double) parcel.readSerializable()).doubleValue();
        this.f43711b = ((Double) parcel.readSerializable()).doubleValue();
        this.f43712c = ((Double) parcel.readSerializable()).doubleValue();
        this.f43713d = ((Double) parcel.readSerializable()).doubleValue();
        this.f43714e = ((Double) parcel.readSerializable()).doubleValue();
        this.f43715f = ((Double) parcel.readSerializable()).doubleValue();
        this.f43716g = ((Double) parcel.readSerializable()).doubleValue();
        this.f43717h = ((Double) parcel.readSerializable()).doubleValue();
        this.f43718i = ((Double) parcel.readSerializable()).doubleValue();
    }
}
