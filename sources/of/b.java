package of;

import com.lowagie.text.pdf.m2;
import com.lowagie.text.pdf.n2;
import com.lowagie.text.pdf.w0;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PdfPTableEventForwarder.java */
/* loaded from: classes4.dex */
public class b implements n2 {

    /* renamed from: a  reason: collision with root package name */
    protected List<n2> f49543a = new ArrayList();

    public void a(n2 n2Var) {
        this.f49543a.add(n2Var);
    }

    @Override // com.lowagie.text.pdf.n2
    public void f(m2 m2Var, float[][] fArr, float[] fArr2, int i10, int i11, w0[] w0VarArr) {
        for (n2 n2Var : this.f49543a) {
            n2Var.f(m2Var, fArr, fArr2, i10, i11, w0VarArr);
        }
    }
}
