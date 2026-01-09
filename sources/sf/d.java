package sf;

import com.lowagie.text.pdf.w2;
import java.util.ArrayList;
import java.util.List;
/* compiled from: MarkedUpTextAssembler.java */
/* loaded from: classes4.dex */
public class d implements o {

    /* renamed from: b  reason: collision with root package name */
    private w2 f52408b;

    /* renamed from: d  reason: collision with root package name */
    private int f52410d;

    /* renamed from: a  reason: collision with root package name */
    List<b> f52407a = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private h f52409c = null;

    /* renamed from: e  reason: collision with root package name */
    private int f52411e = 1;

    /* renamed from: f  reason: collision with root package name */
    private boolean f52412f = false;

    /* renamed from: g  reason: collision with root package name */
    private List<p> f52413g = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(w2 w2Var) {
        this.f52408b = w2Var;
    }

    private void i() {
        for (p pVar : this.f52413g) {
            pVar.c(this);
        }
        this.f52413g.clear();
        h hVar = this.f52409c;
        if (hVar != null) {
            this.f52407a.add(hVar.a(this.f52408b, this.f52410d, this, this.f52412f));
            this.f52409c = null;
        }
    }

    private b j(String str) {
        if (str == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f52412f && !str.isEmpty()) {
            sb2.append('<');
            sb2.append(str);
            sb2.append('>');
        }
        for (b bVar : this.f52407a) {
            sb2.append(bVar.getText());
        }
        this.f52407a.clear();
        if (this.f52412f && !str.isEmpty()) {
            sb2.append("</");
            int indexOf = str.indexOf(32);
            if (indexOf >= 0) {
                str = str.substring(0, indexOf);
            }
            sb2.append(str);
            sb2.append('>');
        }
        return new b(sb2.toString());
    }

    @Override // sf.o
    public void a(h hVar) {
        boolean z10;
        boolean z11 = true;
        if (this.f52409c == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.f52409c = hVar;
            return;
        }
        q j10 = hVar.j();
        q j11 = this.f52409c.j();
        q h10 = this.f52409c.h();
        float e10 = this.f52409c.f().f(j11).b(j11.f(j10)).e() / this.f52409c.f().f(j11).e();
        if (e10 <= hVar.e() * 0.5f && !Float.isNaN(e10)) {
            z11 = false;
        }
        float d10 = h10.f(j10).d();
        if (!z11 && !hVar.d()) {
            if (d10 >= hVar.i() / 2.3d && !this.f52409c.l()) {
                this.f52407a.add(this.f52409c.a(this.f52408b, this.f52410d, this, this.f52412f));
                this.f52409c = hVar;
                return;
            }
            this.f52409c = new r(this.f52409c.getText() + hVar.getText().trim(), hVar.e(), hVar.g(), j11, hVar.h(), this.f52409c.f(), hVar.i(), this.f52409c.l(), this.f52409c.d());
            return;
        }
        this.f52407a.add(this.f52409c.a(this.f52408b, this.f52410d, this, this.f52412f));
        if (z11) {
            this.f52407a.add(new b("\n"));
            if (this.f52412f) {
                this.f52407a.add(new b("<br class='t-pdf' />"));
            }
        }
        this.f52409c = hVar;
    }

    @Override // sf.o
    public void b(int i10) {
        this.f52410d = i10;
    }

    @Override // sf.o
    public void c(b bVar, String str) {
        i();
        this.f52407a.add(bVar);
    }

    @Override // sf.o
    public String d() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("word");
        int i10 = this.f52411e;
        this.f52411e = i10 + 1;
        sb2.append(i10);
        return sb2.toString();
    }

    @Override // sf.o
    public void e(r rVar, String str) {
        this.f52413g.add(rVar);
    }

    @Override // sf.o
    public b f(String str) {
        i();
        return j(str);
    }

    @Override // sf.o
    public void g(g gVar, String str) {
        this.f52413g.addAll(gVar.r());
    }

    @Override // sf.o
    public void h(b bVar) {
        this.f52407a.add(bVar);
    }

    @Override // sf.o
    public void reset() {
        this.f52407a.clear();
        this.f52413g.clear();
        this.f52409c = null;
    }
}
