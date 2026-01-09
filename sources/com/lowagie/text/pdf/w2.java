package com.lowagie.text.pdf;

import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.b9;
import com.ironsource.cc;
import com.lowagie.text.ExceptionConverter;
import com.lowagie.text.PageSize;
import com.lowagie.text.exceptions.BadPasswordException;
import com.lowagie.text.exceptions.InvalidPdfException;
import com.lowagie.text.exceptions.UnsupportedPdfException;
import com.lowagie.text.pdf.x;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.Key;
import java.security.cert.Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.InflaterInputStream;
/* compiled from: PdfReader.java */
/* loaded from: classes4.dex */
public class w2 implements Closeable {
    static final a2[] Q = {a2.f29199q7, a2.f29030ca, a2.K9, a2.f29111j3};
    private static final byte[] R = h1.c("endstream", null);
    private static final byte[] S = h1.c("endobj", null);
    protected boolean A;
    protected boolean B;
    protected boolean C;
    protected int D;
    protected int E;
    private int F;
    private int G;
    private int H;
    private boolean I;
    private int J;
    private boolean K;
    private g0 L;
    private final rf.c M;
    private boolean N;
    private boolean O;
    private int P;

    /* renamed from: a  reason: collision with root package name */
    protected i0 f30034a;

    /* renamed from: b  reason: collision with root package name */
    protected int[] f30035b;

    /* renamed from: c  reason: collision with root package name */
    protected Map<Integer, x> f30036c;

    /* renamed from: d  reason: collision with root package name */
    protected x f30037d;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f30038e;

    /* renamed from: f  reason: collision with root package name */
    private List<h2> f30039f;

    /* renamed from: g  reason: collision with root package name */
    d1 f30040g;

    /* renamed from: h  reason: collision with root package name */
    protected d1 f30041h;

    /* renamed from: i  reason: collision with root package name */
    protected d1 f30042i;

    /* renamed from: j  reason: collision with root package name */
    protected b f30043j;

    /* renamed from: k  reason: collision with root package name */
    protected boolean f30044k;

    /* renamed from: l  reason: collision with root package name */
    protected boolean f30045l;

    /* renamed from: m  reason: collision with root package name */
    protected boolean f30046m;

    /* renamed from: n  reason: collision with root package name */
    protected int f30047n;

    /* renamed from: o  reason: collision with root package name */
    protected boolean f30048o;

    /* renamed from: p  reason: collision with root package name */
    protected int f30049p;

    /* renamed from: q  reason: collision with root package name */
    protected int f30050q;

    /* renamed from: r  reason: collision with root package name */
    protected char f30051r;

    /* renamed from: s  reason: collision with root package name */
    protected i1 f30052s;

    /* renamed from: t  reason: collision with root package name */
    protected byte[] f30053t;

    /* renamed from: u  reason: collision with root package name */
    protected Key f30054u;

    /* renamed from: v  reason: collision with root package name */
    protected Certificate f30055v;

    /* renamed from: w  reason: collision with root package name */
    protected String f30056w;

    /* renamed from: x  reason: collision with root package name */
    private boolean f30057x;

    /* renamed from: y  reason: collision with root package name */
    private boolean f30058y;

    /* renamed from: z  reason: collision with root package name */
    protected List<h2> f30059z;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: PdfReader.java */
    /* loaded from: classes4.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private final w2 f30060a;

        /* renamed from: b  reason: collision with root package name */
        private List<h2> f30061b;

        /* renamed from: c  reason: collision with root package name */
        private int f30062c;

        /* renamed from: d  reason: collision with root package name */
        private x f30063d;

        /* renamed from: e  reason: collision with root package name */
        private int f30064e;

        /* renamed from: f  reason: collision with root package name */
        private List<d1> f30065f;

        /* renamed from: g  reason: collision with root package name */
        private boolean f30066g;

        private void g(g0 g0Var) {
            d1 d1Var = (d1) w2.m1(g0Var);
            if (d1Var == null) {
                return;
            }
            p0 t10 = d1Var.t(a2.I6);
            int i10 = 0;
            if (t10 == null) {
                d1Var.D(a2.Tb, a2.f29308z8);
                List<d1> list = this.f30065f;
                d1 d1Var2 = list.get(list.size() - 1);
                for (a2 a2Var : d1Var2.A()) {
                    if (d1Var.s(a2Var) == null) {
                        d1Var.D(a2Var, d1Var2.s(a2Var));
                    }
                }
                a2 a2Var2 = a2.f29199q7;
                if (d1Var.s(a2Var2) == null) {
                    com.lowagie.text.e0 e0Var = PageSize.LETTER;
                    d1Var.D(a2Var2, new p0(new float[]{0.0f, 0.0f, e0Var.B(), e0Var.E()}));
                }
                this.f30061b.add(g0Var);
                return;
            }
            d1Var.D(a2.Tb, a2.D8);
            k(d1Var);
            while (true) {
                if (i10 >= t10.I()) {
                    break;
                }
                h2 E = t10.E(i10);
                if (!E.h()) {
                    while (i10 < t10.I()) {
                        t10.G(i10);
                    }
                } else {
                    if (E instanceof g0) {
                        g((g0) E);
                    } else if (E instanceof d1) {
                        h((d1) E);
                    }
                    i10++;
                }
            }
            j();
        }

        private void h(d1 d1Var) {
            p0 t10 = d1Var.t(a2.I6);
            if (t10 != null) {
                d1Var.D(a2.Tb, a2.D8);
                k(d1Var);
                int i10 = 0;
                while (true) {
                    if (i10 >= t10.I()) {
                        break;
                    }
                    h2 E = t10.E(i10);
                    if (!E.h()) {
                        while (i10 < t10.I()) {
                            t10.G(i10);
                        }
                    } else {
                        if (E instanceof g0) {
                            g((g0) E);
                        } else if (E instanceof d1) {
                            h((d1) E);
                        }
                        i10++;
                    }
                }
                j();
            }
        }

        private void j() {
            List<d1> list = this.f30065f;
            list.remove(list.size() - 1);
        }

        private void k(d1 d1Var) {
            a2[] a2VarArr;
            List<d1> list;
            d1 d1Var2 = new d1();
            if (!this.f30065f.isEmpty()) {
                d1Var2.E(this.f30065f.get(list.size() - 1));
            }
            for (a2 a2Var : w2.Q) {
                h2 s10 = d1Var.s(a2Var);
                if (s10 != null) {
                    d1Var2.D(a2Var, s10);
                }
            }
            this.f30065f.add(d1Var2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o(List<Integer> list) {
            boolean z10;
            x xVar = new x();
            ArrayList<Integer> arrayList = new ArrayList();
            int p10 = p();
            for (Integer num : list) {
                if (num.intValue() >= 1 && num.intValue() <= p10 && xVar.g(num.intValue(), 1) == 0) {
                    arrayList.add(num);
                }
            }
            if (this.f30060a.K) {
                for (int i10 = 1; i10 <= p10; i10++) {
                    d(i10);
                    n();
                }
            }
            g0 g0Var = (g0) this.f30060a.f30042i.s(a2.D8);
            d1 d1Var = (d1) w2.m1(g0Var);
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            p0 p0Var = new p0();
            for (Integer num2 : arrayList) {
                int intValue = num2.intValue();
                g0 d10 = d(intValue);
                n();
                p0Var.s(d10);
                arrayList2.add(d10);
                b(intValue).D(a2.H8, g0Var);
            }
            com.lowagie.text.pdf.a c02 = this.f30060a.c0();
            if (c02.b().size() > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            for (int i11 = 1; i11 <= p10; i11++) {
                if (!xVar.b(i11)) {
                    if (z10) {
                        c02.g(i11);
                    }
                    int number = d(i11).getNumber();
                    this.f30060a.f30039f.set(number, null);
                    if (this.f30060a.K) {
                        int[] iArr = this.f30060a.f30035b;
                        int i12 = number * 2;
                        iArr[i12] = -1;
                        iArr[i12 + 1] = 0;
                    }
                }
            }
            d1Var.D(a2.f29011b3, new d2(arrayList.size()));
            d1Var.D(a2.I6, p0Var);
            this.f30063d = null;
            this.f30061b = arrayList2;
        }

        public d1 b(int i10) {
            return (d1) w2.m1(d(i10));
        }

        public d1 c(int i10) {
            d1 b10 = b(i10);
            m(i10);
            return b10;
        }

        public g0 d(int i10) {
            int i11 = i10 - 1;
            if (i11 >= 0) {
                try {
                    if (i11 < p()) {
                        List<h2> list = this.f30061b;
                        if (list != null) {
                            return (g0) list.get(i11);
                        }
                        int c10 = this.f30063d.c(i11);
                        if (c10 == 0) {
                            g0 e10 = e(i11);
                            if (this.f30060a.J == -1) {
                                this.f30064e = -1;
                            } else {
                                this.f30064e = i11;
                            }
                            this.f30060a.J = -1;
                            this.f30063d.g(i11, e10.getNumber());
                            if (this.f30066g) {
                                this.f30064e = -1;
                            }
                            return e10;
                        }
                        if (this.f30064e != i11) {
                            this.f30064e = -1;
                        }
                        if (this.f30066g) {
                            this.f30064e = -1;
                        }
                        return new g0(this.f30060a, c10);
                    }
                    return null;
                } catch (Exception e11) {
                    throw new ExceptionConverter(e11);
                }
            }
            return null;
        }

        protected g0 e(int i10) {
            a2[] a2VarArr;
            int i11;
            d1 d1Var = new d1();
            d1 d1Var2 = this.f30060a.f30040g;
            int i12 = 0;
            while (true) {
                for (a2 a2Var : w2.Q) {
                    h2 s10 = d1Var2.s(a2Var);
                    if (s10 != null) {
                        d1Var.D(a2Var, s10);
                    }
                }
                Iterator<h2> it2 = ((p0) w2.v1(d1Var2.s(a2.I6))).D().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        g0 g0Var = (g0) it2.next();
                        d1 d1Var3 = (d1) w2.m1(g0Var);
                        int i13 = this.f30060a.J;
                        h2 v12 = w2.v1(d1Var3.s(a2.f29011b3));
                        this.f30060a.J = i13;
                        if (v12 != null && v12.q() == 2) {
                            i11 = ((d2) v12).u();
                        } else {
                            i11 = 1;
                        }
                        int i14 = i11 + i12;
                        if (i10 < i14) {
                            if (v12 == null) {
                                d1Var3.C(d1Var);
                                return g0Var;
                            }
                            this.f30060a.e2();
                            d1Var2 = d1Var3;
                        } else {
                            this.f30060a.e2();
                            i12 = i14;
                        }
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public void f(int i10, g0 g0Var) {
            int i11 = i10 - 1;
            List<h2> list = this.f30061b;
            if (list != null) {
                if (i11 >= list.size()) {
                    this.f30061b.add(g0Var);
                    return;
                } else {
                    this.f30061b.add(i11, g0Var);
                    return;
                }
            }
            this.f30062c++;
            this.f30064e = -1;
            if (i11 >= p()) {
                this.f30063d.g(p(), g0Var.getNumber());
                return;
            }
            x xVar = new x((this.f30063d.j() + 1) * 2);
            Iterator d10 = this.f30063d.d();
            while (d10.hasNext()) {
                x.a aVar = (x.a) d10.next();
                int a10 = aVar.a();
                if (a10 >= i11) {
                    a10++;
                }
                xVar.g(a10, aVar.b());
            }
            xVar.g(i11, g0Var.getNumber());
            this.f30063d = xVar;
        }

        void i() {
            x xVar = this.f30063d;
            if (xVar != null && !this.f30066g) {
                this.f30066g = true;
                xVar.a();
            }
        }

        void l() {
            if (this.f30061b != null) {
                return;
            }
            this.f30063d = null;
            this.f30061b = new ArrayList();
            this.f30065f = new ArrayList();
            h2 s10 = this.f30060a.f30042i.s(a2.D8);
            if (s10 instanceof g0) {
                g((g0) s10);
            } else if (s10 instanceof d1) {
                h((d1) s10);
            }
            this.f30065f = null;
            this.f30060a.f30040g.D(a2.f29011b3, new d2(this.f30061b.size()));
        }

        public void m(int i10) {
            int i11;
            if (this.f30063d == null || i10 - 1 < 0 || i11 >= p() || i11 != this.f30064e) {
                return;
            }
            this.f30064e = -1;
            this.f30060a.J = this.f30063d.c(i11);
            this.f30060a.e2();
            this.f30063d.i(i11);
        }

        public void n() {
            if (this.f30063d == null) {
                return;
            }
            this.f30064e = -1;
        }

        int p() {
            List<h2> list = this.f30061b;
            if (list != null) {
                return list.size();
            }
            return this.f30062c;
        }

        private b(w2 w2Var) {
            this.f30064e = -1;
            this.f30060a = w2Var;
            if (w2Var.K) {
                this.f30063d = new x();
                this.f30062c = ((d2) w2.v1(w2Var.f30040g.s(a2.f29011b3))).u();
                return;
            }
            l();
        }
    }

    public w2(String str) {
        this(str, (byte[]) null);
    }

    public static com.lowagie.text.e0 B0(p0 p0Var) {
        float t10 = ((d2) v1(p0Var.E(0))).t();
        float t11 = ((d2) v1(p0Var.E(1))).t();
        float t12 = ((d2) v1(p0Var.E(2))).t();
        float t13 = ((d2) v1(p0Var.E(3))).t();
        return new com.lowagie.text.e0(Math.min(t10, t12), Math.min(t11, t13), Math.max(t10, t12), Math.max(t11, t13));
    }

    public static byte[] B1(h0 h0Var) {
        t3 A1 = h0Var.R().A1();
        try {
            A1.n();
            return C1(h0Var, A1);
        } finally {
            try {
                A1.close();
            } catch (Exception unused) {
            }
        }
    }

    public static byte[] C1(h0 h0Var, t3 t3Var) {
        h2 v12 = v1(h0Var.s(a2.N4));
        byte[] E1 = E1(h0Var, t3Var);
        List<h2> t10 = t(new ArrayList(), v12);
        List<h2> arrayList = new ArrayList<>();
        h2 v13 = v1(h0Var.s(a2.f29255v3));
        if (v13 == null || (!v13.g() && !v13.f())) {
            v13 = v1(h0Var.s(a2.W3));
        }
        if (v13 != null) {
            if (v13.g()) {
                arrayList.add(v13);
            } else if (v13.f()) {
                arrayList = ((p0) v13).D();
            }
        }
        for (int i10 = 0; i10 < t10.size(); i10++) {
            String h2Var = v1(t10.get(i10)).toString();
            h2Var.hashCode();
            char c10 = 65535;
            switch (h2Var.hashCode()) {
                case -1801941587:
                    if (h2Var.equals("/ASCII85Decode")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -944424597:
                    if (h2Var.equals("/FlateDecode")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case -688119672:
                    if (h2Var.equals("/LZWDecode")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 47445:
                    if (h2Var.equals("/Fl")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 1464431:
                    if (h2Var.equals("/A85")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 1464994:
                    if (h2Var.equals("/AHx")) {
                        c10 = 5;
                        break;
                    }
                    break;
                case 1132692135:
                    if (h2Var.equals("/ASCIIHexDecode")) {
                        c10 = 6;
                        break;
                    }
                    break;
                case 1410962047:
                    if (h2Var.equals("/Crypt")) {
                        c10 = 7;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                case 4:
                    E1 = b(E1);
                    break;
                case 1:
                case 3:
                    E1 = d(E1);
                    if (i10 < arrayList.size()) {
                        E1 = x(E1, arrayList.get(i10));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    E1 = k(E1);
                    if (i10 < arrayList.size()) {
                        E1 = x(E1, arrayList.get(i10));
                        break;
                    } else {
                        break;
                    }
                case 5:
                case 6:
                    E1 = c(E1);
                    break;
                case 7:
                    break;
                default:
                    throw new UnsupportedPdfException(p003if.a.c("the.filter.1.is.not.supported", h2Var));
            }
        }
        return E1;
    }

    public static byte[] D1(h0 h0Var) {
        t3 A1 = h0Var.R().A1();
        try {
            A1.n();
            return E1(h0Var, A1);
        } finally {
            try {
                A1.close();
            } catch (Exception unused) {
            }
        }
    }

    public static byte[] E1(h0 h0Var, t3 t3Var) {
        boolean z10;
        w2 R2 = h0Var.R();
        if (h0Var.Q() < 0) {
            return h0Var.d();
        }
        byte[] bArr = new byte[h0Var.N()];
        t3Var.t(h0Var.Q());
        t3Var.readFully(bArr);
        i1 s02 = R2.s0();
        if (s02 != null) {
            Iterator<h2> it2 = t(new ArrayList(), v1(h0Var.s(a2.N4))).iterator();
            while (true) {
                if (it2.hasNext()) {
                    h2 v12 = v1(it2.next());
                    if (v12 != null && v12.toString().equals("/Crypt")) {
                        z10 = true;
                        break;
                    }
                } else {
                    z10 = false;
                    break;
                }
            }
            if (!z10) {
                s02.u(h0Var.P(), h0Var.O());
                return s02.j(bArr);
            }
        }
        return bArr;
    }

    public static h2 O1(h2 h2Var) {
        if (h2Var == null || h2Var.j()) {
            return null;
        }
        h2 v12 = v1(h2Var);
        if (h2Var.h()) {
            g0 g0Var = (g0) h2Var;
            w2 s10 = g0Var.s();
            int number = g0Var.getNumber();
            s10.f30039f.set(number, null);
            if (s10.K) {
                s10.f30035b[number * 2] = -1;
            }
        }
        return v12;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ef, code lost:
        if (r9.toString().equals(com.microsoft.identity.common.java.telemetry.TelemetryEventStrings.Value.FALSE) != false) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0111, code lost:
        if (r9.toString().equals(com.microsoft.identity.common.java.telemetry.TelemetryEventStrings.Value.FALSE) != false) goto L37;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void R1() {
        /*
            Method dump skipped, instructions count: 1239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lowagie.text.pdf.w2.R1():void");
    }

    private void T(int i10) {
        if (i10 == 0) {
            return;
        }
        int[] iArr = this.f30035b;
        if (iArr == null) {
            this.f30035b = new int[i10];
        } else if (iArr.length < i10) {
            int[] iArr2 = new int[i10];
            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
            this.f30035b = iArr2;
        }
    }

    private boolean V(byte[] bArr, byte[] bArr2, int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (bArr[i11] != bArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    private static boolean a0(byte[] bArr, byte[] bArr2) {
        int length = bArr2.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (bArr[i10] != bArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    public static byte[] b(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int[] iArr = new int[5];
        int i10 = 0;
        for (byte b10 : bArr) {
            int i11 = b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (i11 == 126) {
                break;
            }
            if (!i0.p(i11)) {
                if (i11 == 122 && i10 == 0) {
                    byteArrayOutputStream.write(0);
                    byteArrayOutputStream.write(0);
                    byteArrayOutputStream.write(0);
                    byteArrayOutputStream.write(0);
                } else if (i11 >= 33 && i11 <= 117) {
                    iArr[i10] = i11 - 33;
                    i10++;
                    if (i10 == 5) {
                        int i12 = 0;
                        for (int i13 = 0; i13 < 5; i13++) {
                            i12 = (i12 * 85) + iArr[i13];
                        }
                        byteArrayOutputStream.write((byte) (i12 >> 24));
                        byteArrayOutputStream.write((byte) (i12 >> 16));
                        byteArrayOutputStream.write((byte) (i12 >> 8));
                        byteArrayOutputStream.write((byte) i12);
                        i10 = 0;
                    }
                } else {
                    throw new RuntimeException(p003if.a.a("illegal.character.in.ascii85decode"));
                }
            }
        }
        if (i10 == 2) {
            byteArrayOutputStream.write((byte) (((((((((iArr[0] * 85) * 85) * 85) * 85) + (((iArr[1] * 85) * 85) * 85)) + 614125) + 7225) + 85) >> 24));
        } else if (i10 == 3) {
            int i14 = (iArr[0] * 85 * 85 * 85 * 85) + (iArr[1] * 85 * 85 * 85) + (iArr[2] * 85 * 85) + 7225 + 85;
            byteArrayOutputStream.write((byte) (i14 >> 24));
            byteArrayOutputStream.write((byte) (i14 >> 16));
        } else if (i10 == 4) {
            int i15 = (iArr[0] * 85 * 85 * 85 * 85) + (iArr[1] * 85 * 85 * 85) + (iArr[2] * 85 * 85) + (iArr[3] * 85) + 85;
            byteArrayOutputStream.write((byte) (i15 >> 24));
            byteArrayOutputStream.write((byte) (i15 >> 16));
            byteArrayOutputStream.write((byte) (i15 >> 8));
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] c(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        boolean z10 = true;
        int i10 = 0;
        for (byte b10 : bArr) {
            int i11 = b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (i11 == 62) {
                break;
            }
            if (!i0.p(i11)) {
                int h10 = i0.h(i11);
                if (h10 != -1) {
                    if (z10) {
                        i10 = h10;
                    } else {
                        byteArrayOutputStream.write((byte) ((i10 << 4) + h10));
                    }
                    z10 = !z10;
                } else {
                    throw new RuntimeException(p003if.a.a("illegal.character.in.asciihexdecode"));
                }
            }
        }
        if (!z10) {
            byteArrayOutputStream.write((byte) (i10 << 4));
        }
        return byteArrayOutputStream.toByteArray();
    }

    public static byte[] d(byte[] bArr) {
        byte[] f10 = f(bArr, true);
        if (f10 == null) {
            return f(bArr, false);
        }
        return f10;
    }

    public static byte[] f(byte[] bArr, boolean z10) {
        int i10;
        InflaterInputStream inflaterInputStream = new InflaterInputStream(new ByteArrayInputStream(bArr));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (z10) {
            i10 = 4092;
        } else {
            i10 = 1;
        }
        byte[] bArr2 = new byte[i10];
        while (true) {
            try {
                int read = inflaterInputStream.read(bArr2);
                if (read >= 0) {
                    byteArrayOutputStream.write(bArr2, 0, read);
                } else {
                    inflaterInputStream.close();
                    byteArrayOutputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
            } catch (Exception unused) {
                if (z10) {
                    return null;
                }
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    public static void f2(h2 h2Var) {
        int i10;
        if (h2Var == null || !h2Var.h() || !(h2Var instanceof g0)) {
            return;
        }
        g0 g0Var = (g0) h2Var;
        w2 s10 = g0Var.s();
        if (s10.K && (i10 = s10.J) != -1 && i10 == g0Var.getNumber()) {
            s10.f30039f.set(s10.J, null);
        }
        s10.J = -1;
    }

    public static byte[] k(byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        new y().d(bArr, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public static h2 m1(h2 h2Var) {
        h2 q0Var;
        if (h2Var == null) {
            return null;
        }
        if (!h2Var.h()) {
            return h2Var;
        }
        try {
            g0 g0Var = (g0) h2Var;
            int number = g0Var.getNumber();
            boolean z10 = g0Var.s().O;
            h2 k12 = g0Var.s().k1(number);
            if (k12 == null) {
                return null;
            }
            if (z10) {
                int q10 = k12.q();
                if (q10 != 1) {
                    if (q10 != 4) {
                        if (q10 == 8) {
                            q0Var = new c2();
                        } else {
                            k12.o(g0Var);
                        }
                    } else {
                        q0Var = new a2(k12.d());
                    }
                } else {
                    q0Var = new q0(((q0) k12).r());
                }
                k12 = q0Var;
                k12.o(g0Var);
            }
            return k12;
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }

    public static h2 s1(h2 h2Var, h2 h2Var2) {
        g0 e10;
        h2 q0Var;
        if (h2Var == null) {
            return null;
        }
        if (!h2Var.h()) {
            if (h2Var2 != null && (e10 = h2Var2.e()) != null && e10.s().H1()) {
                int q10 = h2Var.q();
                if (q10 != 1) {
                    if (q10 != 4) {
                        if (q10 == 8) {
                            h2Var = new c2();
                        }
                        h2Var.o(e10);
                    } else {
                        q0Var = new a2(h2Var.d());
                    }
                } else {
                    q0Var = new q0(((q0) h2Var).r());
                }
                h2Var = q0Var;
                h2Var.o(e10);
            }
            return h2Var;
        }
        return m1(h2Var);
    }

    private static List<h2> t(List<h2> list, h2 h2Var) {
        if (h2Var != null) {
            if (h2Var.i()) {
                list.add(h2Var);
                return list;
            } else if (h2Var.f()) {
                return ((p0) h2Var).D();
            } else {
                return list;
            }
        }
        return list;
    }

    public static h2 t1(h2 h2Var, h2 h2Var2) {
        return w(s1(h2Var, h2Var2));
    }

    private void v(h0 h0Var) {
        int f10;
        int q10 = this.f30034a.q();
        int Q2 = h0Var.Q();
        h2 v12 = v1(h0Var.s(a2.T6));
        boolean z10 = true;
        int i10 = 0;
        if (v12 != null && v12.q() == 2) {
            int u10 = ((d2) v12).u();
            int i11 = u10 + Q2;
            if (i11 <= q10 - 20) {
                this.f30034a.w(i11);
                String v10 = this.f30034a.v(20);
                if (v10.startsWith("\nendstream") || v10.startsWith("\r\nendstream") || v10.startsWith("\rendstream") || v10.startsWith("endstream")) {
                    z10 = false;
                }
            }
            i10 = u10;
        }
        if (z10) {
            byte[] bArr = new byte[16];
            this.f30034a.w(Q2);
            while (true) {
                f10 = this.f30034a.f();
                if (!this.f30034a.u(bArr)) {
                    break;
                } else if (a0(bArr, R)) {
                    break;
                } else if (a0(bArr, S)) {
                    int i12 = f10 - 16;
                    this.f30034a.w(i12);
                    int indexOf = this.f30034a.v(16).indexOf("endstream");
                    if (indexOf >= 0) {
                        f10 = i12 + indexOf;
                    }
                }
            }
            i10 = f10 - Q2;
        }
        h0Var.T(i10);
    }

    public static h2 v1(h2 h2Var) {
        h2 m12 = m1(h2Var);
        f2(h2Var);
        return m12;
    }

    public static h2 w(h2 h2Var) {
        if (h2Var != null && !(h2Var instanceof c2)) {
            return h2Var;
        }
        return null;
    }

    public static h2 w1(h2 h2Var, h2 h2Var2) {
        h2 s12 = s1(h2Var, h2Var2);
        f2(h2Var);
        return s12;
    }

    public static byte[] x(byte[] bArr, h2 h2Var) {
        int i10;
        int i11;
        int i12;
        if (h2Var != null && h2Var.g()) {
            d1 d1Var = (d1) h2Var;
            h2 m12 = m1(d1Var.s(a2.f29005a9));
            if (m12 != null && m12.k()) {
                if (((d2) m12).u() < 10) {
                    return bArr;
                }
                h2 m13 = m1(d1Var.s(a2.T2));
                if (m13 != null && m13.k()) {
                    i10 = ((d2) m13).u();
                } else {
                    i10 = 1;
                }
                h2 m14 = m1(d1Var.s(a2.L2));
                if (m14 != null && m14.k()) {
                    i11 = ((d2) m14).u();
                } else {
                    i11 = 1;
                }
                h2 m15 = m1(d1Var.s(a2.f29047e0));
                if (m15 != null && m15.k()) {
                    i12 = ((d2) m15).u();
                } else {
                    i12 = 8;
                }
                DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(bArr));
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
                int i13 = (i11 * i12) / 8;
                int i14 = (((i11 * i10) * i12) + 7) / 8;
                byte[] bArr2 = new byte[i14];
                byte[] bArr3 = new byte[i14];
                while (true) {
                    try {
                        int read = dataInputStream.read();
                        if (read < 0) {
                            return byteArrayOutputStream.toByteArray();
                        }
                        int i15 = 0;
                        dataInputStream.readFully(bArr2, 0, i14);
                        if (read != 0) {
                            if (read != 1) {
                                if (read != 2) {
                                    if (read != 3) {
                                        if (read == 4) {
                                            while (i15 < i13) {
                                                bArr2[i15] = (byte) (bArr2[i15] + bArr3[i15]);
                                                i15++;
                                            }
                                            for (int i16 = i13; i16 < i14; i16++) {
                                                int i17 = i16 - i13;
                                                int i18 = bArr2[i17] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                                                int i19 = bArr3[i16] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                                                int i20 = bArr3[i17] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                                                int i21 = (i18 + i19) - i20;
                                                int abs = Math.abs(i21 - i18);
                                                int abs2 = Math.abs(i21 - i19);
                                                int abs3 = Math.abs(i21 - i20);
                                                if (abs > abs2 || abs > abs3) {
                                                    if (abs2 <= abs3) {
                                                        i18 = i19;
                                                    } else {
                                                        i18 = i20;
                                                    }
                                                }
                                                bArr2[i16] = (byte) (bArr2[i16] + ((byte) i18));
                                            }
                                        } else {
                                            throw new RuntimeException(p003if.a.a("png.filter.unknown"));
                                        }
                                    } else {
                                        while (i15 < i13) {
                                            bArr2[i15] = (byte) (bArr2[i15] + (bArr3[i15] / 2));
                                            i15++;
                                        }
                                        for (int i22 = i13; i22 < i14; i22++) {
                                            bArr2[i22] = (byte) (bArr2[i22] + (((bArr2[i22 - i13] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + (bArr3[i22] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)) / 2));
                                        }
                                    }
                                } else {
                                    while (i15 < i14) {
                                        bArr2[i15] = (byte) (bArr2[i15] + bArr3[i15]);
                                        i15++;
                                    }
                                }
                            } else {
                                for (int i23 = i13; i23 < i14; i23++) {
                                    bArr2[i23] = (byte) (bArr2[i23] + bArr2[i23 - i13]);
                                }
                            }
                        }
                        try {
                            byteArrayOutputStream.write(bArr2);
                        } catch (IOException unused) {
                        }
                        byte[] bArr4 = bArr3;
                        bArr3 = bArr2;
                        bArr2 = bArr4;
                    } catch (Exception unused2) {
                        return byteArrayOutputStream.toByteArray();
                    }
                }
            } else {
                return bArr;
            }
        } else {
            return bArr;
        }
    }

    public static h2 x1(h2 h2Var) {
        return w(v1(h2Var));
    }

    public t3 A1() {
        return this.f30034a.j();
    }

    public int C0() {
        return this.f30043j.p();
    }

    public d1 F1() {
        return this.f30041h;
    }

    public byte[] G0(int i10, t3 t3Var) {
        d1 R0 = R0(i10);
        if (R0 == null) {
            return null;
        }
        h2 v12 = v1(R0.s(a2.Z2));
        if (v12 == null) {
            return new byte[0];
        }
        if (v12.l()) {
            return C1((h0) v12, t3Var);
        }
        if (v12.f()) {
            p0 p0Var = (p0) v12;
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            for (int i11 = 0; i11 < p0Var.I(); i11++) {
                h2 v13 = v1(p0Var.E(i11));
                if (v13 != null && v13.l()) {
                    byteArrayOutputStream.write(C1((h0) v13, t3Var));
                    if (i11 != p0Var.I() - 1) {
                        byteArrayOutputStream.write(10);
                    }
                }
            }
            return byteArrayOutputStream.toByteArray();
        }
        return new byte[0];
    }

    public int G1() {
        return this.f30039f.size();
    }

    public boolean H1() {
        return this.O;
    }

    public d1 I0(int i10) {
        d1 b10 = this.f30043j.b(i10);
        if (b10 == null) {
            return null;
        }
        if (this.O) {
            b10.o(this.f30043j.d(i10));
        }
        return b10;
    }

    public boolean I1() {
        return this.f30045l;
    }

    public boolean J1() {
        return this.I;
    }

    public boolean K1() {
        return this.f30038e;
    }

    public final boolean L1() {
        if (this.f30045l && !this.f30057x && !this.f30058y) {
            return false;
        }
        return true;
    }

    public boolean M1() {
        return this.f30046m;
    }

    public boolean N1() {
        return this.f30048o;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void P1(h2 h2Var) {
        if (h2Var == null) {
            return;
        }
        if ((h2Var instanceof u1) && !h2Var.h()) {
            return;
        }
        int q10 = h2Var.q();
        if (q10 != 5) {
            if (q10 != 6 && q10 != 7) {
                if (q10 == 10) {
                    int number = ((g0) h2Var).getNumber();
                    this.f30039f.set(number, null);
                    this.f30047n = number;
                    P1(this.f30039f.get(number));
                    return;
                }
                return;
            }
            d1 d1Var = (d1) h2Var;
            for (a2 a2Var : d1Var.A()) {
                P1(d1Var.s(a2Var));
            }
            return;
        }
        p0 p0Var = (p0) h2Var;
        for (int i10 = 0; i10 < p0Var.I(); i10++) {
            P1(p0Var.E(i10));
        }
    }

    protected p0 Q1() {
        p0 p0Var = new p0();
        while (true) {
            h2 W1 = W1();
            int i10 = -W1.q();
            if (i10 == 6) {
                return p0Var;
            }
            if (i10 == 8) {
                this.f30034a.x(p003if.a.a("unexpected.gt.gt"));
            }
            p0Var.s(W1);
        }
    }

    public d1 R0(int i10) {
        d1 I0 = I0(i10);
        this.f30043j.m(i10);
        return I0;
    }

    protected d1 S1() {
        d1 d1Var = new d1();
        while (true) {
            this.f30034a.s();
            if (this.f30034a.m() == 8) {
                return d1Var;
            }
            if (this.f30034a.m() != 3) {
                this.f30034a.x(p003if.a.a("dictionary.key.is.not.a.name"));
            }
            a2 a2Var = new a2(this.f30034a.l(), false);
            h2 W1 = W1();
            int i10 = -W1.q();
            if (i10 == 8) {
                this.f30034a.x(p003if.a.a("unexpected.gt.gt"));
            }
            if (i10 == 6) {
                this.f30034a.x(p003if.a.a("unexpected.close.bracket"));
            }
            d1Var.D(a2Var, W1);
        }
    }

    public g0 T0(int i10) {
        return this.f30043j.d(i10);
    }

    protected void T1() {
        int i10;
        h2 h2Var;
        ArrayList<h2> arrayList = new ArrayList();
        int i11 = 2;
        ArrayList arrayList2 = new ArrayList(this.f30035b.length / 2);
        this.f30039f = arrayList2;
        arrayList2.addAll(Collections.nCopies(this.f30035b.length / 2, null));
        while (true) {
            int[] iArr = this.f30035b;
            if (i11 >= iArr.length) {
                break;
            }
            int i12 = iArr[i11];
            if (i12 > 0 && (iArr.length <= (i10 = i11 + 1) || iArr[i10] <= 0)) {
                this.f30034a.w(i12);
                this.f30034a.s();
                if (this.f30034a.m() != 1) {
                    this.f30034a.x(p003if.a.a("invalid.object.number"));
                }
                this.F = this.f30034a.n();
                this.f30034a.s();
                if (this.f30034a.m() != 1) {
                    this.f30034a.x(p003if.a.a("invalid.generation.number"));
                }
                this.G = this.f30034a.n();
                this.f30034a.s();
                if (!this.f30034a.l().equals("obj")) {
                    this.f30034a.x(p003if.a.a("token.obj.expected"));
                }
                try {
                    h2Var = W1();
                    if (h2Var.l()) {
                        arrayList.add(h2Var);
                    }
                } catch (Exception unused) {
                    h2Var = null;
                }
                this.f30039f.set(i11 / 2, h2Var);
            }
            i11 += 2;
        }
        for (h2 h2Var2 : arrayList) {
            v((h0) h2Var2);
        }
        R1();
        Map<Integer, x> map = this.f30036c;
        if (map != null) {
            for (Map.Entry<Integer, x> entry : map.entrySet()) {
                int intValue = entry.getKey().intValue();
                U1((h0) this.f30039f.get(intValue), entry.getValue());
                this.f30039f.set(intValue, null);
            }
            this.f30036c = null;
        }
        this.f30035b = null;
    }

    protected void U1(h0 h0Var, x xVar) {
        int u10 = h0Var.x(a2.O4).u();
        int u11 = h0Var.x(a2.f29307z7).u();
        byte[] C1 = C1(h0Var, this.f30034a.e());
        i0 i0Var = this.f30034a;
        this.f30034a = new i0(C1);
        try {
            int[] iArr = new int[u11];
            int[] iArr2 = new int[u11];
            boolean z10 = true;
            for (int i10 = 0; i10 < u11; i10++) {
                z10 = this.f30034a.r();
                if (!z10) {
                    break;
                }
                if (this.f30034a.m() == 1) {
                    iArr2[i10] = this.f30034a.n();
                    z10 = this.f30034a.r();
                    if (!z10) {
                        break;
                    } else if (this.f30034a.m() == 1) {
                        iArr[i10] = this.f30034a.n() + u10;
                    }
                }
                z10 = false;
                break;
            }
            if (z10) {
                for (int i11 = 0; i11 < u11; i11++) {
                    if (xVar.b(i11)) {
                        this.f30034a.w(iArr[i11]);
                        this.f30039f.set(iArr2[i11], W1());
                    }
                }
                return;
            }
            throw new InvalidPdfException(p003if.a.a("error.reading.objstm"));
        } finally {
            this.f30034a = i0Var;
        }
    }

    protected h2 V1(h0 h0Var, int i10) {
        int u10 = h0Var.x(a2.O4).u();
        byte[] C1 = C1(h0Var, this.f30034a.e());
        i0 i0Var = this.f30034a;
        this.f30034a = new i0(C1);
        int i11 = i10 + 1;
        boolean z10 = false;
        boolean z11 = true;
        int i12 = 0;
        for (int i13 = 0; i13 < i11; i13++) {
            try {
                z11 = this.f30034a.r();
                if (!z11) {
                    break;
                } else if (this.f30034a.m() != 1) {
                    break;
                } else {
                    z11 = this.f30034a.r();
                    if (!z11) {
                        break;
                    } else if (this.f30034a.m() != 1) {
                        break;
                    } else {
                        i12 = this.f30034a.n() + u10;
                    }
                }
            } catch (Throwable th2) {
                this.f30034a = i0Var;
                throw th2;
            }
        }
        z10 = z11;
        if (z10) {
            this.f30034a.w(i12);
            h2 W1 = W1();
            this.f30034a = i0Var;
            return W1;
        }
        throw new InvalidPdfException(p003if.a.a("error.reading.objstm"));
    }

    protected h2 W1() {
        boolean r10;
        int t10;
        this.f30034a.s();
        int m10 = this.f30034a.m();
        if (m10 != 1) {
            if (m10 != 2) {
                if (m10 != 3) {
                    if (m10 != 5) {
                        if (m10 != 7) {
                            if (m10 != 9) {
                                if (m10 != 11) {
                                    String l10 = this.f30034a.l();
                                    if ("null".equals(l10)) {
                                        if (this.P == 0) {
                                            return new c2();
                                        }
                                        return c2.f29378d;
                                    } else if ("true".equals(l10)) {
                                        if (this.P == 0) {
                                            return new q0(true);
                                        }
                                        return q0.f29843e;
                                    } else if (TelemetryEventStrings.Value.FALSE.equals(l10)) {
                                        if (this.P == 0) {
                                            return new q0(false);
                                        }
                                        return q0.f29844f;
                                    } else {
                                        return new y1(-m10, this.f30034a.l());
                                    }
                                }
                                throw new IOException(p003if.a.a("unexpected.end.of.file"));
                            }
                            return new g0(this, this.f30034a.i(), this.f30034a.g());
                        }
                        this.P++;
                        d1 S1 = S1();
                        this.P--;
                        int f10 = this.f30034a.f();
                        do {
                            r10 = this.f30034a.r();
                            if (!r10) {
                                break;
                            }
                        } while (this.f30034a.m() == 4);
                        if (r10 && this.f30034a.l().equals("stream")) {
                            while (true) {
                                t10 = this.f30034a.t();
                                if (t10 != 32 && t10 != 9 && t10 != 0 && t10 != 12) {
                                    break;
                                }
                            }
                            if (t10 != 10) {
                                t10 = this.f30034a.t();
                            }
                            if (t10 != 10) {
                                this.f30034a.a(t10);
                            }
                            h0 h0Var = new h0(this, this.f30034a.f());
                            h0Var.E(S1);
                            h0Var.U(this.F, this.G);
                            return h0Var;
                        }
                        this.f30034a.w(f10);
                        return S1;
                    }
                    this.P++;
                    p0 Q1 = Q1();
                    this.P--;
                    return Q1;
                }
                a2 a2Var = a2.f29084gd.get(this.f30034a.l());
                if (this.P > 0 && a2Var != null) {
                    return a2Var;
                }
                return new a2(this.f30034a.l(), false);
            }
            i3 v10 = new i3(this.f30034a.l(), null).v(this.f30034a.o());
            v10.w(this.F, this.G);
            List<h2> list = this.f30059z;
            if (list != null) {
                list.add(v10);
            }
            return v10;
        }
        return new d2(this.f30034a.l());
    }

    public int X0(int i10) {
        return Z0(this.f30043j.c(i10));
    }

    protected void X1() {
        d1 u10 = this.f30041h.u(a2.f29018ba);
        this.f30042i = u10;
        this.f30040g = u10.u(a2.D8);
        this.f30043j = new b();
    }

    protected void Y1() {
        try {
            this.H = this.f30034a.e().f();
            this.f30051r = this.f30034a.c();
            try {
                b2();
            } catch (Exception e10) {
                try {
                    this.f30046m = true;
                    d2();
                    this.f30049p = -1;
                } catch (Exception e11) {
                    throw new InvalidPdfException(p003if.a.d("rebuild.failed.1.original.message.2", e11.getMessage(), e10.getMessage()));
                }
            }
            try {
                T1();
            } catch (Exception e12) {
                if (!(e12 instanceof BadPasswordException)) {
                    if (!this.f30046m && !this.N) {
                        this.f30046m = true;
                        this.f30045l = false;
                        d2();
                        this.f30049p = -1;
                        T1();
                    } else {
                        throw new InvalidPdfException(e12.getMessage());
                    }
                } else {
                    throw new BadPasswordException(e12.getMessage());
                }
            }
            this.f30059z.clear();
            X1();
            y();
            i2();
        } finally {
            try {
                this.f30034a.d();
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int Z0(d1 d1Var) {
        d2 x10 = d1Var.x(a2.f29030ca);
        if (x10 == null) {
            return 0;
        }
        int u10 = x10.u() % 360;
        if (u10 < 0) {
            return u10 + 360;
        }
        return u10;
    }

    protected h2 Z1(int i10) {
        this.f30059z.clear();
        int i11 = i10 * 2;
        int[] iArr = this.f30035b;
        int i12 = iArr[i11];
        h2 h2Var = null;
        if (i12 < 0) {
            return null;
        }
        int i13 = i11 + 1;
        int i14 = iArr[i13];
        if (i14 > 0) {
            i12 = this.f30037d.c(i14);
        }
        if (i12 == 0) {
            return null;
        }
        this.f30034a.w(i12);
        this.f30034a.s();
        if (this.f30034a.m() != 1) {
            this.f30034a.x(p003if.a.a("invalid.object.number"));
        }
        this.F = this.f30034a.n();
        this.f30034a.s();
        if (this.f30034a.m() != 1) {
            this.f30034a.x(p003if.a.a("invalid.generation.number"));
        }
        this.G = this.f30034a.n();
        this.f30034a.s();
        if (!this.f30034a.l().equals("obj")) {
            this.f30034a.x(p003if.a.a("token.obj.expected"));
        }
        try {
            h2 W1 = W1();
            Iterator<h2> it2 = this.f30059z.iterator();
            while (it2.hasNext()) {
                ((i3) it2.next()).r(this);
            }
            if (W1.l()) {
                v((h0) W1);
            }
            h2Var = W1;
        } catch (Exception unused) {
        }
        int[] iArr2 = this.f30035b;
        if (iArr2[i13] > 0) {
            h2Var = V1((h0) h2Var, iArr2[i11]);
        }
        this.f30039f.set(i10, h2Var);
        return h2Var;
    }

    public com.lowagie.text.e0 a1(int i10) {
        return b1(this.f30043j.c(i10));
    }

    protected boolean a2(int i10) {
        p0 p0Var;
        int i11;
        int i12;
        int i13;
        byte[] bArr;
        this.f30034a.w(i10);
        int i14 = 0;
        if (!this.f30034a.r()) {
            return false;
        }
        int i15 = 1;
        if (this.f30034a.m() != 1) {
            return false;
        }
        int n10 = this.f30034a.n();
        if (!this.f30034a.r() || this.f30034a.m() != 1) {
            return false;
        }
        if (!this.f30034a.r() || !this.f30034a.l().equals("obj")) {
            return false;
        }
        h2 W1 = W1();
        if (!W1.l()) {
            return false;
        }
        h0 h0Var = (h0) W1;
        if (!a2.Zc.equals(h0Var.s(a2.Tb))) {
            return false;
        }
        if (this.f30041h == null) {
            d1 d1Var = new d1();
            this.f30041h = d1Var;
            d1Var.E(h0Var);
        }
        h0Var.T(((d2) h0Var.s(a2.T6)).u());
        int u10 = ((d2) h0Var.s(a2.f29298ya)).u();
        h2 s10 = h0Var.s(a2.f29162n6);
        if (s10 == null) {
            p0Var = new p0();
            p0Var.u(new int[]{0, u10});
        } else {
            p0Var = (p0) s10;
        }
        p0 p0Var2 = (p0) h0Var.s(a2.Dc);
        h2 s11 = h0Var.s(a2.f29054e9);
        if (s11 != null) {
            i11 = ((d2) s11).u();
        } else {
            i11 = -1;
        }
        T(u10 * 2);
        if (this.f30036c == null && !this.K) {
            this.f30036c = new HashMap();
        }
        if (this.f30037d == null && this.K) {
            this.f30037d = new x();
        }
        byte[] C1 = C1(h0Var, this.f30034a.e());
        int[] iArr = new int[3];
        for (int i16 = 0; i16 < 3; i16++) {
            iArr[i16] = p0Var2.A(i16).u();
        }
        int i17 = 0;
        int i18 = 0;
        while (i17 < p0Var.I()) {
            int u11 = p0Var.A(i17).u();
            int u12 = p0Var.A(i17 + 1).u();
            T((u11 + u12) * 2);
            while (true) {
                int i19 = u12 - 1;
                if (u12 > 0) {
                    if (iArr[i14] > 0) {
                        int i20 = i14;
                        i13 = i20;
                        while (i20 < iArr[i14]) {
                            i20++;
                            i13 = (C1[i18] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) + (i13 << 8);
                            i18++;
                        }
                    } else {
                        i13 = i15;
                    }
                    int i21 = i14;
                    int i22 = i21;
                    while (i21 < iArr[i15]) {
                        int i23 = (i22 << 8) + (C1[i18] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                        i21++;
                        i18++;
                        i22 = i23;
                    }
                    int i24 = 0;
                    int i25 = 0;
                    while (i24 < iArr[2]) {
                        int i26 = (i25 << 8) + (C1[i18] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                        i24++;
                        i18++;
                        i25 = i26;
                    }
                    int i27 = u11 * 2;
                    int[] iArr2 = this.f30035b;
                    if (iArr2[i27] == 0) {
                        int i28 = i27 + 1;
                        if (iArr2[i28] == 0) {
                            if (i13 != 0) {
                                bArr = C1;
                                if (i13 != 1) {
                                    if (i13 == 2) {
                                        iArr2[i27] = i25;
                                        iArr2[i28] = i22;
                                        if (this.K) {
                                            this.f30037d.g(i22, 0);
                                        } else {
                                            Integer valueOf = Integer.valueOf(i22);
                                            x xVar = this.f30036c.get(valueOf);
                                            if (xVar == null) {
                                                x xVar2 = new x();
                                                xVar2.g(i25, 1);
                                                this.f30036c.put(valueOf, xVar2);
                                            } else {
                                                xVar.g(i25, 1);
                                            }
                                        }
                                    }
                                } else {
                                    iArr2[i27] = i22;
                                }
                            } else {
                                bArr = C1;
                                iArr2[i27] = -1;
                            }
                            u11++;
                            u12 = i19;
                            C1 = bArr;
                            i14 = 0;
                            i15 = 1;
                        }
                    }
                    bArr = C1;
                    u11++;
                    u12 = i19;
                    C1 = bArr;
                    i14 = 0;
                    i15 = 1;
                }
            }
            i17 += 2;
            i14 = 0;
            i15 = 1;
        }
        int i29 = n10 * 2;
        int i30 = i29 + 1;
        int[] iArr3 = this.f30035b;
        if (i30 < iArr3.length && iArr3[i30] == 0 && iArr3[i29] == 0) {
            i12 = -1;
            iArr3[i29] = -1;
        } else {
            i12 = -1;
        }
        if (i11 == i12) {
            return true;
        }
        return a2(i11);
    }

    public com.lowagie.text.e0 b1(d1 d1Var) {
        return B0(d1Var.t(a2.f29199q7));
    }

    protected void b2() {
        this.I = false;
        this.f30038e = false;
        i0 i0Var = this.f30034a;
        i0Var.w(i0Var.k());
        this.f30034a.r();
        if (this.f30034a.l().equals("startxref")) {
            this.f30034a.r();
            if (this.f30034a.m() == 1) {
                int n10 = this.f30034a.n();
                this.f30049p = n10;
                this.f30050q = this.f30034a.f();
                try {
                    if (a2(n10)) {
                        this.f30038e = true;
                        return;
                    }
                } catch (Exception unused) {
                }
                this.f30035b = null;
                this.f30034a.w(n10);
                d1 c22 = c2();
                this.f30041h = c22;
                while (true) {
                    d2 d2Var = (d2) c22.s(a2.f29054e9);
                    if (d2Var == null) {
                        return;
                    }
                    if (d2Var.u() != n10) {
                        this.f30034a.w(d2Var.u());
                        c22 = c2();
                    } else {
                        throw new InvalidPdfException(p003if.a.a("xref.infinite.loop"));
                    }
                }
            } else {
                throw new InvalidPdfException(p003if.a.a("startxref.is.not.followed.by.a.number"));
            }
        } else {
            throw new InvalidPdfException(p003if.a.a("startxref.not.found"));
        }
    }

    public com.lowagie.text.pdf.a c0() {
        return new com.lowagie.text.pdf.a(this, null);
    }

    protected d1 c2() {
        this.f30034a.s();
        if (!this.f30034a.l().equals("xref")) {
            this.f30034a.x(p003if.a.a("xref.subsection.not.found"));
        }
        while (true) {
            this.f30034a.s();
            if (this.f30034a.l().equals("trailer")) {
                break;
            }
            if (this.f30034a.m() != 1) {
                this.f30034a.x(p003if.a.a("object.number.of.the.first.object.in.this.xref.subsection.not.found"));
            }
            int n10 = this.f30034a.n();
            this.f30034a.s();
            if (this.f30034a.m() != 1) {
                this.f30034a.x(p003if.a.a("number.of.entries.in.this.xref.subsection.not.found"));
            }
            int n11 = this.f30034a.n() + n10;
            if (n10 == 1) {
                int f10 = this.f30034a.f();
                this.f30034a.s();
                int n12 = this.f30034a.n();
                this.f30034a.s();
                int n13 = this.f30034a.n();
                if (n12 == 0 && n13 == 65535) {
                    n10--;
                    n11--;
                }
                this.f30034a.w(f10);
            }
            T(n11 * 2);
            while (n10 < n11) {
                this.f30034a.s();
                int n14 = this.f30034a.n();
                this.f30034a.s();
                this.f30034a.s();
                int i10 = n10 * 2;
                if (this.f30034a.l().equals(cc.f23844q)) {
                    int[] iArr = this.f30035b;
                    if (iArr[i10] == 0 && iArr[i10 + 1] == 0) {
                        iArr[i10] = n14;
                    }
                } else if (this.f30034a.l().equals("f")) {
                    int[] iArr2 = this.f30035b;
                    if (iArr2[i10] == 0 && iArr2[i10 + 1] == 0) {
                        iArr2[i10] = -1;
                    }
                } else {
                    this.f30034a.x(p003if.a.a("invalid.cross.reference.entry.in.this.xref.subsection"));
                }
                n10++;
            }
        }
        d1 d1Var = (d1) W1();
        T(((d2) d1Var.s(a2.f29298ya)).u() * 2);
        h2 s10 = d1Var.s(a2.f29009ad);
        if (s10 != null && s10.k()) {
            try {
                a2(((d2) s10).u());
                this.f30038e = true;
                this.I = true;
            } catch (IOException e10) {
                this.f30035b = null;
                throw e10;
            }
        }
        return d1Var;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.K) {
            return;
        }
        try {
            this.f30034a.d();
        } catch (IOException e10) {
            throw new ExceptionConverter(e10);
        }
    }

    protected void d2() {
        int[] b10;
        this.I = false;
        this.f30038e = false;
        this.f30034a.w(0);
        int[][] iArr = new int[1024];
        this.f30041h = null;
        byte[] bArr = new byte[64];
        int i10 = 0;
        while (true) {
            int f10 = this.f30034a.f();
            if (!this.f30034a.u(bArr)) {
                break;
            }
            byte b11 = bArr[0];
            if (b11 == 116) {
                if (h1.d(bArr, null).startsWith("trailer")) {
                    this.f30034a.w(f10);
                    this.f30034a.r();
                    int f11 = this.f30034a.f();
                    try {
                        d1 d1Var = (d1) W1();
                        if (d1Var.s(a2.f29018ba) != null) {
                            this.f30041h = d1Var;
                        } else {
                            this.f30034a.w(f11);
                        }
                    } catch (Exception unused) {
                        this.f30034a.w(f11);
                    }
                }
            } else if (b11 >= 48 && b11 <= 57 && (b10 = i0.b(bArr)) != null) {
                int i11 = b10[0];
                int i12 = b10[1];
                if (i11 >= iArr.length) {
                    int[][] iArr2 = new int[i11 * 2];
                    System.arraycopy(iArr, 0, iArr2, 0, i10);
                    iArr = iArr2;
                }
                if (i11 >= i10) {
                    i10 = i11 + 1;
                }
                int[] iArr3 = iArr[i11];
                if (iArr3 == null || i12 >= iArr3[1]) {
                    b10[0] = f10;
                    iArr[i11] = b10;
                }
            }
        }
        this.f30035b = new int[i10 * 2];
        for (int i13 = 0; i13 < i10; i13++) {
            int[] iArr4 = iArr[i13];
            if (iArr4 != null) {
                this.f30035b[i13 * 2] = iArr4[0];
            }
        }
    }

    public com.lowagie.text.e0 e1(int i10) {
        return f1(this.f30043j.c(i10));
    }

    public void e2() {
        int i10;
        if (this.K && (i10 = this.J) != -1) {
            this.f30039f.set(i10, null);
            this.J = -1;
        }
    }

    public com.lowagie.text.e0 f1(d1 d1Var) {
        com.lowagie.text.e0 b12 = b1(d1Var);
        for (int Z0 = Z0(d1Var); Z0 > 0; Z0 -= 90) {
            b12 = b12.N();
        }
        return b12;
    }

    public void g2(int i10) {
        this.f30043j.m(i10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c7, code lost:
        r0.push(new java.lang.Object[]{r4, java.lang.Integer.valueOf(r7 + 1)});
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x011d, code lost:
        r0.push(new java.lang.Object[]{r1, r13, java.lang.Integer.valueOf(r7 + 1)});
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected void h2(com.lowagie.text.pdf.h2 r13, boolean[] r14) {
        /*
            Method dump skipped, instructions count: 321
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lowagie.text.pdf.w2.h2(com.lowagie.text.pdf.h2, boolean[]):void");
    }

    public com.lowagie.text.e0 i0(int i10, String str) {
        p0 p0Var;
        d1 c10 = this.f30043j.c(i10);
        str.hashCode();
        char c11 = 65535;
        switch (str.hashCode()) {
            case 96867:
                if (str.equals("art")) {
                    c11 = 0;
                    break;
                }
                break;
            case 3062416:
                if (str.equals("crop")) {
                    c11 = 1;
                    break;
                }
                break;
            case 3568674:
                if (str.equals("trim")) {
                    c11 = 2;
                    break;
                }
                break;
            case 93822778:
                if (str.equals("bleed")) {
                    c11 = 3;
                    break;
                }
                break;
            case 103772132:
                if (str.equals(b9.h.I0)) {
                    c11 = 4;
                    break;
                }
                break;
        }
        switch (c11) {
            case 0:
                p0Var = (p0) v1(c10.s(a2.I));
                break;
            case 1:
                p0Var = (p0) v1(c10.s(a2.f29111j3));
                break;
            case 2:
                p0Var = (p0) v1(c10.s(a2.Lb));
                break;
            case 3:
                p0Var = (p0) v1(c10.s(a2.f29122k0));
                break;
            case 4:
                p0Var = (p0) v1(c10.s(a2.f29199q7));
                break;
            default:
                p0Var = null;
                break;
        }
        if (p0Var == null) {
            return null;
        }
        return B0(p0Var);
    }

    public int i2() {
        int size = this.f30039f.size();
        boolean[] zArr = new boolean[size];
        h2(this.f30041h, zArr);
        int i10 = 0;
        if (this.K) {
            int i11 = 0;
            for (int i12 = 1; i12 < size; i12++) {
                if (!zArr[i12]) {
                    int[] iArr = this.f30035b;
                    int i13 = i12 * 2;
                    iArr[i13] = -1;
                    iArr[i13 + 1] = 0;
                    this.f30039f.set(i12, null);
                    i11++;
                }
            }
            return i11;
        }
        for (int i14 = 1; i14 < size; i14++) {
            if (!zArr[i14]) {
                this.f30039f.set(i14, null);
                i10++;
            }
        }
        return i10;
    }

    public void j2(List<Integer> list) {
        this.f30043j.o(list);
        i2();
    }

    public h2 k1(int i10) {
        try {
            this.J = -1;
            if (i10 >= 0 && i10 < this.f30039f.size()) {
                h2 h2Var = this.f30039f.get(i10);
                if (this.K && h2Var == null) {
                    if (i10 * 2 >= this.f30035b.length) {
                        return null;
                    }
                    h2 Z1 = Z1(i10);
                    this.J = -1;
                    if (Z1 != null) {
                        this.J = i10;
                    }
                    return Z1;
                }
                return h2Var;
            }
            return null;
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }

    public void k2(boolean z10) {
        this.O = z10;
        if (z10) {
            m1(this.f30041h.s(a2.f29018ba));
        }
    }

    public void l2(boolean z10) {
        this.f30048o = z10;
        this.f30043j.i();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m2(rf.c cVar) {
        cVar.a(this.f30042i);
    }

    public d1 o0() {
        return this.f30042i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public u1 q0() {
        g0 g0Var = this.L;
        if (g0Var == null) {
            return null;
        }
        return new u1(0, g0Var.getNumber(), this.L.r());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public i1 s0() {
        return this.f30052s;
    }

    public g0 u(h2 h2Var) {
        this.f30039f.add(h2Var);
        return new g0(this, this.f30039f.size() - 1);
    }

    public int u0() {
        return this.f30049p;
    }

    public h2 u1(int i10) {
        h2 k12 = k1(i10);
        e2();
        return k12;
    }

    public void y() {
        if (!this.A) {
            return;
        }
        this.A = false;
        if (this.f30043j.p() == 1) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        x xVar = new x();
        for (int i10 = 1; i10 <= this.f30043j.p(); i10++) {
            d1 b10 = this.f30043j.b(i10);
            if (b10 != null) {
                a2 a2Var = a2.Z2;
                h2 m12 = m1(b10.s(a2Var));
                if (m12 != null) {
                    if (m12.l()) {
                        g0 g0Var = (g0) b10.s(a2Var);
                        if (xVar.b(g0Var.getNumber())) {
                            arrayList.add(g0Var);
                            arrayList2.add(new h0((h0) m12, (d1) null));
                        } else {
                            xVar.g(g0Var.getNumber(), 1);
                        }
                    } else if (m12.f()) {
                        p0 p0Var = (p0) m12;
                        for (int i11 = 0; i11 < p0Var.I(); i11++) {
                            g0 g0Var2 = (g0) p0Var.E(i11);
                            if (xVar.b(g0Var2.getNumber())) {
                                arrayList.add(g0Var2);
                                arrayList2.add(new h0((h0) m1(g0Var2), (d1) null));
                            } else {
                                xVar.g(g0Var2.getNumber(), 1);
                            }
                        }
                    }
                }
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        for (int i12 = 0; i12 < arrayList2.size(); i12++) {
            this.f30039f.add((h2) arrayList2.get(i12));
            ((g0) arrayList.get(i12)).t(this.f30039f.size() - 1, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public x2 y1(q3 q3Var) {
        return new x2(this, q3Var);
    }

    public char z1() {
        return this.f30051r;
    }

    public w2(String str, byte[] bArr) {
        this.f30044k = false;
        this.f30045l = false;
        this.f30046m = false;
        this.f30048o = false;
        this.f30053t = null;
        this.f30054u = null;
        this.f30055v = null;
        this.f30056w = null;
        this.f30058y = true;
        this.f30059z = new ArrayList();
        this.A = true;
        this.B = false;
        this.C = false;
        this.J = -1;
        this.M = new rf.c();
        this.P = 0;
        this.f30053t = bArr;
        this.f30034a = new i0(str);
        Y1();
    }

    public w2(InputStream inputStream, byte[] bArr) {
        this.f30044k = false;
        this.f30045l = false;
        this.f30046m = false;
        this.f30048o = false;
        this.f30053t = null;
        this.f30054u = null;
        this.f30055v = null;
        this.f30056w = null;
        this.f30058y = true;
        this.f30059z = new ArrayList();
        this.A = true;
        this.B = false;
        this.C = false;
        this.J = -1;
        this.M = new rf.c();
        this.P = 0;
        this.f30053t = bArr;
        this.f30034a = new i0(new t3(inputStream));
        Y1();
    }

    public w2(InputStream inputStream) {
        this(inputStream, (byte[]) null);
    }
}
