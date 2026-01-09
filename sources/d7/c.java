package d7;

import com.cv.lufick.common.helper.r2;
import com.cv.lufick.editor.helper.Native;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
/* compiled from: GDLCanvasObject.java */
/* loaded from: classes2.dex */
public class c extends b {

    /* renamed from: n  reason: collision with root package name */
    public static final float[] f41370n = {-1.0f, 1.0f, 0.0f, 1.0f, 0.0f, 1.0f, -1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, -1.0f, 1.0f, 0.0f, 1.0f, 0.0f};

    /* renamed from: e  reason: collision with root package name */
    private final boolean f41371e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f41372f;

    /* renamed from: g  reason: collision with root package name */
    private int f41373g;

    /* renamed from: h  reason: collision with root package name */
    private int f41374h;

    /* renamed from: i  reason: collision with root package name */
    private boolean f41375i;

    /* renamed from: j  reason: collision with root package name */
    private FloatBuffer f41376j;

    /* renamed from: k  reason: collision with root package name */
    private int f41377k;

    /* renamed from: l  reason: collision with root package name */
    private int f41378l;

    /* renamed from: m  reason: collision with root package name */
    private int f41379m;

    public c() {
        this(false);
    }

    private void h() {
        Native.b(this.f41373g, this.f41375i, this.f41376j, this.f41371e);
        this.f41375i = false;
    }

    private void k(float[] fArr) {
        int i10;
        this.f41372f = false;
        FloatBuffer floatBuffer = this.f41376j;
        if (floatBuffer != null) {
            i10 = floatBuffer.capacity();
        } else {
            i10 = -1;
        }
        if (fArr.length != i10) {
            floatBuffer = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.f41375i = true;
        }
        floatBuffer.put(fArr).position(0);
        this.f41376j = floatBuffer;
    }

    private void l(float[] fArr, float[] fArr2, float[] fArr3) {
        int i10;
        this.f41374h = fArr.length;
        this.f41372f = true;
        FloatBuffer floatBuffer = this.f41376j;
        if (floatBuffer != null) {
            i10 = floatBuffer.capacity();
        } else {
            i10 = -1;
        }
        int i11 = this.f41374h;
        if (i11 * 3 != i10) {
            floatBuffer = ByteBuffer.allocateDirect(i11 * 3 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.f41375i = true;
        }
        floatBuffer.position(0);
        floatBuffer.put(fArr).put(fArr2).put(fArr3).position(0);
        this.f41376j = floatBuffer;
    }

    @Override // d7.b
    protected void c() {
        Native.i(this.f41373g);
        this.f41373g = 0;
    }

    public void g() {
        if (this.f41373g == 0) {
            this.f41373g = Native.w();
            h();
        }
    }

    public void i() {
        int i10 = this.f41373g;
        if (i10 != 0) {
            Native.m(i10, this.f41377k, this.f41378l, this.f41379m);
        }
    }

    public void j(e eVar) {
        eVar.o();
        g();
        if (this.f41377k == -1) {
            this.f41377k = eVar.i("a_Pos");
            this.f41378l = eVar.i("a_tCoord");
            this.f41379m = eVar.i("a_bgTCoord");
        }
        Native.r(this.f41373g, this.f41372f, this.f41374h, this.f41377k, this.f41378l, this.f41379m);
    }

    public void m(float[] fArr, float[] fArr2, float[] fArr3) {
        if (this.f41371e) {
            r2.o("GDL", "fixed GDLCanvasObject changing " + r2.h());
            this.f41375i = true;
        }
        g();
        l(fArr, fArr2, fArr3);
        h();
    }

    public c(float[] fArr, boolean z10) {
        this.f41372f = false;
        this.f41373g = 0;
        this.f41374h = 0;
        this.f41375i = true;
        this.f41377k = -1;
        this.f41378l = -1;
        this.f41379m = -1;
        this.f41371e = z10;
        k(fArr);
    }

    public c(boolean z10) {
        this.f41372f = false;
        this.f41373g = 0;
        this.f41374h = 0;
        this.f41375i = true;
        this.f41377k = -1;
        this.f41378l = -1;
        this.f41379m = -1;
        this.f41371e = z10;
        k(f41370n);
    }
}
