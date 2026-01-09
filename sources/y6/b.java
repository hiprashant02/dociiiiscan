package y6;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import com.cv.lufick.common.helper.AppNative;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.editor.helper.Native;
/* compiled from: GDLFBText.java */
/* loaded from: classes2.dex */
public class b extends x6.a {

    /* renamed from: o  reason: collision with root package name */
    private int f55165o;

    /* renamed from: p  reason: collision with root package name */
    private int f55166p;

    /* renamed from: q  reason: collision with root package name */
    private int f55167q;

    /* renamed from: r  reason: collision with root package name */
    private int f55168r;

    public b(int i10, int i11) {
        this(0, 0, i10, i11);
    }

    public static int[] B(int i10, int i11, int i12, int i13) {
        int max = Math.max(i10, 0);
        int max2 = Math.max(i11, 0);
        int min = Math.min(2, i12);
        int min2 = Math.min(2, i13);
        w6.a aVar = new w6.a(min, min2);
        Native.I(0, i12, i13, aVar.b().position(0), max, max2, min, min2);
        return aVar.c();
    }

    public static Bitmap C(int i10, int i11, int i12, int i13, int i14, int i15) {
        int max = Math.max(i10, 0);
        int max2 = Math.max(i11, 0);
        int min = Math.min(i12, i14);
        int min2 = Math.min(i13, i15);
        w6.a aVar = new w6.a(min, min2);
        Native.I(0, i14, i15, aVar.b().position(0), max, max2, min, min2);
        return aVar.a();
    }

    public boolean A(int i10, int i11) {
        if (this.f55167q == i10 && this.f55168r == i11) {
            return false;
        }
        this.f55167q = i10;
        this.f55168r = i11;
        Native.g(this.f55166p);
        u(this.f54650j, this.f54651k, this.f54652l, this.f54653m);
        return true;
    }

    public Bitmap D(int i10) {
        w4.v("Exporting img: Creating empty bitmap for read:Width: " + this.f55167q + " Height: " + this.f55168r);
        Bitmap createBitmap = Bitmap.createBitmap(this.f55167q, this.f55168r, Bitmap.Config.ARGB_8888);
        long currentTimeMillis = System.currentTimeMillis();
        GLES20.glBindFramebuffer(36160, this.f55165o);
        GLES20.glViewport(0, 0, this.f55167q, this.f55168r);
        GLES20.glFinish();
        AppNative.readPixelsFromTexture(createBitmap, i10);
        GLES20.glBindFramebuffer(36160, 0);
        d7.b.e();
        r2.o("gulshan", "Read pixels time:" + (System.currentTimeMillis() - currentTimeMillis));
        return createBitmap;
    }

    public boolean E() {
        if (this.f54646f == 0) {
            return true;
        }
        return false;
    }

    public void F() {
        H(true, true);
    }

    public void G(boolean z10) {
        H(z10, true);
    }

    public void H(boolean z10, boolean z11) {
        g();
        Native.M(z10, this.f55165o, this.f55167q, this.f55168r, z11);
    }

    public void I() {
        Native.N(m(), this.f54646f);
        w();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // x6.a, d7.b
    public void c() {
        GLES20.glBindFramebuffer(36160, 0);
        GLES20.glDeleteFramebuffers(1, new int[]{this.f55165o}, 0);
        GLES20.glBindRenderbuffer(36161, 0);
        GLES20.glDeleteRenderbuffers(1, new int[]{this.f55166p}, 0);
        super.c();
    }

    @Override // x6.a
    public void h(int i10, int i11) {
        g();
        Native.a(i10, i11, m(), this.f54646f);
    }

    @Override // x6.a
    public int l() {
        return this.f55168r;
    }

    @Override // x6.a
    public int n() {
        return this.f55167q;
    }

    @Override // x6.a
    public boolean p() {
        return false;
    }

    @Override // x6.a
    public void s(int i10) {
        this.f55165o = Native.x();
        this.f55166p = Native.y();
        Native.f(this.f55165o);
        u(this.f54651k, this.f54650j, this.f54652l, this.f54653m);
        Native.v(m(), i10);
    }

    @Override // x6.a
    public void u(int i10, int i11, int i12, int i13) {
        super.u(i10, i11, i12, i13);
        Native.L(this.f55167q, this.f55168r);
    }

    public b(int i10, int i11, int i12, int i13) {
        super(3553);
        this.f55165o = 0;
        this.f55166p = 0;
        int j10 = x6.a.j();
        this.f55167q = Math.min(i12, j10);
        this.f55168r = Math.min(i13, j10);
    }
}
