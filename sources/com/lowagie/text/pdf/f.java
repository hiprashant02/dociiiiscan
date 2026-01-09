package com.lowagie.text.pdf;

import com.google.android.gms.ads.RequestConfiguration;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.cc;
import com.lowagie.text.ExceptionConverter;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.util.Objects;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: CFFFont.java */
/* loaded from: classes4.dex */
public class f {

    /* renamed from: p  reason: collision with root package name */
    static final String[] f29506p = {"version", "Notice", "FullName", "FamilyName", "Weight", "FontBBox", "BlueValues", "OtherBlues", "FamilyBlues", "FamilyOtherBlues", "StdHW", "StdVW", "UNKNOWN_12", "UniqueID", "XUID", cc.M, "Encoding", "CharStrings", "Private", "Subrs", "defaultWidthX", "nominalWidthX", "UNKNOWN_22", "UNKNOWN_23", "UNKNOWN_24", "UNKNOWN_25", "UNKNOWN_26", "UNKNOWN_27", "UNKNOWN_28", "UNKNOWN_29", "UNKNOWN_30", "UNKNOWN_31", "Copyright", "isFixedPitch", "ItalicAngle", "UnderlinePosition", "UnderlineThickness", "PaintType", "CharstringType", "FontMatrix", "StrokeWidth", "BlueScale", "BlueShift", "BlueFuzz", "StemSnapH", "StemSnapV", "ForceBold", "UNKNOWN_12_15", "UNKNOWN_12_16", "LanguageGroup", "ExpansionFactor", "initialRandomSeed", "SyntheticBase", "PostScript", "BaseFontName", "BaseFontBlend", "UNKNOWN_12_24", "UNKNOWN_12_25", "UNKNOWN_12_26", "UNKNOWN_12_27", "UNKNOWN_12_28", "UNKNOWN_12_29", "ROS", "CIDFontVersion", "CIDFontRevision", "CIDFontType", "CIDCount", "UIDBase", "FDArray", "FDSelect", "FontName"};

    /* renamed from: q  reason: collision with root package name */
    static final String[] f29507q = {".notdef", "space", "exclam", "quotedbl", "numbersign", "dollar", "percent", "ampersand", "quoteright", "parenleft", "parenright", "asterisk", "plus", "comma", "hyphen", "period", "slash", "zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine", "colon", "semicolon", "less", "equal", "greater", "question", "at", "A", "B", "C", "D", "E", "F", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "U", "V", "W", "X", "Y", "Z", "bracketleft", "backslash", "bracketright", "asciicircum", "underscore", "quoteleft", dh.a.f41463a, "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", cc.f23844q, "o", "p", "q", "r", "s", "t", "u", "v", "w", "x", "y", "z", "braceleft", "bar", "braceright", "asciitilde", "exclamdown", "cent", "sterling", "fraction", "yen", "florin", "section", "currency", "quotesingle", "quotedblleft", "guillemotleft", "guilsinglleft", "guilsinglright", "fi", "fl", "endash", "dagger", "daggerdbl", "periodcentered", "paragraph", "bullet", "quotesinglbase", "quotedblbase", "quotedblright", "guillemotright", "ellipsis", "perthousand", "questiondown", "grave", "acute", "circumflex", "tilde", "macron", "breve", "dotaccent", "dieresis", "ring", "cedilla", "hungarumlaut", "ogonek", "caron", "emdash", "AE", "ordfeminine", "Lslash", "Oslash", "OE", "ordmasculine", "ae", "dotlessi", "lslash", "oslash", "oe", "germandbls", "onesuperior", "logicalnot", "mu", "trademark", "Eth", "onehalf", "plusminus", "Thorn", "onequarter", "divide", "brokenbar", "degree", "thorn", "threequarters", "twosuperior", "registered", "minus", "eth", "multiply", "threesuperior", "copyright", "Aacute", "Acircumflex", "Adieresis", "Agrave", "Aring", "Atilde", "Ccedilla", "Eacute", "Ecircumflex", "Edieresis", "Egrave", "Iacute", "Icircumflex", "Idieresis", "Igrave", "Ntilde", "Oacute", "Ocircumflex", "Odieresis", "Ograve", "Otilde", "Scaron", "Uacute", "Ucircumflex", "Udieresis", "Ugrave", "Yacute", "Ydieresis", "Zcaron", "aacute", "acircumflex", "adieresis", "agrave", "aring", "atilde", "ccedilla", "eacute", "ecircumflex", "edieresis", "egrave", "iacute", "icircumflex", "idieresis", "igrave", "ntilde", "oacute", "ocircumflex", "odieresis", "ograve", "otilde", "scaron", "uacute", "ucircumflex", "udieresis", "ugrave", "yacute", "ydieresis", "zcaron", "exclamsmall", "Hungarumlautsmall", "dollaroldstyle", "dollarsuperior", "ampersandsmall", "Acutesmall", "parenleftsuperior", "parenrightsuperior", "twodotenleader", "onedotenleader", "zerooldstyle", "oneoldstyle", "twooldstyle", "threeoldstyle", "fouroldstyle", "fiveoldstyle", "sixoldstyle", "sevenoldstyle", "eightoldstyle", "nineoldstyle", "commasuperior", "threequartersemdash", "periodsuperior", "questionsmall", "asuperior", "bsuperior", "centsuperior", "dsuperior", "esuperior", "isuperior", "lsuperior", "msuperior", "nsuperior", "osuperior", "rsuperior", "ssuperior", "tsuperior", "ff", "ffi", "ffl", "parenleftinferior", "parenrightinferior", "Circumflexsmall", "hyphensuperior", "Gravesmall", "Asmall", "Bsmall", "Csmall", "Dsmall", "Esmall", "Fsmall", "Gsmall", "Hsmall", "Ismall", "Jsmall", "Ksmall", "Lsmall", "Msmall", "Nsmall", "Osmall", "Psmall", "Qsmall", "Rsmall", "Ssmall", "Tsmall", "Usmall", "Vsmall", "Wsmall", "Xsmall", "Ysmall", "Zsmall", "colonmonetary", "onefitted", "rupiah", "Tildesmall", "exclamdownsmall", "centoldstyle", "Lslashsmall", "Scaronsmall", "Zcaronsmall", "Dieresissmall", "Brevesmall", "Caronsmall", "Dotaccentsmall", "Macronsmall", "figuredash", "hypheninferior", "Ogoneksmall", "Ringsmall", "Cedillasmall", "questiondownsmall", "oneeighth", "threeeighths", "fiveeighths", "seveneighths", "onethird", "twothirds", "zerosuperior", "foursuperior", "fivesuperior", "sixsuperior", "sevensuperior", "eightsuperior", "ninesuperior", "zeroinferior", "oneinferior", "twoinferior", "threeinferior", "fourinferior", "fiveinferior", "sixinferior", "seveninferior", "eightinferior", "nineinferior", "centinferior", "dollarinferior", "periodinferior", "commainferior", "Agravesmall", "Aacutesmall", "Acircumflexsmall", "Atildesmall", "Adieresissmall", "Aringsmall", "AEsmall", "Ccedillasmall", "Egravesmall", "Eacutesmall", "Ecircumflexsmall", "Edieresissmall", "Igravesmall", "Iacutesmall", "Icircumflexsmall", "Idieresissmall", "Ethsmall", "Ntildesmall", "Ogravesmall", "Oacutesmall", "Ocircumflexsmall", "Otildesmall", "Odieresissmall", "OEsmall", "Oslashsmall", "Ugravesmall", "Uacutesmall", "Ucircumflexsmall", "Udieresissmall", "Yacutesmall", "Thornsmall", "Ydieresissmall", "001.000", "001.001", "001.002", "001.003", "Black", "Bold", "Book", "Light", "Medium", "Regular", "Roman", "Semibold"};

    /* renamed from: a  reason: collision with root package name */
    int f29508a;

    /* renamed from: b  reason: collision with root package name */
    protected String f29509b;

    /* renamed from: c  reason: collision with root package name */
    protected Object[] f29510c = new Object[48];

    /* renamed from: d  reason: collision with root package name */
    protected int f29511d = 0;

    /* renamed from: e  reason: collision with root package name */
    protected t3 f29512e;

    /* renamed from: f  reason: collision with root package name */
    private final int f29513f;

    /* renamed from: g  reason: collision with root package name */
    protected int f29514g;

    /* renamed from: h  reason: collision with root package name */
    protected int f29515h;

    /* renamed from: i  reason: collision with root package name */
    protected int f29516i;

    /* renamed from: j  reason: collision with root package name */
    protected int f29517j;

    /* renamed from: k  reason: collision with root package name */
    protected int[] f29518k;

    /* renamed from: l  reason: collision with root package name */
    protected int[] f29519l;

    /* renamed from: m  reason: collision with root package name */
    protected int[] f29520m;

    /* renamed from: n  reason: collision with root package name */
    protected int[] f29521n;

    /* renamed from: o  reason: collision with root package name */
    protected c[] f29522o;

    /* compiled from: CFFFont.java */
    /* loaded from: classes4.dex */
    protected static final class a extends g {

        /* renamed from: b  reason: collision with root package name */
        public final int f29523b;

        /* renamed from: c  reason: collision with root package name */
        public int f29524c = 5;

        public a(int i10) {
            this.f29523b = i10;
        }

        @Override // com.lowagie.text.pdf.f.g
        public void a(byte[] bArr) {
            if (this.f29524c == 5) {
                int i10 = this.f29555a;
                bArr[i10] = 29;
                int i11 = this.f29523b;
                bArr[i10 + 1] = (byte) ((i11 >>> 24) & LoaderCallbackInterface.INIT_FAILED);
                bArr[i10 + 2] = (byte) ((i11 >>> 16) & LoaderCallbackInterface.INIT_FAILED);
                bArr[i10 + 3] = (byte) ((i11 >>> 8) & LoaderCallbackInterface.INIT_FAILED);
                bArr[i10 + 4] = (byte) ((i11 >>> 0) & LoaderCallbackInterface.INIT_FAILED);
            }
        }

        @Override // com.lowagie.text.pdf.f.g
        public void b(int[] iArr) {
            super.b(iArr);
            iArr[0] = iArr[0] + this.f29524c;
        }
    }

    /* compiled from: CFFFont.java */
    /* loaded from: classes4.dex */
    protected static final class b extends i {

        /* renamed from: c  reason: collision with root package name */
        public final int f29525c = 5;

        @Override // com.lowagie.text.pdf.f.g
        public void a(byte[] bArr) {
            if (this.f29525c == 5) {
                int i10 = this.f29555a;
                bArr[i10] = 29;
                int i11 = this.f29557b;
                bArr[i10 + 1] = (byte) ((i11 >>> 24) & LoaderCallbackInterface.INIT_FAILED);
                bArr[i10 + 2] = (byte) ((i11 >>> 16) & LoaderCallbackInterface.INIT_FAILED);
                bArr[i10 + 3] = (byte) ((i11 >>> 8) & LoaderCallbackInterface.INIT_FAILED);
                bArr[i10 + 4] = (byte) ((i11 >>> 0) & LoaderCallbackInterface.INIT_FAILED);
            }
        }

        @Override // com.lowagie.text.pdf.f.g
        public void b(int[] iArr) {
            super.b(iArr);
            iArr[0] = iArr[0] + this.f29525c;
        }
    }

    /* compiled from: CFFFont.java */
    /* loaded from: classes4.dex */
    protected final class c {
        public int[] A;

        /* renamed from: a  reason: collision with root package name */
        public String f29526a;

        /* renamed from: b  reason: collision with root package name */
        public String f29527b;

        /* renamed from: l  reason: collision with root package name */
        public int[] f29537l;

        /* renamed from: m  reason: collision with root package name */
        public int[] f29538m;

        /* renamed from: n  reason: collision with root package name */
        public int f29539n;

        /* renamed from: o  reason: collision with root package name */
        public int f29540o;

        /* renamed from: p  reason: collision with root package name */
        public int f29541p;

        /* renamed from: q  reason: collision with root package name */
        public int[] f29542q;

        /* renamed from: r  reason: collision with root package name */
        public int[] f29543r;

        /* renamed from: s  reason: collision with root package name */
        public int f29544s;

        /* renamed from: t  reason: collision with root package name */
        public int f29545t;

        /* renamed from: v  reason: collision with root package name */
        public int f29547v;

        /* renamed from: w  reason: collision with root package name */
        public int f29548w;

        /* renamed from: x  reason: collision with root package name */
        public int[] f29549x;

        /* renamed from: y  reason: collision with root package name */
        public int[] f29550y;

        /* renamed from: z  reason: collision with root package name */
        public int[][] f29551z;

        /* renamed from: c  reason: collision with root package name */
        public boolean f29528c = false;

        /* renamed from: d  reason: collision with root package name */
        public int f29529d = -1;

        /* renamed from: e  reason: collision with root package name */
        public int f29530e = -1;

        /* renamed from: f  reason: collision with root package name */
        public int f29531f = -1;

        /* renamed from: g  reason: collision with root package name */
        public int f29532g = -1;

        /* renamed from: h  reason: collision with root package name */
        public int f29533h = -1;

        /* renamed from: i  reason: collision with root package name */
        public int f29534i = -1;

        /* renamed from: j  reason: collision with root package name */
        public int f29535j = -1;

        /* renamed from: k  reason: collision with root package name */
        public int f29536k = -1;

        /* renamed from: u  reason: collision with root package name */
        public int f29546u = 2;

        protected c() {
        }
    }

    /* compiled from: CFFFont.java */
    /* loaded from: classes4.dex */
    protected static final class d extends g {
    }

    /* compiled from: CFFFont.java */
    /* loaded from: classes4.dex */
    protected static final class e extends g {

        /* renamed from: b  reason: collision with root package name */
        private final i f29552b;

        /* renamed from: c  reason: collision with root package name */
        private final d f29553c;

        public e(i iVar, d dVar) {
            this.f29552b = iVar;
            this.f29553c = dVar;
        }

        @Override // com.lowagie.text.pdf.f.g
        public void c() {
            this.f29552b.d((this.f29555a - this.f29553c.f29555a) + 1);
        }
    }

    /* compiled from: CFFFont.java */
    /* renamed from: com.lowagie.text.pdf.f$f  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    protected static final class C0429f extends i {

        /* renamed from: c  reason: collision with root package name */
        public final int f29554c;

        public C0429f(int i10, int i11) {
            this.f29554c = i10;
            this.f29557b = i11;
        }

        @Override // com.lowagie.text.pdf.f.g
        public void a(byte[] bArr) {
            int i10 = this.f29554c;
            int i11 = 0;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 == 4) {
                            bArr[this.f29555a + 0] = (byte) ((this.f29557b >>> 24) & LoaderCallbackInterface.INIT_FAILED);
                            i11 = 1;
                        } else {
                            return;
                        }
                    }
                    bArr[this.f29555a + i11] = (byte) ((this.f29557b >>> 16) & LoaderCallbackInterface.INIT_FAILED);
                    i11++;
                }
                bArr[this.f29555a + i11] = (byte) ((this.f29557b >>> 8) & LoaderCallbackInterface.INIT_FAILED);
                i11++;
            }
            bArr[this.f29555a + i11] = (byte) (this.f29557b & LoaderCallbackInterface.INIT_FAILED);
        }

        @Override // com.lowagie.text.pdf.f.g
        public void b(int[] iArr) {
            super.b(iArr);
            iArr[0] = iArr[0] + this.f29554c;
        }

        public C0429f(int i10) {
            this.f29554c = i10;
        }
    }

    /* compiled from: CFFFont.java */
    /* loaded from: classes4.dex */
    protected static final class h extends g {

        /* renamed from: b  reason: collision with root package name */
        i f29556b;

        public h(i iVar) {
            this.f29556b = iVar;
        }

        @Override // com.lowagie.text.pdf.f.g
        public void c() {
            this.f29556b.d(this.f29555a);
        }
    }

    /* compiled from: CFFFont.java */
    /* loaded from: classes4.dex */
    protected static abstract class i extends g {

        /* renamed from: b  reason: collision with root package name */
        public int f29557b;

        protected i() {
        }

        public void d(int i10) {
            this.f29557b = i10;
        }
    }

    /* compiled from: CFFFont.java */
    /* loaded from: classes4.dex */
    protected static final class j extends g {

        /* renamed from: b  reason: collision with root package name */
        public int f29558b;

        /* renamed from: c  reason: collision with root package name */
        public int f29559c;

        /* renamed from: d  reason: collision with root package name */
        private final t3 f29560d;

        public j(t3 t3Var, int i10, int i11) {
            this.f29558b = i10;
            this.f29559c = i11;
            this.f29560d = t3Var;
        }

        @Override // com.lowagie.text.pdf.f.g
        public void a(byte[] bArr) {
            try {
                this.f29560d.t(this.f29558b);
                for (int i10 = this.f29555a; i10 < this.f29555a + this.f29559c; i10++) {
                    bArr[i10] = this.f29560d.readByte();
                }
            } catch (Exception e10) {
                throw new ExceptionConverter(e10);
            }
        }

        @Override // com.lowagie.text.pdf.f.g
        public void b(int[] iArr) {
            super.b(iArr);
            iArr[0] = iArr[0] + this.f29559c;
        }
    }

    /* compiled from: CFFFont.java */
    /* loaded from: classes4.dex */
    protected static final class k extends g {

        /* renamed from: b  reason: collision with root package name */
        public String f29561b;

        public k(String str) {
            this.f29561b = str;
        }

        @Override // com.lowagie.text.pdf.f.g
        public void a(byte[] bArr) {
            for (int i10 = 0; i10 < this.f29561b.length(); i10++) {
                bArr[this.f29555a + i10] = (byte) (this.f29561b.charAt(i10) & 255);
            }
        }

        @Override // com.lowagie.text.pdf.f.g
        public void b(int[] iArr) {
            super.b(iArr);
            iArr[0] = iArr[0] + this.f29561b.length();
        }
    }

    /* compiled from: CFFFont.java */
    /* loaded from: classes4.dex */
    protected static final class l extends g {

        /* renamed from: b  reason: collision with root package name */
        private final i f29562b;

        /* renamed from: c  reason: collision with root package name */
        private final d f29563c;

        public l(i iVar, d dVar) {
            this.f29562b = iVar;
            this.f29563c = dVar;
        }

        @Override // com.lowagie.text.pdf.f.g
        public void c() {
            this.f29562b.d(this.f29555a - this.f29563c.f29555a);
        }
    }

    /* compiled from: CFFFont.java */
    /* loaded from: classes4.dex */
    protected static final class m extends g {

        /* renamed from: b  reason: collision with root package name */
        public char f29564b;

        public m(char c10) {
            this.f29564b = c10;
        }

        @Override // com.lowagie.text.pdf.f.g
        public void a(byte[] bArr) {
            int i10 = this.f29555a;
            char c10 = this.f29564b;
            bArr[i10 + 0] = (byte) ((c10 >>> '\b') & LoaderCallbackInterface.INIT_FAILED);
            bArr[i10 + 1] = (byte) ((c10 >>> 0) & LoaderCallbackInterface.INIT_FAILED);
        }

        @Override // com.lowagie.text.pdf.f.g
        public void b(int[] iArr) {
            super.b(iArr);
            iArr[0] = iArr[0] + 2;
        }
    }

    /* compiled from: CFFFont.java */
    /* loaded from: classes4.dex */
    protected static final class n extends g {

        /* renamed from: b  reason: collision with root package name */
        public int f29565b;

        public n(int i10) {
            this.f29565b = i10;
        }

        @Override // com.lowagie.text.pdf.f.g
        public void a(byte[] bArr) {
            int i10 = this.f29555a;
            int i11 = this.f29565b;
            bArr[i10 + 0] = (byte) ((i11 >>> 16) & LoaderCallbackInterface.INIT_FAILED);
            bArr[i10 + 1] = (byte) ((i11 >>> 8) & LoaderCallbackInterface.INIT_FAILED);
            bArr[i10 + 2] = (byte) ((i11 >>> 0) & LoaderCallbackInterface.INIT_FAILED);
        }

        @Override // com.lowagie.text.pdf.f.g
        public void b(int[] iArr) {
            super.b(iArr);
            iArr[0] = iArr[0] + 3;
        }
    }

    /* compiled from: CFFFont.java */
    /* loaded from: classes4.dex */
    protected static final class o extends g {

        /* renamed from: b  reason: collision with root package name */
        public int f29566b;

        public o(int i10) {
            this.f29566b = i10;
        }

        @Override // com.lowagie.text.pdf.f.g
        public void a(byte[] bArr) {
            int i10 = this.f29555a;
            int i11 = this.f29566b;
            bArr[i10 + 0] = (byte) ((i11 >>> 24) & LoaderCallbackInterface.INIT_FAILED);
            bArr[i10 + 1] = (byte) ((i11 >>> 16) & LoaderCallbackInterface.INIT_FAILED);
            bArr[i10 + 2] = (byte) ((i11 >>> 8) & LoaderCallbackInterface.INIT_FAILED);
            bArr[i10 + 3] = (byte) ((i11 >>> 0) & LoaderCallbackInterface.INIT_FAILED);
        }

        @Override // com.lowagie.text.pdf.f.g
        public void b(int[] iArr) {
            super.b(iArr);
            iArr[0] = iArr[0] + 4;
        }
    }

    /* compiled from: CFFFont.java */
    /* loaded from: classes4.dex */
    protected static final class p extends g {

        /* renamed from: b  reason: collision with root package name */
        public char f29567b;

        public p(char c10) {
            this.f29567b = c10;
        }

        @Override // com.lowagie.text.pdf.f.g
        public void a(byte[] bArr) {
            bArr[this.f29555a + 0] = (byte) ((this.f29567b >>> 0) & LoaderCallbackInterface.INIT_FAILED);
        }

        @Override // com.lowagie.text.pdf.f.g
        public void b(int[] iArr) {
            super.b(iArr);
            iArr[0] = iArr[0] + 1;
        }
    }

    public f(t3 t3Var) {
        int i10;
        int i11;
        int i12;
        this.f29512e = t3Var;
        l(0);
        b();
        b();
        char b10 = b();
        this.f29513f = b();
        this.f29514g = b10;
        int[] e10 = e(b10);
        this.f29518k = e10;
        int i13 = e10[e10.length - 1];
        this.f29515h = i13;
        int[] e11 = e(i13);
        this.f29519l = e11;
        int i14 = e11[e11.length - 1];
        this.f29516i = i14;
        int[] e12 = e(i14);
        this.f29520m = e12;
        int i15 = e12[e12.length - 1];
        this.f29517j = i15;
        this.f29521n = e(i15);
        this.f29522o = new c[this.f29518k.length - 1];
        int i16 = 0;
        while (i16 < this.f29518k.length - 1) {
            this.f29522o[i16] = new c();
            l(this.f29518k[i16]);
            this.f29522o[i16].f29526a = "";
            int i17 = this.f29518k[i16];
            while (true) {
                i12 = i16 + 1;
                if (i17 < this.f29518k[i12]) {
                    StringBuilder sb2 = new StringBuilder();
                    c cVar = this.f29522o[i16];
                    sb2.append(cVar.f29526a);
                    sb2.append(b());
                    cVar.f29526a = sb2.toString();
                    i17++;
                }
            }
            i16 = i12;
        }
        int i18 = 0;
        while (true) {
            int[] iArr = this.f29519l;
            if (i18 < iArr.length - 1) {
                l(iArr[i18]);
                while (true) {
                    i10 = i18 + 1;
                    if (i() >= this.f29519l[i10]) {
                        break;
                    }
                    c();
                    if (Objects.equals(this.f29509b, "FullName")) {
                        this.f29522o[i18].f29527b = k((char) ((Integer) this.f29510c[0]).intValue());
                    } else if (Objects.equals(this.f29509b, "ROS")) {
                        this.f29522o[i18].f29528c = true;
                    } else if (Objects.equals(this.f29509b, "Private")) {
                        this.f29522o[i18].f29530e = ((Integer) this.f29510c[0]).intValue();
                        this.f29522o[i18].f29529d = ((Integer) this.f29510c[1]).intValue();
                    } else if (Objects.equals(this.f29509b, cc.M)) {
                        this.f29522o[i18].f29534i = ((Integer) this.f29510c[0]).intValue();
                    } else if (Objects.equals(this.f29509b, "CharStrings")) {
                        this.f29522o[i18].f29532g = ((Integer) this.f29510c[0]).intValue();
                        int i19 = i();
                        c cVar2 = this.f29522o[i18];
                        cVar2.f29542q = e(cVar2.f29532g);
                        l(i19);
                    } else if (Objects.equals(this.f29509b, "FDArray")) {
                        this.f29522o[i18].f29535j = ((Integer) this.f29510c[0]).intValue();
                    } else if (Objects.equals(this.f29509b, "FDSelect")) {
                        this.f29522o[i18].f29536k = ((Integer) this.f29510c[0]).intValue();
                    } else if (Objects.equals(this.f29509b, "CharstringType")) {
                        this.f29522o[i18].f29546u = ((Integer) this.f29510c[0]).intValue();
                    }
                }
                int i20 = this.f29522o[i18].f29529d;
                if (i20 >= 0) {
                    l(i20);
                    while (true) {
                        int i21 = i();
                        c cVar3 = this.f29522o[i18];
                        if (i21 >= cVar3.f29529d + cVar3.f29530e) {
                            break;
                        }
                        c();
                        if (Objects.equals(this.f29509b, "Subrs")) {
                            this.f29522o[i18].f29531f = ((Integer) this.f29510c[0]).intValue() + this.f29522o[i18].f29529d;
                        }
                    }
                }
                int i22 = this.f29522o[i18].f29535j;
                if (i22 >= 0) {
                    int[] e13 = e(i22);
                    c cVar4 = this.f29522o[i18];
                    cVar4.f29537l = new int[e13.length - 1];
                    cVar4.f29538m = new int[e13.length - 1];
                    int i23 = 0;
                    while (i23 < e13.length - 1) {
                        l(e13[i23]);
                        while (true) {
                            i11 = i23 + 1;
                            if (i() >= e13[i11]) {
                                break;
                            }
                            c();
                        }
                        if (Objects.equals(this.f29509b, "Private")) {
                            this.f29522o[i18].f29538m[i23] = ((Integer) this.f29510c[0]).intValue();
                            this.f29522o[i18].f29537l[i23] = ((Integer) this.f29510c[1]).intValue();
                        }
                        i23 = i11;
                    }
                }
                i18 = i10;
            } else {
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public char a() {
        try {
            return this.f29512e.readChar();
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public char b() {
        try {
            return (char) (this.f29512e.readByte() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void c() {
        for (int i10 = 0; i10 < this.f29511d; i10++) {
            this.f29510c[i10] = null;
        }
        this.f29511d = 0;
        this.f29509b = null;
        boolean z10 = false;
        while (!z10) {
            char b10 = b();
            if (b10 == 29) {
                this.f29510c[this.f29511d] = Integer.valueOf(f());
                this.f29511d++;
            } else if (b10 == 28) {
                this.f29510c[this.f29511d] = Integer.valueOf(j());
                this.f29511d++;
            } else if (b10 >= ' ' && b10 <= 246) {
                this.f29510c[this.f29511d] = Integer.valueOf((byte) (b10 - 139));
                this.f29511d++;
            } else if (b10 >= 247 && b10 <= 250) {
                this.f29510c[this.f29511d] = Integer.valueOf((short) (((b10 - 247) * 256) + b() + 108));
                this.f29511d++;
            } else if (b10 >= 251 && b10 <= 254) {
                this.f29510c[this.f29511d] = Integer.valueOf((short) ((((-(b10 - 251)) * 256) - b()) - 108));
                this.f29511d++;
            } else if (b10 == 30) {
                String str = "";
                boolean z11 = false;
                byte b11 = 0;
                char c10 = 0;
                int i11 = 0;
                while (!z11) {
                    if (b11 == 0) {
                        c10 = b();
                        b11 = 2;
                    }
                    if (b11 == 1) {
                        i11 = c10 / 16;
                        b11 = (byte) (b11 - 1);
                    }
                    if (b11 == 2) {
                        i11 = c10 % 16;
                        b11 = (byte) (b11 - 1);
                    }
                    switch (i11) {
                        case 10:
                            str = str + ".";
                            break;
                        case 11:
                            str = str + "E";
                            break;
                        case 12:
                            str = str + "E-";
                            break;
                        case 13:
                        default:
                            if (i11 >= 0 && i11 <= 9) {
                                str = str + String.valueOf(i11);
                                break;
                            } else {
                                str = str + "<NIBBLE ERROR: " + i11 + '>';
                                z11 = true;
                                break;
                            }
                            break;
                        case 14:
                            str = str + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR;
                            break;
                        case 15:
                            z11 = true;
                            break;
                    }
                }
                Object[] objArr = this.f29510c;
                int i12 = this.f29511d;
                objArr[i12] = str;
                this.f29511d = i12 + 1;
            } else if (b10 <= 21) {
                if (b10 != '\f') {
                    this.f29509b = f29506p[b10];
                } else {
                    this.f29509b = f29506p[b() + ' '];
                }
                z10 = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public j d(int i10) {
        l(i10);
        char a10 = a();
        if (a10 == 0) {
            return new j(this.f29512e, i10, 2);
        }
        char b10 = b();
        l(i10 + 2 + 1 + (a10 * b10));
        return new j(this.f29512e, i10, ((a10 + 1) * b10) + 3 + (h(b10) - 1));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int[] e(int i10) {
        l(i10);
        char a10 = a();
        int i11 = a10 + 1;
        int[] iArr = new int[i11];
        if (a10 == 0) {
            iArr[0] = -1;
            return iArr;
        }
        char b10 = b();
        for (int i12 = 0; i12 <= a10; i12++) {
            iArr[i12] = ((((i10 + 2) + 1) + (i11 * b10)) - 1) + h(b10);
        }
        return iArr;
    }

    int f() {
        try {
            return this.f29512e.readInt();
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }

    public String[] g() {
        String[] strArr = new String[this.f29522o.length];
        int i10 = 0;
        while (true) {
            c[] cVarArr = this.f29522o;
            if (i10 < cVarArr.length) {
                strArr[i10] = cVarArr[i10].f29526a;
                i10++;
            } else {
                return strArr;
            }
        }
    }

    int h(int i10) {
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 = (i11 * 256) + b();
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int i() {
        try {
            return this.f29512e.c();
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }

    short j() {
        try {
            return this.f29512e.readShort();
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }

    public String k(char c10) {
        String[] strArr = f29507q;
        if (c10 < strArr.length) {
            return strArr[c10];
        }
        if (c10 >= strArr.length + (this.f29520m.length - 1)) {
            return null;
        }
        int length = c10 - strArr.length;
        int i10 = i();
        l(this.f29520m[length]);
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = this.f29520m[length]; i11 < this.f29520m[length + 1]; i11++) {
            sb2.append(b());
        }
        l(i10);
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l(int i10) {
        try {
            this.f29512e.t(i10);
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }

    /* compiled from: CFFFont.java */
    /* loaded from: classes4.dex */
    protected static abstract class g {

        /* renamed from: a  reason: collision with root package name */
        protected int f29555a = -1;

        protected g() {
        }

        public void b(int[] iArr) {
            this.f29555a = iArr[0];
        }

        public void c() {
        }

        public void a(byte[] bArr) {
        }
    }
}
