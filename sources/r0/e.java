package r0;

import com.ironsource.b9;
import java.text.DecimalFormat;
/* compiled from: SplineSet.java */
/* loaded from: classes.dex */
public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    protected a f51294a;

    /* renamed from: b  reason: collision with root package name */
    protected int[] f51295b = new int[10];

    /* renamed from: c  reason: collision with root package name */
    protected float[] f51296c = new float[10];

    /* renamed from: d  reason: collision with root package name */
    private int f51297d;

    /* renamed from: e  reason: collision with root package name */
    private String f51298e;

    public float a(float f10) {
        return (float) this.f51294a.a(f10, 0);
    }

    public String toString() {
        String str = this.f51298e;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i10 = 0; i10 < this.f51297d; i10++) {
            str = str + b9.i.f23666d + this.f51295b[i10] + " , " + decimalFormat.format(this.f51296c[i10]) + "] ";
        }
        return str;
    }
}
