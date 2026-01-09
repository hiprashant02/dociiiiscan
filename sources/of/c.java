package of;

import com.lowagie.text.c0;
import com.lowagie.text.e0;
import com.lowagie.text.i;
import com.lowagie.text.pdf.p2;
import com.lowagie.text.pdf.q3;
import java.util.ArrayList;
import java.util.List;
/* compiled from: PdfPageEventForwarder.java */
/* loaded from: classes4.dex */
public class c implements p2 {

    /* renamed from: a  reason: collision with root package name */
    protected List<p2> f49544a = new ArrayList();

    @Override // com.lowagie.text.pdf.p2
    public void a(q3 q3Var, i iVar, float f10) {
        for (p2 p2Var : this.f49544a) {
            p2Var.a(q3Var, iVar, f10);
        }
    }

    @Override // com.lowagie.text.pdf.p2
    public void b(q3 q3Var, i iVar) {
        for (p2 p2Var : this.f49544a) {
            p2Var.b(q3Var, iVar);
        }
    }

    @Override // com.lowagie.text.pdf.p2
    public void c(q3 q3Var, i iVar) {
        for (p2 p2Var : this.f49544a) {
            p2Var.c(q3Var, iVar);
        }
    }

    @Override // com.lowagie.text.pdf.p2
    public void d(q3 q3Var, i iVar, float f10) {
        for (p2 p2Var : this.f49544a) {
            p2Var.d(q3Var, iVar, f10);
        }
    }

    @Override // com.lowagie.text.pdf.p2
    public void e(q3 q3Var, i iVar) {
        for (p2 p2Var : this.f49544a) {
            p2Var.e(q3Var, iVar);
        }
    }

    @Override // com.lowagie.text.pdf.p2
    public void f(q3 q3Var, i iVar, float f10, int i10, c0 c0Var) {
        for (p2 p2Var : this.f49544a) {
            p2Var.f(q3Var, iVar, f10, i10, c0Var);
        }
    }

    @Override // com.lowagie.text.pdf.p2
    public void g(q3 q3Var, i iVar, float f10) {
        for (p2 p2Var : this.f49544a) {
            p2Var.g(q3Var, iVar, f10);
        }
    }

    @Override // com.lowagie.text.pdf.p2
    public void h(q3 q3Var, i iVar, e0 e0Var, String str) {
        for (p2 p2Var : this.f49544a) {
            p2Var.h(q3Var, iVar, e0Var, str);
        }
    }

    @Override // com.lowagie.text.pdf.p2
    public void i(q3 q3Var, i iVar, float f10) {
        for (p2 p2Var : this.f49544a) {
            p2Var.i(q3Var, iVar, f10);
        }
    }

    @Override // com.lowagie.text.pdf.p2
    public void j(q3 q3Var, i iVar) {
        for (p2 p2Var : this.f49544a) {
            p2Var.j(q3Var, iVar);
        }
    }

    @Override // com.lowagie.text.pdf.p2
    public void k(q3 q3Var, i iVar, float f10, c0 c0Var) {
        for (p2 p2Var : this.f49544a) {
            p2Var.k(q3Var, iVar, f10, c0Var);
        }
    }

    public void l(p2 p2Var) {
        this.f49544a.add(p2Var);
    }
}
