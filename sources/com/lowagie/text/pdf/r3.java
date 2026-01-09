package com.lowagie.text.pdf;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.gms.ads.RequestConfiguration;
import com.ironsource.cc;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.IOException;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
/* compiled from: Pfm2afm.java */
/* loaded from: classes4.dex */
public final class r3 {
    private short A;
    private int B;
    private int C;
    private int D;
    private int E;
    private short F;
    private int G;
    private int H;
    private int I;
    private int J;
    private int K;
    private int L;
    private short M;
    private short N;
    private short O;
    private short P;
    private boolean Q;
    private int[] R = {0, 0, 0, 0, 197, 198, 199, 0, 202, 0, 205, 206, 207, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 32, 33, 34, 35, 36, 37, 38, 169, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 193, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 123, 124, 125, 126, 127, 0, 0, 184, 166, 185, 188, 178, 179, 195, 189, 0, 172, 234, 0, 0, 0, 0, 96, 0, 170, 186, 183, 177, Sdk$SDKError.Reason.INVALID_BID_PAYLOAD_VALUE, 196, 0, 0, 173, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED, 0, 0, 0, 0, 161, 162, 163, 168, 165, 0, 167, 200, 0, 227, 171, 0, 0, 0, 197, 0, 0, 0, 0, 194, 0, 182, SubsamplingScaleImageView.ORIENTATION_180, 203, 0, 235, 187, 0, 0, 0, 191, 0, 0, 0, 0, 0, 0, 225, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 233, 0, 0, 0, 0, 0, 0, 251, 0, 0, 0, 0, 0, 0, 241, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 249, 0, 0, 0, 0, 0, 0, 0};
    private int[] S = {0, 0, 0, 0, 2, 2, 2, 0, 2, 0, 2, 2, 2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 0, 0, 2, 0, 2, 2, 2, 2, 2, 2, 2, 2, 2, 0, 0, 0, 0, 3, 3, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 0, 0, 2, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};
    private String[] T = {"W00", "W01", "W02", "W03", "macron", "breve", "dotaccent", "W07", "ring", "W09", "W0a", "W0b", "W0c", "W0d", "W0e", "W0f", "hungarumlaut", "ogonek", "caron", "W13", "W14", "W15", "W16", "W17", "W18", "W19", "W1a", "W1b", "W1c", "W1d", "W1e", "W1f", "space", "exclam", "quotedbl", "numbersign", "dollar", "percent", "ampersand", "quotesingle", "parenleft", "parenright", "asterisk", "plus", "comma", "hyphen", "period", "slash", "zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "colon", "semicolon", "less", "equal", "greater", "question", "at", "A", "B", "C", "D", "E", "F", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "U", "V", "W", "X", "Y", "Z", "bracketleft", "backslash", "bracketright", "asciicircum", "underscore", "grave", dh.a.f41463a, "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", cc.f23844q, "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "braceleft", "bar", "braceright", "asciitilde", "W7f", "euro", "W81", "quotesinglbase", "florin", "quotedblbase", "ellipsis", "dagger", "daggerdbl", "circumflex", "perthousand", "Scaron", "guilsinglleft", "OE", "W8d", "Zcaron", "W8f", "W90", "quoteleft", "quoteright", "quotedblleft", "quotedblright", "bullet", "endash", "emdash", "tilde", "trademark", "scaron", "guilsinglright", "oe", "W9d", "zcaron", "Ydieresis", "reqspace", "exclamdown", "cent", "sterling", "currency", "yen", "brokenbar", "section", "dieresis", "copyright", "ordfeminine", "guillemotleft", "logicalnot", "syllable", "registered", "macron", "degree", "plusminus", "twosuperior", "threesuperior", "acute", "mu", "paragraph", "periodcentered", "cedilla", "onesuperior", "ordmasculine", "guillemotright", "onequarter", "onehalf", "threequarters", "questiondown", "Agrave", "Aacute", "Acircumflex", "Atilde", "Adieresis", "Aring", "AE", "Ccedilla", "Egrave", "Eacute", "Ecircumflex", "Edieresis", "Igrave", "Iacute", "Icircumflex", "Idieresis", "Eth", "Ntilde", "Ograve", "Oacute", "Ocircumflex", "Otilde", "Odieresis", "multiply", "Oslash", "Ugrave", "Uacute", "Ucircumflex", "Udieresis", "Yacute", "Thorn", "germandbls", "agrave", "aacute", "acircumflex", "atilde", "adieresis", "aring", "ae", "ccedilla", "egrave", "eacute", "ecircumflex", "edieresis", "igrave", "iacute", "icircumflex", "idieresis", "eth", "ntilde", "ograve", "oacute", "ocircumflex", "otilde", "odieresis", "divide", "oslash", "ugrave", "uacute", "ucircumflex", "udieresis", "yacute", "thorn", "ydieresis"};

    /* renamed from: a  reason: collision with root package name */
    private t3 f29915a;

    /* renamed from: b  reason: collision with root package name */
    private PrintWriter f29916b;

    /* renamed from: c  reason: collision with root package name */
    private short f29917c;

    /* renamed from: d  reason: collision with root package name */
    private int f29918d;

    /* renamed from: e  reason: collision with root package name */
    private String f29919e;

    /* renamed from: f  reason: collision with root package name */
    private short f29920f;

    /* renamed from: g  reason: collision with root package name */
    private short f29921g;

    /* renamed from: h  reason: collision with root package name */
    private short f29922h;

    /* renamed from: i  reason: collision with root package name */
    private short f29923i;

    /* renamed from: j  reason: collision with root package name */
    private short f29924j;

    /* renamed from: k  reason: collision with root package name */
    private short f29925k;

    /* renamed from: l  reason: collision with root package name */
    private short f29926l;

    /* renamed from: m  reason: collision with root package name */
    private byte f29927m;

    /* renamed from: n  reason: collision with root package name */
    private byte f29928n;

    /* renamed from: o  reason: collision with root package name */
    private byte f29929o;

    /* renamed from: p  reason: collision with root package name */
    private short f29930p;

    /* renamed from: q  reason: collision with root package name */
    private byte f29931q;

    /* renamed from: r  reason: collision with root package name */
    private short f29932r;

    /* renamed from: s  reason: collision with root package name */
    private short f29933s;

    /* renamed from: t  reason: collision with root package name */
    private byte f29934t;

    /* renamed from: u  reason: collision with root package name */
    private short f29935u;

    /* renamed from: v  reason: collision with root package name */
    private short f29936v;

    /* renamed from: w  reason: collision with root package name */
    private int f29937w;

    /* renamed from: x  reason: collision with root package name */
    private int f29938x;

    /* renamed from: y  reason: collision with root package name */
    private byte f29939y;

    /* renamed from: z  reason: collision with root package name */
    private byte f29940z;

    private r3(t3 t3Var, OutputStream outputStream) {
        this.f29915a = t3Var;
        this.f29916b = new PrintWriter(new OutputStreamWriter(outputStream, StandardCharsets.ISO_8859_1));
    }

    public static void a(t3 t3Var, OutputStream outputStream) {
        r3 r3Var = new r3(t3Var, outputStream);
        r3Var.b();
        r3Var.f();
        r3Var.e();
        r3Var.g();
        r3Var.h();
        r3Var.f29916b.flush();
    }

    private void b() {
        int i10;
        this.f29915a.t(0);
        this.f29917c = this.f29915a.r();
        this.f29918d = this.f29915a.q();
        this.f29919e = j(60);
        this.f29920f = this.f29915a.r();
        this.f29921g = this.f29915a.r();
        this.f29922h = this.f29915a.r();
        this.f29923i = this.f29915a.r();
        this.f29924j = this.f29915a.r();
        this.f29925k = this.f29915a.r();
        this.f29926l = this.f29915a.r();
        this.f29927m = (byte) this.f29915a.read();
        this.f29928n = (byte) this.f29915a.read();
        this.f29929o = (byte) this.f29915a.read();
        this.f29930p = this.f29915a.r();
        this.f29931q = (byte) this.f29915a.read();
        this.f29932r = this.f29915a.r();
        this.f29933s = this.f29915a.r();
        this.f29934t = (byte) this.f29915a.read();
        this.f29935u = this.f29915a.r();
        this.f29936v = this.f29915a.r();
        this.f29937w = this.f29915a.read();
        this.f29938x = this.f29915a.read();
        this.f29939y = (byte) this.f29915a.read();
        this.f29940z = (byte) this.f29915a.read();
        this.A = this.f29915a.r();
        this.B = this.f29915a.q();
        this.C = this.f29915a.q();
        this.D = this.f29915a.q();
        this.E = this.f29915a.q();
        this.F = this.f29915a.r();
        this.G = this.f29915a.q();
        this.H = this.f29915a.q();
        this.I = this.f29915a.q();
        this.J = this.f29915a.q();
        this.K = this.f29915a.q();
        this.L = this.f29915a.q();
        if (this.f29918d == this.f29915a.f() && this.F == 30 && (i10 = this.L) >= 75 && i10 <= 512) {
            this.f29915a.t(this.G + 14);
            this.M = this.f29915a.r();
            this.N = this.f29915a.r();
            this.O = this.f29915a.r();
            this.P = this.f29915a.r();
            return;
        }
        throw new IOException(p003if.a.a("not.a.valid.pfm.file"));
    }

    private void c(int i10, int i11, String str) {
        this.f29916b.print("C ");
        d(i10);
        this.f29916b.print(" ; WX ");
        d(i11);
        if (str != null) {
            this.f29916b.print(" ; N ");
            this.f29916b.print(str);
        }
        this.f29916b.print(" ;\n");
    }

    private void d(int i10) {
        this.f29916b.print(' ');
        this.f29916b.print(i10);
    }

    private void e() {
        int i10 = (this.f29938x - this.f29937w) + 1;
        int[] iArr = new int[i10];
        this.f29915a.t(this.H);
        for (int i11 = 0; i11 < i10; i11++) {
            iArr[i11] = this.f29915a.s();
        }
        int[] iArr2 = new int[256];
        if (this.f29931q == 0) {
            for (int i12 = this.f29937w; i12 <= this.f29938x; i12++) {
                int i13 = this.R[i12];
                if (i13 != 0) {
                    iArr2[i13] = i12;
                }
            }
        }
        this.f29916b.print("StartCharMetrics");
        d(i10);
        this.f29916b.print('\n');
        if (this.f29931q != 0) {
            for (int i14 = this.f29937w; i14 <= this.f29938x; i14++) {
                int i15 = this.f29937w;
                if (iArr[i14 - i15] != 0) {
                    c(i14, iArr[i14 - i15], null);
                }
            }
        } else {
            for (int i16 = 0; i16 < 256; i16++) {
                int i17 = iArr2[i16];
                if (i17 != 0) {
                    c(i16, iArr[i17 - this.f29937w], this.T[i17]);
                    iArr[i17 - this.f29937w] = 0;
                }
            }
            for (int i18 = this.f29937w; i18 <= this.f29938x; i18++) {
                int i19 = this.f29937w;
                if (iArr[i18 - i19] != 0) {
                    c(-1, iArr[i18 - i19], this.T[i18]);
                }
            }
        }
        this.f29916b.print("EndCharMetrics\n");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x015c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void f() {
        /*
            Method dump skipped, instructions count: 428
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lowagie.text.pdf.r3.f():void");
    }

    private void g() {
        int i10 = this.J;
        if (i10 == 0) {
            return;
        }
        this.f29915a.t(i10);
        int s10 = this.f29915a.s() * 3;
        int[] iArr = new int[s10];
        int i11 = 0;
        int i12 = 0;
        while (i11 < s10) {
            int i13 = i11 + 1;
            iArr[i11] = this.f29915a.read();
            int i14 = i13 + 1;
            iArr[i13] = this.f29915a.read();
            int i15 = i14 + 1;
            short r10 = this.f29915a.r();
            iArr[i14] = r10;
            if (r10 != 0) {
                i12++;
            }
            i11 = i15;
        }
        if (i12 == 0) {
            return;
        }
        this.f29916b.print("StartKernData\nStartKernPairs");
        d(i12);
        this.f29916b.print('\n');
        for (int i16 = 0; i16 < s10; i16 += 3) {
            int i17 = i16 + 2;
            if (iArr[i17] != 0) {
                this.f29916b.print("KPX ");
                this.f29916b.print(this.T[iArr[i16]]);
                this.f29916b.print(' ');
                this.f29916b.print(this.T[iArr[i16 + 1]]);
                d(iArr[i17]);
                this.f29916b.print('\n');
            }
        }
        this.f29916b.print("EndKernPairs\nEndKernData\n");
    }

    private void h() {
        this.f29916b.print("EndFontMetrics\n");
    }

    private String i() {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            int read = this.f29915a.read();
            if (read <= 0) {
                return sb2.toString();
            }
            sb2.append((char) read);
        }
    }

    private String j(int i10) {
        byte[] bArr = new byte[i10];
        this.f29915a.readFully(bArr);
        int i11 = 0;
        while (i11 < i10 && bArr[i11] != 0) {
            i11++;
        }
        return new String(bArr, 0, i11, StandardCharsets.ISO_8859_1);
    }
}
