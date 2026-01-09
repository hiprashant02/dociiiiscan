package p7;

import android.graphics.Color;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.opengl.GLES20;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.DoodleBrushModeEnum;
import d7.d;
import d7.e;
import l7.g;
import z6.y;
/* compiled from: PaintChunkDrawer.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: c  reason: collision with root package name */
    private e7.a f50056c;

    /* renamed from: d  reason: collision with root package name */
    private h7.a f50057d;

    /* renamed from: e  reason: collision with root package name */
    private Path f50058e;

    /* renamed from: f  reason: collision with root package name */
    private PathMeasure f50059f;

    /* renamed from: g  reason: collision with root package name */
    private int f50060g;

    /* renamed from: h  reason: collision with root package name */
    private g f50061h;

    /* renamed from: i  reason: collision with root package name */
    private d f50062i;

    /* renamed from: j  reason: collision with root package name */
    private y f50063j;

    /* renamed from: a  reason: collision with root package name */
    private float[] f50054a = {0.0f, 0.0f};

    /* renamed from: b  reason: collision with root package name */
    private float[] f50055b = {0.0f, 0.0f};

    /* renamed from: k  reason: collision with root package name */
    private l7.d f50064k = new l7.d();

    /* renamed from: l  reason: collision with root package name */
    private float[] f50065l = new float[2];

    /* renamed from: m  reason: collision with root package name */
    private float[] f50066m = new float[2];

    /* renamed from: n  reason: collision with root package name */
    private float[] f50067n = new float[2];

    /* renamed from: o  reason: collision with root package name */
    private float[] f50068o = new float[2];

    private float[] a(float f10) {
        this.f50059f.getPosTan(f10, this.f50054a, this.f50055b);
        return this.f50054a;
    }

    private float g() {
        return this.f50059f.getLength();
    }

    private synchronized void j() {
        float[] fArr;
        float f10;
        float f11;
        float f12;
        float f13;
        int i10 = this.f50060g;
        int m10 = this.f50056c.f41910a.m() - 1;
        while (i10 <= m10) {
            if (i10 == 0) {
                float[] b10 = this.f50061h.b(this.f50056c.f41910a.h(i10, this.f50065l));
                this.f50058e.moveTo(b10[0], b10[1]);
            } else {
                float[] fArr2 = null;
                if (i10 >= 2) {
                    fArr = this.f50061h.b(this.f50056c.f41910a.h(i10 - 2, this.f50065l));
                } else {
                    fArr = null;
                }
                float[] b11 = this.f50061h.b(this.f50056c.f41910a.h(i10 - 1, this.f50066m));
                float[] b12 = this.f50061h.b(this.f50056c.f41910a.h(i10, this.f50067n));
                if (i10 < m10) {
                    fArr2 = this.f50061h.b(this.f50056c.f41910a.h(i10 + 1, this.f50068o));
                }
                if (fArr2 == null) {
                    f11 = (b12[0] - b11[0]) / 3.0f;
                    f10 = (b12[1] - b11[1]) / 3.0f;
                } else {
                    float f14 = (fArr2[0] - b11[0]) / 3.0f;
                    f10 = (fArr2[1] - b11[1]) / 3.0f;
                    f11 = f14;
                }
                if (fArr == null) {
                    f13 = (b12[0] - b11[0]) / 3.0f;
                    f12 = (b12[1] - b11[1]) / 3.0f;
                } else {
                    float f15 = (b12[0] - fArr[0]) / 3.0f;
                    f12 = (b12[1] - fArr[1]) / 3.0f;
                    f13 = f15;
                }
                float f16 = b12[0];
                float f17 = b12[1];
                this.f50058e.cubicTo(b11[0] + f13, b11[1] + f12, f16 - f11, f17 - f10, f16, f17);
            }
            i10++;
            this.f50060g = i10;
        }
        this.f50059f.setPath(this.f50058e, false);
    }

    public float b(Matrix matrix, float f10) {
        if (this.f50056c.f41911b.f41925g == DoodleBrushModeEnum.STAMP) {
            return e(matrix, f10);
        }
        return d(matrix, f10);
    }

    public synchronized float c(Matrix matrix, float f10, int[] iArr) {
        int i10;
        j();
        this.f50057d.d();
        float g10 = g();
        g gVar = this.f50061h;
        double c10 = gVar.c(Math.max(this.f50056c.f41911b.f41926h, gVar.g(1.0d)));
        this.f50064k.c();
        while (true) {
            i10 = (f10 > g10 ? 1 : (f10 == g10 ? 0 : -1));
            if (i10 >= 0) {
                break;
            }
            int i11 = iArr[0];
            iArr[0] = i11 - 1;
            if (i11 <= 0) {
                break;
            }
            float[] a10 = a(f10);
            this.f50054a = a10;
            this.f50064k.b(this.f50061h.f(a10));
            f10 += (float) c10;
        }
        if (i10 < 0) {
            iArr[0] = -1;
        }
        this.f50064k.k(matrix);
        this.f50062i.n(this.f50064k);
        this.f50062i.k(this.f50057d.b());
        this.f50062i.j();
        this.f50062i.i();
        this.f50059f.setPath(null, false);
        return f10;
    }

    public synchronized float d(Matrix matrix, float f10) {
        boolean z10;
        if (this.f50056c.f41911b.f41925g == DoodleBrushModeEnum.ERASE) {
            z10 = true;
        } else {
            z10 = false;
        }
        j();
        this.f50057d.d();
        float g10 = g();
        g gVar = this.f50061h;
        double c10 = gVar.c(Math.max(this.f50056c.f41911b.f41926h, gVar.g(1.0d)));
        this.f50064k.c();
        while (f10 < g10) {
            float[] a10 = a(f10);
            this.f50054a = a10;
            this.f50064k.b(this.f50061h.f(a10));
            f10 += (float) c10;
        }
        if (this.f50064k.o() <= 0) {
            return f10;
        }
        this.f50064k.k(matrix);
        if (z10) {
            GLES20.glBlendFunc(0, 771);
        }
        this.f50062i.n(this.f50064k);
        this.f50062i.k(this.f50057d.b());
        this.f50062i.j();
        this.f50062i.i();
        if (z10) {
            GLES20.glBlendFunc(1, 771);
        }
        this.f50059f.setPath(null, false);
        return f10;
    }

    public synchronized float e(Matrix matrix, float f10) {
        this.f50057d.d();
        this.f50064k.c();
        int i10 = this.f50060g;
        int m10 = this.f50056c.f41910a.m() - 1;
        boolean z10 = false;
        while (i10 <= m10) {
            this.f50064k.b(this.f50061h.f(this.f50061h.b(this.f50056c.f41910a.g(i10))));
            i10++;
            this.f50060g = i10;
            z10 = true;
        }
        if (!z10) {
            return 0.0f;
        }
        this.f50064k.k(matrix);
        this.f50062i.n(this.f50064k);
        this.f50062i.k(this.f50057d.b());
        this.f50062i.j();
        this.f50062i.i();
        this.f50059f.setPath(null, false);
        this.f50064k.c();
        return 0.0f;
    }

    public e f(x6.a aVar) {
        this.f50063j.o();
        this.f50063j.q(aVar);
        this.f50063j.r(Color.alpha(this.f50056c.f41911b.f41922d) / 255.0f);
        return this.f50063j;
    }

    public void h(e7.a aVar, g gVar) {
        this.f50061h = gVar;
        if (aVar == this.f50056c) {
            return;
        }
        this.f50056c = aVar;
        this.f50058e = new Path();
        this.f50057d = new h7.a(aVar.f41911b, gVar);
        this.f50059f = new PathMeasure();
        this.f50060g = 0;
    }

    public void i() {
        this.f50062i = new d();
        this.f50063j = new y();
    }
}
