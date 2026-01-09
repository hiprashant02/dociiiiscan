package sf;

import com.ironsource.b9;
import com.lowagie.text.e0;
import com.lowagie.text.pdf.w2;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
/* compiled from: Word.java */
/* loaded from: classes4.dex */
public class r extends h {

    /* renamed from: h  reason: collision with root package name */
    private final boolean f52450h;

    /* renamed from: i  reason: collision with root package name */
    private final boolean f52451i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(String str, float f10, float f11, q qVar, q qVar2, q qVar3, float f12, boolean z10, boolean z11) {
        super(str, qVar, qVar2, qVar3, f10, f11, f12);
        this.f52450h = z10;
        this.f52451i = z11;
    }

    private static String m(String str) {
        return str.replaceAll("&", "&amp;").replaceAll("<", "&lt;").replaceAll(">", "&gt;");
    }

    private static String n(float f10) {
        return String.format("%.2f%%", Float.valueOf(f10));
    }

    private String o(String str, w2 w2Var, int i10, o oVar) {
        if (str == null) {
            return "";
        }
        e0 a12 = w2Var.a1(i10);
        e0 i02 = w2Var.i0(i10, "crop");
        String trim = str.replaceAll("[  ]", TokenAuthenticationScheme.SCHEME_DELIMITER).trim();
        if (trim.length() == 0) {
            return trim;
        }
        a12.L();
        if (i02 != null) {
            i02.L();
        } else {
            i02 = w2Var.i0(i10, "trim");
            if (i02 != null) {
                i02.L();
            } else {
                i02 = a12;
            }
        }
        float z10 = i02.z() - a12.z();
        float E = i02.E() - a12.E();
        q j10 = j();
        q h10 = h();
        float H = i02.H();
        float y10 = i02.y();
        float c10 = (float) ((((j10.c(0) - z10) - a12.z()) / H) * 100.0d);
        float c11 = ((((h10.c(1) + E) - g()) - a12.w()) / y10) * 100.0f;
        StringBuilder sb2 = new StringBuilder();
        String d10 = oVar.d();
        e0 e0Var = new e0(c10, c11, ((k() / H) * 100.0f) + c10, ((e() / y10) * 100.0f) + c11);
        sb2.append("<span class=\"t-word\" style=\"bottom: ");
        sb2.append(n(e0Var.w()));
        sb2.append("; left: ");
        sb2.append(n(e0Var.z()));
        sb2.append("; width: ");
        sb2.append(n(e0Var.H()));
        sb2.append("; height: ");
        sb2.append(n(e0Var.y()));
        sb2.append(";\"");
        sb2.append(" id=\"");
        sb2.append(d10);
        sb2.append("\">");
        sb2.append(m(trim));
        sb2.append(TokenAuthenticationScheme.SCHEME_DELIMITER);
        sb2.append("</span> ");
        return sb2.toString();
    }

    @Override // sf.p
    public b a(w2 w2Var, int i10, o oVar, boolean z10) {
        String text;
        boolean z11;
        String str = "";
        if (getText() == null) {
            text = "";
        } else {
            text = getText();
        }
        if (z10) {
            return new b(o(text, w2Var, i10, oVar));
        }
        if (!text.startsWith(TokenAuthenticationScheme.SCHEME_DELIMITER) && !text.endsWith(TokenAuthenticationScheme.SCHEME_DELIMITER)) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (!z11) {
            str = TokenAuthenticationScheme.SCHEME_DELIMITER;
        }
        return new b(str + text);
    }

    @Override // sf.p
    public void b(o oVar, String str) {
        oVar.e(this, str);
    }

    @Override // sf.p
    public void c(o oVar) {
        oVar.a(this);
    }

    @Override // sf.h
    public boolean d() {
        return this.f52451i;
    }

    @Override // sf.h
    public boolean l() {
        return this.f52450h;
    }

    public String toString() {
        return "[Word: [" + getText() + "] " + j() + ", " + h() + "] lead" + e() + b9.i.f23668e;
    }
}
