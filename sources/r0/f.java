package r0;

import com.ironsource.b9;
import java.lang.reflect.Array;
import java.text.DecimalFormat;
/* compiled from: TimeCycleSplineSet.java */
/* loaded from: classes.dex */
public abstract class f {

    /* renamed from: a  reason: collision with root package name */
    protected a f51299a;

    /* renamed from: e  reason: collision with root package name */
    protected int f51303e;

    /* renamed from: f  reason: collision with root package name */
    protected String f51304f;

    /* renamed from: i  reason: collision with root package name */
    protected long f51307i;

    /* renamed from: b  reason: collision with root package name */
    protected int f51300b = 0;

    /* renamed from: c  reason: collision with root package name */
    protected int[] f51301c = new int[10];

    /* renamed from: d  reason: collision with root package name */
    protected float[][] f51302d = (float[][]) Array.newInstance(Float.TYPE, 10, 3);

    /* renamed from: g  reason: collision with root package name */
    protected float[] f51305g = new float[3];

    /* renamed from: h  reason: collision with root package name */
    protected boolean f51306h = false;

    /* renamed from: j  reason: collision with root package name */
    protected float f51308j = Float.NaN;

    public String toString() {
        String str = this.f51304f;
        DecimalFormat decimalFormat = new DecimalFormat("##.##");
        for (int i10 = 0; i10 < this.f51303e; i10++) {
            str = str + b9.i.f23666d + this.f51301c[i10] + " , " + decimalFormat.format(this.f51302d[i10]) + "] ";
        }
        return str;
    }
}
