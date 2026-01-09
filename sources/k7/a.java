package k7;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.TextPaint;
import android.text.TextUtils;
import g7.c;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
/* compiled from: TextRectDrawer.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private String f47373a;

    /* renamed from: b  reason: collision with root package name */
    private TextPaint f47374b;

    /* renamed from: c  reason: collision with root package name */
    private Paint.FontMetrics f47375c;

    /* renamed from: d  reason: collision with root package name */
    private int f47376d;

    /* renamed from: e  reason: collision with root package name */
    private int f47377e;

    /* renamed from: f  reason: collision with root package name */
    private int[][] f47378f;

    /* renamed from: g  reason: collision with root package name */
    private int[][] f47379g;

    /* renamed from: h  reason: collision with root package name */
    private int f47380h;

    /* renamed from: i  reason: collision with root package name */
    private b f47381i;

    /* compiled from: TextRectDrawer.java */
    /* renamed from: k7.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    static /* synthetic */ class C0604a {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f47382a;

        static {
            int[] iArr = new int[Paint.Align.values().length];
            f47382a = iArr;
            try {
                iArr[Paint.Align.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f47382a[Paint.Align.CENTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f47382a[Paint.Align.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* compiled from: TextRectDrawer.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: d  reason: collision with root package name */
        private int[][] f47386d;

        /* renamed from: e  reason: collision with root package name */
        private int[][] f47387e;

        /* renamed from: f  reason: collision with root package name */
        private TextPaint f47388f;

        /* renamed from: g  reason: collision with root package name */
        private TextPaint f47389g;

        /* renamed from: h  reason: collision with root package name */
        private String f47390h;

        /* renamed from: j  reason: collision with root package name */
        private int f47392j;

        /* renamed from: k  reason: collision with root package name */
        private int f47393k;

        /* renamed from: l  reason: collision with root package name */
        private volatile boolean f47394l;

        /* renamed from: i  reason: collision with root package name */
        private String f47391i = "";

        /* renamed from: a  reason: collision with root package name */
        private final Lock f47383a = new ReentrantLock();

        /* renamed from: b  reason: collision with root package name */
        private final c f47384b = c.M();

        /* renamed from: c  reason: collision with root package name */
        private final c f47385c = c.M();

        public b() {
            Class cls = Integer.TYPE;
            this.f47386d = (int[][]) Array.newInstance(cls, 100, 2);
            this.f47387e = (int[][]) Array.newInstance(cls, 100, 2);
            this.f47388f = new TextPaint();
            this.f47389g = new TextPaint();
            this.f47392j = 0;
            this.f47393k = 0;
            this.f47394l = false;
        }

        protected void a() {
            if (this.f47394l) {
                this.f47383a.lock();
                this.f47391i = this.f47390h;
                this.f47393k = this.f47392j;
                this.f47389g.set(this.f47388f);
                this.f47385c.U(this.f47384b);
                int[][] iArr = this.f47386d;
                int length = iArr.length;
                int[][] iArr2 = this.f47387e;
                if (length != iArr2.length) {
                    this.f47387e = (int[][]) Arrays.copyOf(iArr, iArr.length);
                } else {
                    System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                }
                this.f47394l = false;
                this.f47383a.unlock();
            }
        }

        public void b(Canvas canvas) {
            float f10;
            int i10;
            if (TextUtils.isEmpty(this.f47391i)) {
                return;
            }
            int i11 = C0604a.f47382a[this.f47389g.getTextAlign().ordinal()];
            float f11 = 0.0f;
            if (i11 != 1) {
                if (i11 != 2) {
                    if (i11 == 3) {
                        i10 = this.f47393k;
                    } else {
                        throw new RuntimeException("Bursh has not align");
                    }
                } else {
                    i10 = this.f47393k / 2;
                }
                f10 = i10;
            } else {
                f10 = 0.0f;
            }
            float d10 = d();
            int length = this.f47387e.length;
            for (int i12 = 0; i12 < length && this.f47387e[i12][0] != -1; i12++) {
                if (i12 == 0) {
                    f11 -= c().top;
                }
                String str = this.f47391i;
                int[] iArr = this.f47387e[i12];
                canvas.drawText(str, iArr[0], iArr[1], f10, f11, (Paint) this.f47389g);
                f11 += d10;
            }
        }

        public Paint.FontMetrics c() {
            return this.f47389g.getFontMetrics();
        }

        public float d() {
            Paint.FontMetrics c10 = c();
            return c10.bottom - c10.top;
        }

        public TextPaint e() {
            return this.f47389g;
        }

        public c f(c cVar) {
            cVar.U(this.f47385c);
            return cVar;
        }

        public c g() {
            c I = c.I();
            f(I);
            I.a(h());
            return I;
        }

        public float h() {
            return d() / 5.0f;
        }

        protected void i(c cVar, int[][] iArr, TextPaint textPaint, String str, int i10) {
            this.f47383a.lock();
            this.f47390h = str;
            this.f47392j = i10;
            this.f47388f.set(textPaint);
            this.f47384b.U(cVar);
            int length = iArr.length;
            int[][] iArr2 = this.f47386d;
            if (length != iArr2.length) {
                this.f47386d = (int[][]) Arrays.copyOf(iArr, iArr.length);
            } else {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            }
            this.f47394l = true;
            this.f47383a.unlock();
        }

        public b j() {
            a();
            return this;
        }
    }

    public a() {
        this(null);
    }

    private int[][] c() {
        int i10 = 0;
        int i11 = 0;
        for (int i12 = 0; i12 < this.f47373a.length(); i12++) {
            if (this.f47373a.charAt(i12) == '\n') {
                int[][] iArr = this.f47378f;
                if (i11 >= iArr.length) {
                    this.f47378f = u(iArr);
                }
                int[] iArr2 = this.f47378f[i11];
                iArr2[0] = i10;
                iArr2[1] = i12;
                i10 = i12 + 1;
                i11++;
            }
        }
        if (i10 < this.f47373a.length()) {
            int[] iArr3 = this.f47378f[i11];
            iArr3[0] = i10;
            iArr3[1] = this.f47373a.length();
            i11++;
        }
        int[][] iArr4 = this.f47378f;
        iArr4[i11][0] = -1;
        return iArr4;
    }

    private void n(boolean z10) {
        c();
        if (z10) {
            this.f47376d = b();
        }
        d();
    }

    protected static int[][] u(int[][] iArr) {
        int[][] iArr2 = (int[][]) Array.newInstance(Integer.TYPE, iArr.length + 100, 2);
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        return iArr2;
    }

    protected int a(String str, int i10, int i11) {
        int i12 = i11 - i10;
        int i13 = i12 << 1;
        int i14 = 0;
        while (true) {
            if (i14 > i13) {
                break;
            }
            int i15 = ((i13 - i14) >> 1) + i14;
            int i16 = i10 + i15;
            int o10 = o(str, i10, i16);
            int i17 = this.f47376d;
            if (i17 < o10) {
                i13 = i15 - 1;
                i12 = i13;
            } else if (i17 <= o10) {
                i12 = i16;
                break;
            } else {
                i14 = i15 + 1;
                if (i16 >= i11) {
                    return i11;
                }
            }
        }
        if (i12 < 1) {
            return i10 + 1;
        }
        int i18 = i12 + i10;
        if (i18 > str.length()) {
            return str.length();
        }
        for (int i19 = i18 - 1; i19 > i10 + 1; i19--) {
            if (str.charAt(i19) == ' ') {
                return i19 + 1;
            }
        }
        return i18;
    }

    protected int b() {
        int[] iArr;
        int i10;
        int length = this.f47378f.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length && (i10 = (iArr = this.f47378f[i12])[0]) != -1; i12++) {
            int o10 = o(this.f47373a, i10, iArr[1]);
            if (i11 < o10) {
                i11 = o10;
            }
        }
        return i11 + 1;
    }

    protected void d() {
        int[] iArr;
        int i10;
        this.f47377e = 0;
        int length = this.f47378f.length;
        int i11 = 0;
        for (int i12 = 0; i12 < length && (i10 = (iArr = this.f47378f[i12])[0]) != -1; i12++) {
            int i13 = iArr[1];
            if (i10 == i13) {
                int[][] iArr2 = this.f47379g;
                if (i11 >= iArr2.length) {
                    this.f47379g = u(iArr2);
                }
                int[] iArr3 = this.f47379g[i11];
                iArr3[0] = i10;
                iArr3[1] = i13;
                i11++;
            } else {
                while (i10 < i13) {
                    int a10 = a(this.f47373a, i10, i13);
                    int[][] iArr4 = this.f47379g;
                    if (i11 >= iArr4.length) {
                        this.f47379g = u(iArr4);
                    }
                    int[] iArr5 = this.f47379g[i11];
                    iArr5[0] = i10;
                    iArr5[1] = a10;
                    i11++;
                    i10 = a10;
                }
            }
        }
        this.f47377e = i11;
        this.f47379g[i11][0] = -1;
        Rect b10 = f7.b.b();
        int length2 = this.f47379g.length;
        int i14 = 0;
        for (int i15 = 0; i15 < length2; i15++) {
            int[] iArr6 = this.f47379g[i15];
            int i16 = iArr6[0];
            if (i16 == -1) {
                break;
            }
            this.f47374b.getTextBounds(this.f47373a, i16, iArr6[1], b10);
            i14 = Math.max(i14, -b10.left);
        }
        f7.b.d(b10);
        this.f47380h = Math.max(0, i14);
    }

    public Paint.FontMetrics e() {
        Paint.FontMetrics fontMetrics = this.f47375c;
        if (fontMetrics == null) {
            Paint.FontMetrics fontMetrics2 = this.f47374b.getFontMetrics();
            this.f47375c = fontMetrics2;
            return fontMetrics2;
        }
        return fontMetrics;
    }

    public float f() {
        return this.f47377e * g();
    }

    public float g() {
        Paint.FontMetrics e10 = e();
        return e10.bottom - e10.top;
    }

    public TextPaint h() {
        return this.f47374b;
    }

    public synchronized c i(c cVar) {
        cVar.set(-this.f47380h, 0.0f, this.f47376d, f());
        return cVar;
    }

    public String j() {
        return this.f47373a;
    }

    public int k() {
        return this.f47376d;
    }

    public b l() {
        return this.f47381i;
    }

    public void m(boolean z10) {
        this.f47375c = null;
        n(z10);
    }

    protected int o(String str, int i10, int i11) {
        Rect b10 = f7.b.b();
        this.f47374b.getTextBounds(str, i10, i11, b10);
        int i12 = b10.right;
        f7.b.d(b10);
        return i12;
    }

    public void p() {
        c I = c.I();
        i(I);
        this.f47381i.i(I, this.f47379g, this.f47374b, this.f47373a, k());
        I.N();
    }

    public int q() {
        int b10 = b();
        this.f47376d = b10;
        return b10;
    }

    public void r(String str, boolean z10) {
        s(str, z10, null);
    }

    public void s(String str, boolean z10, TextPaint textPaint) {
        this.f47373a = str;
        if (textPaint != null) {
            this.f47375c = null;
            this.f47374b = textPaint;
        }
        n(z10);
    }

    public void t(int i10) {
        this.f47376d = i10;
        d();
    }

    public a(TextPaint textPaint) {
        this.f47373a = "";
        this.f47376d = 0;
        this.f47377e = 0;
        Class cls = Integer.TYPE;
        this.f47378f = (int[][]) Array.newInstance(cls, 100, 2);
        this.f47379g = (int[][]) Array.newInstance(cls, 100, 2);
        this.f47380h = 0;
        this.f47381i = new b();
        if (textPaint == null) {
            textPaint = new TextPaint(1);
            textPaint.setTextSize(1000.0f);
            textPaint.setTextAlign(Paint.Align.LEFT);
            textPaint.setAntiAlias(true);
            textPaint.setSubpixelText(true);
            textPaint.setHinting(0);
        }
        this.f47374b = textPaint;
        this.f47376d = 0;
    }
}
