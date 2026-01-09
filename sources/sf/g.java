package sf;

import com.lowagie.text.pdf.i3;
import com.lowagie.text.pdf.w2;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
/* compiled from: ParsedText.java */
/* loaded from: classes4.dex */
public class g extends h {

    /* renamed from: h  reason: collision with root package name */
    private final e f52415h;

    /* renamed from: i  reason: collision with root package name */
    private final c f52416i;

    /* renamed from: j  reason: collision with root package name */
    private i3 f52417j;

    /* JADX INFO: Access modifiers changed from: package-private */
    public g(i3 i3Var, c cVar, e eVar) {
        this(i3Var, new c(cVar), eVar.b(cVar.d()), u(cVar));
    }

    private static float m(float f10, e eVar) {
        return q(w(0.0f, f10, eVar), w(0.0f, 0.0f, eVar));
    }

    private static float n(float f10, e eVar) {
        return q(w(0.0f, 0.0f, eVar), w(f10, 0.0f, eVar));
    }

    private r o(StringBuffer stringBuffer, float f10, float f11, q qVar, boolean z10, boolean z11) {
        return new r(this.f52416i.e().Y(stringBuffer.toString()), e(), g(), w(f10, 0.0f, this.f52415h), w(f11, 0.0f, this.f52415h), qVar, i(), z10, z11);
    }

    private static float q(q qVar, q qVar2) {
        return qVar2.f(qVar).d();
    }

    private static float t(String str, c cVar) {
        float f10;
        float f11 = 0.0f;
        for (char c10 : str.toCharArray()) {
            float E = cVar.e().E(c10) / 1000.0f;
            if (Character.isSpaceChar(c10)) {
                f10 = cVar.k();
            } else {
                f10 = 0.0f;
            }
            f11 += ((E * cVar.h()) + cVar.c() + f10) * cVar.i();
        }
        return f11;
    }

    private static float u(c cVar) {
        char c10 = ' ';
        if (cVar.e().E(32) == 0) {
            c10 = 160;
        }
        return t(String.valueOf(c10), cVar);
    }

    private static q w(float f10, float f11, e eVar) {
        return new q(f10, f11, 1.0f).a(eVar);
    }

    private boolean x(char[] cArr, boolean[] zArr) {
        boolean z10 = false;
        for (int i10 = 0; i10 < cArr.length; i10++) {
            char c10 = cArr[i10];
            zArr[i10] = false;
            String X = this.f52416i.e().X(c10);
            if (X != null) {
                for (char c11 : X.toCharArray()) {
                    if (Character.isSpaceChar(c11)) {
                        z10 = true;
                        zArr[i10] = true;
                    }
                }
            }
        }
        return z10;
    }

    @Override // sf.p
    public b a(w2 w2Var, int i10, o oVar, boolean z10) {
        throw new RuntimeException("Final text should never be called on unprocessed word fragment.");
    }

    @Override // sf.p
    public void b(o oVar, String str) {
        oVar.g(this, str);
    }

    @Override // sf.p
    public void c(o oVar) {
        oVar.a(this);
    }

    @Override // sf.h
    public boolean d() {
        return false;
    }

    @Override // sf.h, sf.p
    public String getText() {
        i3 i3Var;
        String text = super.getText();
        if (text == null && (i3Var = this.f52417j) != null) {
            return p(i3Var);
        }
        return text;
    }

    @Override // sf.h
    public boolean l() {
        return false;
    }

    protected String p(i3 i3Var) {
        byte[] s10 = i3Var.s();
        return this.f52416i.e().Z(s10, 0, s10.length);
    }

    public List<r> r() {
        com.lowagie.text.pdf.j jVar;
        char c10;
        float f10;
        ArrayList arrayList = new ArrayList();
        com.lowagie.text.pdf.j e10 = this.f52416i.e();
        char[] t10 = this.f52417j.t();
        boolean[] zArr = new boolean[t10.length];
        StringBuffer stringBuffer = new StringBuffer(3);
        boolean x10 = x(t10, zArr);
        float f11 = 0.0f;
        float f12 = 0.0f;
        boolean z10 = false;
        int i10 = 0;
        StringBuffer stringBuffer2 = stringBuffer;
        while (i10 < t10.length) {
            char c11 = t10[i10];
            float E = e10.E(c11) / 1000.0f;
            if (zArr[i10]) {
                if (stringBuffer2.length() > 0) {
                    jVar = e10;
                    f10 = E;
                    c10 = c11;
                    arrayList.add(o(stringBuffer2, f11, f12, f(), x10, z10));
                    stringBuffer2 = new StringBuffer();
                } else {
                    c10 = c11;
                    jVar = e10;
                    f10 = E;
                }
                if (!Character.isWhitespace(c10)) {
                    f11 = f12;
                }
                f12 += this.f52416i.a(f10);
                if (Character.isWhitespace(c10)) {
                    f11 = f12;
                }
                stringBuffer2.append(c10);
                z10 = true;
            } else {
                jVar = e10;
                stringBuffer2.append(c11);
                f12 += this.f52416i.b(E);
            }
            i10++;
            e10 = jVar;
        }
        if (stringBuffer2.length() > 0) {
            arrayList.add(o(stringBuffer2, f11, f12, f(), x10, z10));
        }
        return arrayList;
    }

    public String s() {
        return (String) Optional.ofNullable(this.f52417j).map(new f()).orElse("");
    }

    public String toString() {
        return "[ParsedText: [" + getText() + "] " + j() + ", " + h() + "] lead]";
    }

    public float v(c cVar) {
        return t(s(), cVar);
    }

    private g(i3 i3Var, c cVar, e eVar, float f10) {
        super(null, w(0.0f, 0.0f, eVar), w(t(i3Var.toString(), cVar), 0.0f, eVar), w(1.0f, 0.0f, eVar), m(cVar.f(), eVar), m(cVar.g(), eVar), n(f10, eVar));
        this.f52417j = null;
        if ("Identity-H".equals(cVar.e().r())) {
            if (cVar.e().c0()) {
                if (cVar.e().b0()) {
                    this.f52417j = new i3(i3Var.toString(), "IDENTITY_H2");
                } else {
                    this.f52417j = new i3(i3Var.toString(), "IDENTITY_H1");
                }
            } else {
                this.f52417j = new i3(new String(i3Var.d(), StandardCharsets.UTF_16));
            }
        } else {
            this.f52417j = i3Var;
        }
        this.f52415h = eVar;
        this.f52416i = cVar;
    }
}
