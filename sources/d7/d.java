package d7;

import com.cv.lufick.editor.helper.Native;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
/* compiled from: GDLCanvasParticles.java */
/* loaded from: classes2.dex */
public class d extends b {

    /* renamed from: h  reason: collision with root package name */
    private FloatBuffer f41383h;

    /* renamed from: e  reason: collision with root package name */
    private int f41380e = 0;

    /* renamed from: f  reason: collision with root package name */
    private int f41381f = 0;

    /* renamed from: g  reason: collision with root package name */
    private boolean f41382g = true;

    /* renamed from: i  reason: collision with root package name */
    private int f41384i = -1;

    /* renamed from: j  reason: collision with root package name */
    private int f41385j = -1;

    public d() {
        m(new float[0]);
    }

    private void h() {
        Native.c(this.f41380e, this.f41381f, this.f41383h, this.f41382g);
        this.f41382g = false;
    }

    private void l(l7.d dVar) {
        int i10;
        if (this.f41381f != dVar.o()) {
            this.f41382g = true;
        }
        this.f41381f = dVar.o();
        FloatBuffer floatBuffer = this.f41383h;
        if (floatBuffer != null) {
            i10 = floatBuffer.capacity();
        } else {
            i10 = -1;
        }
        int i11 = this.f41381f;
        if (i11 > i10) {
            floatBuffer = ByteBuffer.allocateDirect(i11 * 2 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.f41382g = true;
        }
        floatBuffer.limit(this.f41381f);
        floatBuffer.put(dVar.n(), 0, this.f41381f).position(0);
        this.f41383h = floatBuffer;
    }

    private void m(float[] fArr) {
        int i10;
        if (this.f41381f != fArr.length) {
            this.f41382g = true;
        }
        this.f41381f = fArr.length;
        FloatBuffer floatBuffer = this.f41383h;
        if (floatBuffer != null) {
            i10 = floatBuffer.capacity();
        } else {
            i10 = -1;
        }
        if (fArr.length > i10) {
            floatBuffer = ByteBuffer.allocateDirect(fArr.length * 2 * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.f41382g = true;
        }
        floatBuffer.limit(this.f41381f);
        floatBuffer.put(fArr).position(0);
        this.f41383h = floatBuffer;
    }

    @Override // d7.b
    protected void c() {
        Native.i(this.f41380e);
        this.f41380e = 0;
    }

    public void g() {
        if (this.f41380e == 0) {
            this.f41380e = Native.w();
            h();
        }
    }

    public void i() {
        int i10 = this.f41380e;
        if (i10 != 0) {
            Native.o(i10, this.f41384i);
        }
    }

    public void j() {
        Native.q(this.f41381f);
    }

    public void k(e eVar) {
        eVar.o();
        g();
        if (this.f41384i == -1) {
            this.f41384i = eVar.i("a_Pos");
        }
        Native.t(this.f41380e, this.f41384i, this.f41385j, this.f41381f);
    }

    public void n(l7.d dVar) {
        g();
        l(dVar);
        h();
    }
}
