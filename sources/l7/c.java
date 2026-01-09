package l7;

import android.graphics.Matrix;
import android.view.MotionEvent;
import java.lang.reflect.Array;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: ExtendedEvent.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: g  reason: collision with root package name */
    private static final c[] f48319g = new c[6];

    /* renamed from: h  reason: collision with root package name */
    private static final Matrix f48320h = new Matrix();

    /* renamed from: i  reason: collision with root package name */
    private static long f48321i = 0;

    /* renamed from: j  reason: collision with root package name */
    private static final b f48322j = new b();

    /* renamed from: k  reason: collision with root package name */
    private static boolean f48323k = false;

    /* renamed from: l  reason: collision with root package name */
    private static boolean f48324l = false;

    /* renamed from: m  reason: collision with root package name */
    private static boolean f48325m = false;

    /* renamed from: a  reason: collision with root package name */
    private boolean f48326a;

    /* renamed from: b  reason: collision with root package name */
    private MotionEvent f48327b;

    /* renamed from: c  reason: collision with root package name */
    private g7.b f48328c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f48329d;

    /* renamed from: e  reason: collision with root package name */
    private float[] f48330e;

    /* renamed from: f  reason: collision with root package name */
    private c f48331f;

    /* compiled from: ExtendedEvent.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: g  reason: collision with root package name */
        private static final a[] f48332g = new a[20];

        /* renamed from: a  reason: collision with root package name */
        private volatile boolean f48333a = false;

        /* renamed from: b  reason: collision with root package name */
        public float f48334b;

        /* renamed from: c  reason: collision with root package name */
        public float f48335c;

        /* renamed from: d  reason: collision with root package name */
        public float f48336d;

        /* renamed from: e  reason: collision with root package name */
        public float f48337e;

        /* renamed from: f  reason: collision with root package name */
        public float f48338f;

        /* JADX INFO: Access modifiers changed from: private */
        public static a b(float f10, float f11, float f12, float f13, float f14) {
            synchronized (f48332g) {
                for (int i10 = 0; i10 < 20; i10++) {
                    a[] aVarArr = f48332g;
                    a aVar = aVarArr[i10];
                    if (aVar != null) {
                        aVarArr[i10] = null;
                        if (aVar.f48333a) {
                            aVar.f48333a = false;
                            return aVar.d(f10, f11, f12, f13, f14);
                        }
                    }
                }
                return new a().d(f10, f11, f12, f13, f14);
            }
        }

        private a d(float f10, float f11, float f12, float f13, float f14) {
            this.f48334b = f10;
            this.f48335c = f11;
            this.f48336d = f12;
            this.f48337e = f13;
            this.f48338f = f14;
            return this;
        }

        public void c() {
            if (!this.f48333a) {
                this.f48333a = true;
                synchronized (f48332g) {
                    for (int i10 = 0; i10 < 20; i10++) {
                        a[] aVarArr = f48332g;
                        if (aVarArr[i10] == null) {
                            aVarArr[i10] = this;
                            return;
                        }
                    }
                }
            }
        }

        protected void finalize() {
            super.finalize();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ExtendedEvent.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: e  reason: collision with root package name */
        static float f48339e = 0.1f;

        /* renamed from: f  reason: collision with root package name */
        static float[] f48340f;

        /* renamed from: c  reason: collision with root package name */
        private b f48343c;

        /* renamed from: a  reason: collision with root package name */
        private boolean f48341a = false;

        /* renamed from: b  reason: collision with root package name */
        private float[][] f48342b = (float[][]) Array.newInstance(Float.TYPE, 1, 2);

        /* renamed from: d  reason: collision with root package name */
        private g7.b f48344d = new g7.b();

        private float[] f(float[] fArr, float[] fArr2) {
            if (fArr2 == null) {
                return fArr;
            }
            for (int i10 = 0; i10 < fArr.length; i10++) {
                float f10 = fArr2[i10];
                fArr2[i10] = f10 + (f48339e * (fArr[i10] - f10));
            }
            return fArr2;
        }

        a a(c cVar) {
            b bVar = this.f48343c;
            if (bVar == null) {
                bVar = new b();
                this.f48343c = bVar;
            }
            bVar.g(cVar);
            this.f48344d.set(cVar.f48328c);
            float[] c10 = c();
            float[] c11 = bVar.c();
            float d10 = bVar.d() - d();
            float b10 = bVar.b(this.f48344d) - b(this.f48344d);
            this.f48344d.mapPoints(c11);
            this.f48344d.mapPoints(c10);
            this.f48344d.mapRadius(d10);
            float[] fArr = {d10, bVar.d() / d()};
            if (!this.f48341a && this.f48342b.length > 1) {
                fArr = f(fArr, f48340f);
                f48340f = fArr;
            }
            return a.b(fArr[0], b10, c11[0] - c10[0], c11[1] - c10[1], fArr[1]);
        }

        float b(Matrix matrix) {
            float[][] fArr = this.f48342b;
            if (fArr.length != 2) {
                return 0.0f;
            }
            float[] fArr2 = fArr[0];
            float[] fArr3 = fArr[1];
            float[] fArr4 = {fArr2[0], fArr2[1], fArr3[0], fArr3[1]};
            matrix.mapPoints(fArr4);
            float degrees = (float) Math.toDegrees(Math.atan2(fArr4[1] - fArr4[3], fArr4[0] - fArr4[2]));
            if (degrees < 0.0f) {
                return degrees + 360.0f;
            }
            return degrees;
        }

        float[] c() {
            if (this.f48341a) {
                float[] fArr = this.f48342b[1];
                return new float[]{fArr[0], fArr[1]};
            }
            float[][] fArr2 = this.f48342b;
            if (fArr2.length == 2) {
                float[] fArr3 = fArr2[0];
                float f10 = fArr3[0];
                float[] fArr4 = fArr2[1];
                return new float[]{(f10 + fArr4[0]) * 0.5f, (fArr3[1] + fArr4[1]) * 0.5f};
            }
            float[] fArr5 = fArr2[0];
            return new float[]{fArr5[0], fArr5[1]};
        }

        float d() {
            float[][] fArr = this.f48342b;
            if (fArr.length != 2) {
                return 1.0f;
            }
            float[] fArr2 = fArr[0];
            float[] fArr3 = fArr[1];
            float f10 = fArr2[0];
            float f11 = fArr3[0];
            float f12 = fArr2[1];
            float f13 = fArr3[1];
            return Math.max((float) Math.sqrt(((f10 - f11) * (f10 - f11)) + ((f12 - f13) * (f12 - f13))), 1.0f);
        }

        int e() {
            if (this.f48341a) {
                return 1;
            }
            return this.f48342b.length;
        }

        public void g(c cVar) {
            int f10;
            boolean m10 = cVar.m();
            this.f48341a = m10;
            if (m10) {
                f10 = 2;
            } else {
                f10 = cVar.f();
            }
            this.f48342b = new float[f10];
            int min = Math.min(cVar.f(), this.f48342b.length);
            for (int i10 = 0; i10 < min; i10++) {
                float[][] fArr = this.f48342b;
                float[] fArr2 = fArr[i10];
                if (fArr2 == null) {
                    fArr2 = new float[2];
                    fArr[i10] = fArr2;
                }
                fArr2[0] = cVar.f48327b.getX(i10);
                fArr2[1] = cVar.f48327b.getY(i10);
            }
            if (this.f48341a) {
                float[] fArr3 = new float[2];
                fArr3[0] = cVar.f48330e[0];
                fArr3[1] = cVar.f48330e[1];
                this.f48342b[1] = fArr3;
            }
        }
    }

    private c(MotionEvent motionEvent, Matrix matrix, boolean z10) {
        u(motionEvent, matrix, z10);
    }

    public static float d(float[] fArr, float[] fArr2) {
        float f10 = fArr[0] - fArr2[0];
        float f11 = fArr[1] - fArr2[1];
        return (float) Math.sqrt((f10 * f10) + (f11 * f11));
    }

    public static c p(MotionEvent motionEvent) {
        return r(motionEvent, f48320h, false);
    }

    public static c q(MotionEvent motionEvent, Matrix matrix) {
        return r(motionEvent, matrix, false);
    }

    private static c r(MotionEvent motionEvent, Matrix matrix, boolean z10) {
        synchronized (f48319g) {
            for (int i10 = 0; i10 < 6; i10++) {
                c[] cVarArr = f48319g;
                c cVar = cVarArr[i10];
                if (cVar != null) {
                    cVarArr[i10] = null;
                    if (cVar.f48326a) {
                        cVar.u(motionEvent, matrix, z10);
                        return cVar;
                    }
                }
            }
            return new c(motionEvent, matrix, z10);
        }
    }

    private void t() {
        b.f48340f = null;
        f48322j.g(this);
        this.f48329d = true;
    }

    private void u(MotionEvent motionEvent, Matrix matrix, boolean z10) {
        boolean z11;
        this.f48326a = false;
        this.f48329d = false;
        this.f48330e = null;
        if (z10) {
            this.f48331f = this;
        } else {
            this.f48331f = r(motionEvent, f48320h, true);
        }
        this.f48327b = motionEvent;
        g7.b bVar = this.f48328c;
        if (bVar == null) {
            this.f48328c = new g7.b(matrix);
        } else {
            bVar.set(matrix);
        }
        a j10 = j();
        long currentTimeMillis = System.currentTimeMillis() - f48321i;
        int e10 = e();
        if (e10 != 0) {
            if (e10 == 1 && z10 && currentTimeMillis < 200 && j10.f48334b < 15.0f) {
                f48323k = true;
                f48324l = f48325m;
            }
        } else {
            if (z10) {
                if (f48323k && !f48324l && currentTimeMillis < 200 && j10.f48334b < 15.0f) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                f48325m = z11;
            }
            f48323k = false;
            f48324l = false;
            if (!z10) {
                t();
            }
            f48321i = System.currentTimeMillis();
        }
        j10.c();
        if (f() != 1) {
            f48321i = 0L;
        }
        if (!z10 && f48322j.e() != f()) {
            t();
        }
    }

    public int e() {
        return this.f48327b.getAction() & LoaderCallbackInterface.INIT_FAILED;
    }

    public int f() {
        return this.f48327b.getPointerCount();
    }

    public float[] g(int i10) {
        float[] fArr = new float[2];
        h(i10, fArr);
        return fArr;
    }

    public float[] h(int i10, float[] fArr) {
        fArr[0] = this.f48327b.getX(i10);
        fArr[1] = this.f48327b.getY(i10);
        this.f48328c.mapPoints(fArr);
        return fArr;
    }

    public c i() {
        return this.f48331f;
    }

    public a j() {
        return f48322j.a(this);
    }

    public boolean k() {
        return f48323k;
    }

    public boolean l() {
        return f48324l;
    }

    public boolean m() {
        if (this.f48330e != null) {
            return true;
        }
        return false;
    }

    public boolean n() {
        return this.f48329d;
    }

    public boolean o() {
        if (e() == 1) {
            return true;
        }
        return false;
    }

    public void s() {
        if (!this.f48326a) {
            this.f48326a = true;
            c cVar = this.f48331f;
            if (cVar != null) {
                cVar.s();
            }
            synchronized (f48319g) {
                for (int i10 = 0; i10 < 6; i10++) {
                    c[] cVarArr = f48319g;
                    if (cVarArr[i10] == null) {
                        cVarArr[i10] = this;
                        return;
                    }
                }
            }
        }
    }

    public void v(float f10, float f11) {
        this.f48330e = new float[]{f10, f11};
        this.f48328c.a().mapPoints(this.f48330e);
        if (n()) {
            t();
        }
    }
}
