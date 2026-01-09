package rf;

import com.lowagie.text.h;
import com.lowagie.text.pdf.a2;
import com.lowagie.text.pdf.d1;
import com.lowagie.text.pdf.e0;
import com.lowagie.text.pdf.q3;
/* compiled from: PdfVersionImp.java */
/* loaded from: classes4.dex */
public class b {

    /* renamed from: f  reason: collision with root package name */
    public static final byte[][] f51887f = {h.a("\n"), h.a("%PDF-"), h.a("\n%âãÏÓ\n")};

    /* renamed from: a  reason: collision with root package name */
    protected boolean f51888a = false;

    /* renamed from: b  reason: collision with root package name */
    protected boolean f51889b = false;

    /* renamed from: c  reason: collision with root package name */
    protected char f51890c = '5';

    /* renamed from: d  reason: collision with root package name */
    protected a2 f51891d = null;

    /* renamed from: e  reason: collision with root package name */
    protected d1 f51892e = null;

    public void a(d1 d1Var) {
        a2 a2Var = this.f51891d;
        if (a2Var != null) {
            d1Var.D(a2.f29240tc, a2Var);
        }
        d1 d1Var2 = this.f51892e;
        if (d1Var2 != null) {
            d1Var.D(a2.f29256v4, d1Var2);
        }
    }

    public byte[] b(char c10) {
        return h.a(c(c10).toString().substring(1));
    }

    public a2 c(char c10) {
        switch (c10) {
            case '2':
                return q3.f29846h0;
            case '3':
                return q3.f29847i0;
            case '4':
                return q3.f29848j0;
            case '5':
                return q3.f29849k0;
            case '6':
                return q3.f29850l0;
            case '7':
                return q3.f29851m0;
            default:
                return q3.f29848j0;
        }
    }

    public void d(boolean z10) {
        this.f51889b = z10;
    }

    public void e(char c10) {
        if (c10 > this.f51890c) {
            f(c10);
        }
    }

    public void f(char c10) {
        if (!this.f51888a && !this.f51889b) {
            this.f51890c = c10;
        } else {
            g(c(c10));
        }
    }

    public void g(a2 a2Var) {
        a2 a2Var2 = this.f51891d;
        if (a2Var2 == null || a2Var2.compareTo(a2Var) < 0) {
            this.f51891d = a2Var;
        }
    }

    public void h(e0 e0Var) {
        if (this.f51889b) {
            e0Var.write(f51887f[0]);
            return;
        }
        byte[][] bArr = f51887f;
        e0Var.write(bArr[1]);
        e0Var.write(b(this.f51890c));
        e0Var.write(bArr[2]);
        this.f51888a = true;
    }
}
