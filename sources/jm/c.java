package jm;

import com.ironsource.cc;
import java.io.IOException;
import java.util.Hashtable;
import ol.f;
import org.bouncycastle.asn1.f0;
import org.bouncycastle.asn1.t;
/* loaded from: classes5.dex */
public class c {
    public static void a(StringBuffer stringBuffer, im.b bVar, Hashtable hashtable) {
        if (bVar.k()) {
            im.a[] j10 = bVar.j();
            boolean z10 = true;
            for (int i10 = 0; i10 != j10.length; i10++) {
                if (z10) {
                    z10 = false;
                } else {
                    stringBuffer.append('+');
                }
                b(stringBuffer, j10[i10], hashtable);
            }
        } else if (bVar.h() != null) {
            b(stringBuffer, bVar.h(), hashtable);
        }
    }

    public static void b(StringBuffer stringBuffer, im.a aVar, Hashtable hashtable) {
        String str = (String) hashtable.get(aVar.i());
        if (str == null) {
            str = aVar.i().w();
        }
        stringBuffer.append(str);
        stringBuffer.append(cc.T);
        stringBuffer.append(i(aVar.j()));
    }

    private static boolean c(im.a aVar, im.a aVar2) {
        if (aVar == aVar2) {
            return true;
        }
        if (aVar != null && aVar2 != null && aVar.i().n(aVar2.i()) && d(aVar.j()).equals(d(aVar2.j()))) {
            return true;
        }
        return false;
    }

    public static String d(ol.c cVar) {
        return e(i(cVar));
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x005a, code lost:
        if (r5 >= r0) goto L31;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String e(java.lang.String r7) {
        /*
            int r0 = r7.length()
            r1 = 0
            if (r0 <= 0) goto L1d
            char r0 = r7.charAt(r1)
            r2 = 35
            if (r0 != r2) goto L1d
            org.bouncycastle.asn1.t r0 = f(r7)
            boolean r2 = r0 instanceof ol.f
            if (r2 == 0) goto L1d
            ol.f r0 = (ol.f) r0
            java.lang.String r7 = r0.e()
        L1d:
            java.lang.String r7 = oo.j.f(r7)
            int r0 = r7.length()
            r2 = 2
            if (r0 >= r2) goto L29
            return r7
        L29:
            int r0 = r0 + (-1)
        L2b:
            r2 = 32
            r3 = 92
            if (r1 >= r0) goto L42
            char r4 = r7.charAt(r1)
            if (r4 != r3) goto L42
            int r4 = r1 + 1
            char r4 = r7.charAt(r4)
            if (r4 != r2) goto L42
            int r1 = r1 + 2
            goto L2b
        L42:
            int r4 = r1 + 1
            r5 = r0
        L45:
            if (r5 <= r4) goto L58
            int r6 = r5 + (-1)
            char r6 = r7.charAt(r6)
            if (r6 != r3) goto L58
            char r6 = r7.charAt(r5)
            if (r6 != r2) goto L58
            int r5 = r5 + (-2)
            goto L45
        L58:
            if (r1 > 0) goto L5c
            if (r5 >= r0) goto L62
        L5c:
            int r5 = r5 + 1
            java.lang.String r7 = r7.substring(r1, r5)
        L62:
            java.lang.String r7 = h(r7)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: jm.c.e(java.lang.String):java.lang.String");
    }

    private static t f(String str) {
        try {
            return t.o(org.bouncycastle.util.encoders.b.c(str, 1, str.length() - 1));
        } catch (IOException e10) {
            throw new IllegalStateException("unknown encoding in name: " + e10);
        }
    }

    public static boolean g(im.b bVar, im.b bVar2) {
        if (bVar.size() != bVar2.size()) {
            return false;
        }
        im.a[] j10 = bVar.j();
        im.a[] j11 = bVar2.j();
        if (j10.length != j11.length) {
            return false;
        }
        for (int i10 = 0; i10 != j10.length; i10++) {
            if (!c(j10[i10], j11[i10])) {
                return false;
            }
        }
        return true;
    }

    public static String h(String str) {
        if (str.indexOf("  ") < 0) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer();
        char charAt = str.charAt(0);
        stringBuffer.append(charAt);
        for (int i10 = 1; i10 < str.length(); i10++) {
            char charAt2 = str.charAt(i10);
            if (charAt != ' ' || charAt2 != ' ') {
                stringBuffer.append(charAt2);
                charAt = charAt2;
            }
        }
        return stringBuffer.toString();
    }

    public static String i(ol.c cVar) {
        StringBuffer stringBuffer = new StringBuffer();
        if ((cVar instanceof f) && !(cVar instanceof f0)) {
            String e10 = ((f) cVar).e();
            if (e10.length() > 0 && e10.charAt(0) == '#') {
                stringBuffer.append('\\');
            }
            stringBuffer.append(e10);
        } else {
            try {
                stringBuffer.append('#');
                stringBuffer.append(org.bouncycastle.util.encoders.b.f(cVar.d().g("DER")));
            } catch (IOException unused) {
                throw new IllegalArgumentException("Other value has no encoded form");
            }
        }
        int length = stringBuffer.length();
        int i10 = 2;
        i10 = (stringBuffer.length() >= 2 && stringBuffer.charAt(0) == '\\' && stringBuffer.charAt(1) == '#') ? 0 : 0;
        while (i10 != length) {
            char charAt = stringBuffer.charAt(i10);
            if (charAt != '\"' && charAt != '\\' && charAt != '+' && charAt != ',') {
                switch (charAt) {
                    case ';':
                    case '<':
                    case '=':
                    case '>':
                        break;
                    default:
                        i10++;
                        continue;
                }
            }
            stringBuffer.insert(i10, "\\");
            i10 += 2;
            length++;
        }
        if (stringBuffer.length() > 0) {
            for (int i11 = 0; stringBuffer.length() > i11 && stringBuffer.charAt(i11) == ' '; i11 += 2) {
                stringBuffer.insert(i11, "\\");
            }
        }
        for (int length2 = stringBuffer.length() - 1; length2 >= 0 && stringBuffer.charAt(length2) == ' '; length2--) {
            stringBuffer.insert(length2, '\\');
        }
        return stringBuffer.toString();
    }
}
