package d7;

import android.opengl.GLU;
import com.cv.lufick.common.helper.r2;
import com.cv.lufick.editor.helper.Native;
import java.util.HashMap;
/* compiled from: GDLNativeScript.java */
/* loaded from: classes2.dex */
public class e extends b {

    /* renamed from: l  reason: collision with root package name */
    private static volatile int f41386l;

    /* renamed from: e  reason: collision with root package name */
    private final HashMap<String, Integer> f41387e = new HashMap<>();

    /* renamed from: f  reason: collision with root package name */
    private int f41388f = 0;

    /* renamed from: g  reason: collision with root package name */
    private int f41389g = 0;

    /* renamed from: h  reason: collision with root package name */
    private c7.e f41390h;

    /* renamed from: i  reason: collision with root package name */
    private c7.c f41391i;

    /* renamed from: j  reason: collision with root package name */
    private c7.c f41392j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f41393k;

    public e(c7.e eVar, c7.c cVar) {
        this.f41390h = eVar;
        this.f41391i = cVar;
        this.f41392j = new c7.c(cVar, true);
    }

    public static void h() {
        while (true) {
            int C = Native.C();
            if (C != 0) {
                r2.o("glerror", GLU.gluErrorString(C));
            } else {
                return;
            }
        }
    }

    private boolean l() {
        if (f41386l != this.f41388f && f41386l != this.f41389g) {
            return false;
        }
        return true;
    }

    protected static int m(int i10, int i11) {
        int h10 = Native.h();
        if (h10 != 0) {
            if (Native.H(h10, i10, i11) == 1) {
                return h10;
            }
            h();
            String E = Native.E(h10);
            Native.j(h10);
            throw new RuntimeException("Failed to link native pgm =>" + E);
        }
        throw new RuntimeException("Failed to create native pgm");
    }

    protected static int p(int i10) {
        int i11 = f41386l;
        if (i11 != i10) {
            f41386l = i10;
            Native.Q(i10);
        }
        return i11;
    }

    @Override // d7.b
    protected void c() {
        this.f41388f = Native.j(this.f41388f);
        this.f41389g = Native.j(this.f41389g);
        this.f41387e.clear();
    }

    protected void g() {
        if (!this.f41393k && this.f41388f == 0) {
            this.f41388f = m(this.f41390h.h(), this.f41391i.h());
        }
        if (this.f41393k && this.f41389g == 0) {
            this.f41389g = m(this.f41390h.h(), this.f41392j.h());
        }
    }

    public final int i(String str) {
        Integer num = this.f41387e.get(str);
        if (num != null) {
            return num.intValue();
        }
        if (l()) {
            int B = Native.B(j(), str);
            if (B != -1) {
                this.f41387e.put(str, Integer.valueOf(B));
                return B;
            }
            throw new IllegalStateException("Failed to find attribute location in pgm => " + str + "V Shader" + this.f41390h.f41357f + "F Shader" + this.f41391i.f41357f);
        }
        throw new IllegalStateException("Load pgm before get the attribute location => " + str);
    }

    public int j() {
        g();
        if (this.f41393k) {
            return this.f41389g;
        }
        return this.f41388f;
    }

    public final int k(String str) {
        Integer num = this.f41387e.get(str);
        if (num != null) {
            return num.intValue();
        }
        if (l()) {
            int F = Native.F(j(), str);
            if (F != -1) {
                this.f41387e.put(str, Integer.valueOf(F));
                return F;
            }
            throw new IllegalStateException("Failed to find uniform location in PGM => " + str + "V Shader" + this.f41390h.f41357f + "F Shader" + this.f41391i.f41357f);
        }
        throw new IllegalStateException("Load pgm before get the uniform location =>" + str);
    }

    public void n(boolean z10) {
        if (this.f41393k != z10) {
            this.f41387e.clear();
        }
        this.f41393k = z10;
    }

    public void o() {
        g();
        p(j());
    }

    public String toString() {
        return super.toString();
    }
}
