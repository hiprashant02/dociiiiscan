package c7;

import com.cv.lufick.common.helper.r2;
import com.cv.lufick.editor.helper.Native;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
/* compiled from: GDLObjectShape.java */
/* loaded from: classes2.dex */
public class d extends d7.b {

    /* renamed from: m  reason: collision with root package name */
    public static final float[] f7956m = {-1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f};

    /* renamed from: n  reason: collision with root package name */
    public static final float[] f7957n = {0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f};

    /* renamed from: o  reason: collision with root package name */
    public static final float[] f7958o = {-1.0f, 1.0f, 0.0f, 1.0f, -1.0f, -1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, -1.0f, 1.0f, 0.0f};

    /* renamed from: p  reason: collision with root package name */
    public static final float[] f7959p = {-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f};

    /* renamed from: q  reason: collision with root package name */
    public static final float[] f7960q = {-1.0f, 1.0f, 0.0f, 0.0f, -1.0f, -1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f, -1.0f, 1.0f, 1.0f};

    /* renamed from: r  reason: collision with root package name */
    public static final float[] f7961r = {-1.0f, 1.0f, 1.0f, 0.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f};

    /* renamed from: s  reason: collision with root package name */
    public static final float[] f7962s = {-1.0f, 1.0f, 1.0f, 1.0f, -1.0f, -1.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, -1.0f, 0.0f, 0.0f};

    /* renamed from: e  reason: collision with root package name */
    private final boolean f7963e;

    /* renamed from: j  reason: collision with root package name */
    private FloatBuffer f7968j;

    /* renamed from: f  reason: collision with root package name */
    private boolean f7964f = false;

    /* renamed from: g  reason: collision with root package name */
    private int f7965g = 0;

    /* renamed from: h  reason: collision with root package name */
    private int f7966h = 0;

    /* renamed from: i  reason: collision with root package name */
    private boolean f7967i = true;

    /* renamed from: k  reason: collision with root package name */
    private int f7969k = -1;

    /* renamed from: l  reason: collision with root package name */
    private int f7970l = -1;

    public d(float[] fArr, boolean z10) {
        this.f7963e = z10;
        n(fArr);
    }

    private void h() {
        Native.d(this.f7965g, this.f7967i, this.f7968j, this.f7963e);
        this.f7967i = false;
    }

    public static void k(float[] fArr, float f10, float f11) {
        int i10 = 0;
        int i11 = 1;
        while (i10 < fArr.length) {
            fArr[i10] = fArr[i10] / f10;
            fArr[i11] = 1.0f - (fArr[i11] / f11);
            i10 += 2;
            i11 += 2;
        }
    }

    public static void l(float[] fArr, g7.c cVar) {
        float f10 = -cVar.o();
        float f11 = -cVar.B();
        float width = cVar.width();
        float height = cVar.height();
        int i10 = 0;
        int i11 = 1;
        while (i10 < fArr.length) {
            fArr[i10] = (fArr[i10] + f10) / width;
            fArr[i11] = 1.0f - ((fArr[i11] + f11) / height);
            i10 += 2;
            i11 += 2;
        }
    }

    public static void m(float[] fArr, float f10, float f11) {
        int i10 = 0;
        int i11 = 1;
        while (i10 < fArr.length) {
            float f12 = fArr[i10];
            fArr[i10] = ((f12 + f12) / f10) - 1.0f;
            float f13 = fArr[i11];
            fArr[i11] = 1.0f - ((f13 + f13) / f11);
            i10 += 2;
            i11 += 2;
        }
    }

    private void n(float[] fArr) {
        int i10;
        this.f7964f = false;
        FloatBuffer floatBuffer = this.f7968j;
        if (floatBuffer != null) {
            i10 = floatBuffer.capacity();
        } else {
            i10 = -1;
        }
        if (fArr.length != i10) {
            floatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.f7967i = true;
        }
        floatBuffer.put(fArr).position(0);
        this.f7968j = floatBuffer;
    }

    private void o(float[] fArr, float[] fArr2) {
        int i10;
        this.f7966h = fArr.length;
        this.f7964f = true;
        FloatBuffer floatBuffer = this.f7968j;
        if (floatBuffer != null) {
            i10 = floatBuffer.capacity();
        } else {
            i10 = -1;
        }
        int i11 = this.f7966h;
        if (i11 + i11 != i10) {
            floatBuffer = ByteBuffer.allocateDirect((i11 + i11) * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.f7967i = true;
        }
        floatBuffer.position(0);
        floatBuffer.put(fArr).put(fArr2).position(0);
        this.f7968j = floatBuffer;
    }

    @Override // d7.b
    protected void c() {
        Native.i(this.f7965g);
        this.f7965g = 0;
    }

    public void g() {
        if (this.f7965g == 0) {
            this.f7965g = Native.w();
            h();
        }
    }

    public void i() {
        int i10 = this.f7965g;
        if (i10 != 0) {
            Native.n(i10, this.f7969k, this.f7970l);
        }
    }

    public void j(d7.e eVar) {
        eVar.o();
        g();
        if (this.f7969k == -1) {
            this.f7969k = eVar.i("a_Pos");
            this.f7970l = eVar.i("a_tCoord");
        }
        Native.s(this.f7965g, this.f7964f, this.f7966h, this.f7969k, this.f7970l);
    }

    public void p(float[] fArr, float[] fArr2) {
        if (this.f7963e) {
            r2.o("GDL", "fixed GDLCanvasObject changing " + r2.h());
            this.f7967i = true;
        }
        g();
        o(fArr, fArr2);
        h();
    }

    public d(float[] fArr, float[] fArr2, boolean z10) {
        this.f7963e = z10;
        o(fArr, fArr2);
    }

    public d(boolean z10) {
        this.f7963e = z10;
        n(f7958o);
    }
}
