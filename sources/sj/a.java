package sj;

import com.ironsource.b9;
import java.io.Serializable;
import org.opencv.android.LoaderCallbackInterface;
import uj.d;
/* compiled from: Color.java */
/* loaded from: classes5.dex */
public class a implements Serializable {
    public static final a A;
    public static final a B;
    public static final a C;
    public static final a D;

    /* renamed from: e  reason: collision with root package name */
    public static final a f52490e;

    /* renamed from: f  reason: collision with root package name */
    public static final a f52491f;

    /* renamed from: g  reason: collision with root package name */
    public static final a f52492g;

    /* renamed from: h  reason: collision with root package name */
    public static final a f52493h;

    /* renamed from: i  reason: collision with root package name */
    public static final a f52494i;

    /* renamed from: j  reason: collision with root package name */
    public static final a f52495j;

    /* renamed from: k  reason: collision with root package name */
    public static final a f52496k;

    /* renamed from: l  reason: collision with root package name */
    public static final a f52497l;

    /* renamed from: m  reason: collision with root package name */
    public static final a f52498m;

    /* renamed from: n  reason: collision with root package name */
    public static final a f52499n;

    /* renamed from: o  reason: collision with root package name */
    public static final a f52500o;

    /* renamed from: p  reason: collision with root package name */
    public static final a f52501p;

    /* renamed from: q  reason: collision with root package name */
    public static final a f52502q;

    /* renamed from: r  reason: collision with root package name */
    public static final a f52503r;

    /* renamed from: s  reason: collision with root package name */
    public static final a f52504s;

    /* renamed from: t  reason: collision with root package name */
    public static final a f52505t;

    /* renamed from: u  reason: collision with root package name */
    public static final a f52506u;

    /* renamed from: v  reason: collision with root package name */
    public static final a f52507v;

    /* renamed from: w  reason: collision with root package name */
    public static final a f52508w;

    /* renamed from: x  reason: collision with root package name */
    public static final a f52509x;

    /* renamed from: y  reason: collision with root package name */
    public static final a f52510y;

    /* renamed from: z  reason: collision with root package name */
    public static final a f52511z;

    /* renamed from: a  reason: collision with root package name */
    int f52512a;

    /* renamed from: b  reason: collision with root package name */
    private float[] f52513b;

    /* renamed from: c  reason: collision with root package name */
    private float[] f52514c;

    /* renamed from: d  reason: collision with root package name */
    private float f52515d;

    static {
        a aVar = new a(LoaderCallbackInterface.INIT_FAILED, LoaderCallbackInterface.INIT_FAILED, LoaderCallbackInterface.INIT_FAILED);
        f52490e = aVar;
        f52491f = aVar;
        a aVar2 = new a(192, 192, 192);
        f52492g = aVar2;
        f52493h = aVar2;
        a aVar3 = new a(128, 128, 128);
        f52494i = aVar3;
        f52495j = aVar3;
        a aVar4 = new a(64, 64, 64);
        f52496k = aVar4;
        f52497l = aVar4;
        a aVar5 = new a(0, 0, 0);
        f52498m = aVar5;
        f52499n = aVar5;
        a aVar6 = new a(LoaderCallbackInterface.INIT_FAILED, 0, 0);
        f52500o = aVar6;
        f52501p = aVar6;
        a aVar7 = new a(LoaderCallbackInterface.INIT_FAILED, 175, 175);
        f52502q = aVar7;
        f52503r = aVar7;
        a aVar8 = new a(LoaderCallbackInterface.INIT_FAILED, 200, 0);
        f52504s = aVar8;
        f52505t = aVar8;
        a aVar9 = new a(LoaderCallbackInterface.INIT_FAILED, LoaderCallbackInterface.INIT_FAILED, 0);
        f52506u = aVar9;
        f52507v = aVar9;
        a aVar10 = new a(0, LoaderCallbackInterface.INIT_FAILED, 0);
        f52508w = aVar10;
        f52509x = aVar10;
        a aVar11 = new a(LoaderCallbackInterface.INIT_FAILED, 0, LoaderCallbackInterface.INIT_FAILED);
        f52510y = aVar11;
        f52511z = aVar11;
        a aVar12 = new a(0, LoaderCallbackInterface.INIT_FAILED, LoaderCallbackInterface.INIT_FAILED);
        A = aVar12;
        B = aVar12;
        a aVar13 = new a(0, 0, LoaderCallbackInterface.INIT_FAILED);
        C = aVar13;
        D = aVar13;
    }

    public a(int i10, int i11, int i12, int i13) {
        if ((i10 & LoaderCallbackInterface.INIT_FAILED) == i10 && (i11 & LoaderCallbackInterface.INIT_FAILED) == i11 && (i12 & LoaderCallbackInterface.INIT_FAILED) == i12 && (i13 & LoaderCallbackInterface.INIT_FAILED) == i13) {
            this.f52512a = (i10 << 16) | (i11 << 8) | i12 | (i13 << 24);
            return;
        }
        throw new IllegalArgumentException(d.a("awt.109"));
    }

    public static a a(String str) {
        return new a(Integer.decode(str).intValue());
    }

    public int b() {
        return (this.f52512a >> 24) & LoaderCallbackInterface.INIT_FAILED;
    }

    public int c() {
        return this.f52512a & LoaderCallbackInterface.INIT_FAILED;
    }

    public int d() {
        return (this.f52512a >> 8) & LoaderCallbackInterface.INIT_FAILED;
    }

    public int e() {
        return this.f52512a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a) || ((a) obj).f52512a != this.f52512a) {
            return false;
        }
        return true;
    }

    public int f() {
        return (this.f52512a >> 16) & LoaderCallbackInterface.INIT_FAILED;
    }

    public int hashCode() {
        return this.f52512a;
    }

    public String toString() {
        return getClass().getName() + "[r=" + f() + ",g=" + d() + ",b=" + c() + b9.i.f23668e;
    }

    public a(int i10, int i11, int i12) {
        if ((i10 & LoaderCallbackInterface.INIT_FAILED) == i10 && (i11 & LoaderCallbackInterface.INIT_FAILED) == i11 && (i12 & LoaderCallbackInterface.INIT_FAILED) == i12) {
            this.f52512a = (i10 << 16) | (i11 << 8) | i12 | (-16777216);
            return;
        }
        throw new IllegalArgumentException(d.a("awt.109"));
    }

    public a(int i10) {
        this.f52512a = i10 | (-16777216);
    }

    public a(float f10, float f11, float f12, float f13) {
        this((int) ((f10 * 255.0f) + 0.5d), (int) ((f11 * 255.0f) + 0.5d), (int) ((f12 * 255.0f) + 0.5d), (int) ((255.0f * f13) + 0.5d));
        this.f52515d = f13;
        this.f52514c = r12;
        float[] fArr = {f10, f11, f12};
        this.f52513b = fArr;
    }
}
