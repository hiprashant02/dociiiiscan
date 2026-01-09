package sf;

import com.lowagie.text.ExceptionConverter;
import com.lowagie.text.pdf.a2;
import com.lowagie.text.pdf.d1;
import com.lowagie.text.pdf.g0;
import com.lowagie.text.pdf.h0;
import com.lowagie.text.pdf.h2;
import com.lowagie.text.pdf.i0;
import com.lowagie.text.pdf.p0;
import com.lowagie.text.pdf.t3;
import com.lowagie.text.pdf.w2;
import com.lowagie.text.pdf.x0;
import com.lowagie.text.pdf.y1;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
/* compiled from: PdfTextExtractor.java */
/* loaded from: classes4.dex */
public class n {

    /* renamed from: a  reason: collision with root package name */
    private final w2 f52447a;

    /* renamed from: b  reason: collision with root package name */
    private final o f52448b;

    public n(w2 w2Var) {
        this(w2Var, new d(w2Var));
    }

    private byte[] a(int i10) {
        t3 A1 = this.f52447a.A1();
        try {
            byte[] b10 = b(this.f52447a.I0(i10).s(a2.Z2));
            if (A1 != null) {
                A1.close();
            }
            return b10;
        } catch (Throwable th2) {
            if (A1 != null) {
                try {
                    A1.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    private byte[] b(h2 h2Var) {
        int q10 = h2Var.q();
        if (q10 != 5) {
            if (q10 != 7) {
                if (q10 == 10) {
                    return b(w2.m1((g0) h2Var));
                }
                throw new IllegalStateException("Unable to handle Content of type " + h2Var.getClass());
            }
            return w2.B1((h0) w2.m1(h2Var));
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (h2 h2Var2 : ((p0) h2Var).D()) {
            byteArrayOutputStream.write(b(h2Var2));
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String c(int i10) {
        return d(i10, false);
    }

    public String d(int i10, boolean z10) {
        d1 I0 = this.f52447a.I0(i10);
        if (I0 == null) {
            return "";
        }
        d1 u10 = I0.u(a2.K9);
        this.f52448b.reset();
        this.f52448b.b(i10);
        m mVar = new m(this.f52448b);
        e(a(i10), u10, mVar);
        return mVar.o();
    }

    public void e(byte[] bArr, d1 d1Var, m mVar) {
        mVar.x("div class='t-extracted-page'");
        try {
            x0 x0Var = new x0(new i0(bArr));
            ArrayList arrayList = new ArrayList();
            while (x0Var.b(arrayList).size() > 0) {
                mVar.r((y1) arrayList.get(arrayList.size() - 1), arrayList, d1Var);
            }
            mVar.w();
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }

    public n(w2 w2Var, o oVar) {
        this.f52447a = w2Var;
        this.f52448b = oVar;
    }
}
