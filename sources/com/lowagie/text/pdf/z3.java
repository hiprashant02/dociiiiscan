package com.lowagie.text.pdf;

import com.google.api.client.googleapis.media.MediaHttpUploader;
import com.lowagie.text.DocumentException;
import com.lowagie.text.ExceptionConverter;
import com.lowagie.text.pdf.c;
import com.microsoft.identity.common.java.authscheme.TokenAuthenticationScheme;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import okhttp3.internal.http2.Settings;
import org.opencv.android.LoaderCallbackInterface;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TrueTypeFont.java */
/* loaded from: classes4.dex */
public class z3 extends com.lowagie.text.pdf.c {
    static final String[] X = {"1252 Latin 1", "1250 Latin 2: Eastern Europe", "1251 Cyrillic", "1253 Greek", "1254 Turkish", "1255 Hebrew", "1256 Arabic", "1257 Windows Baltic", "1258 Vietnamese", null, null, null, null, null, null, null, "874 Thai", "932 JIS/Japan", "936 Chinese: Simplified chars--PRC and Singapore", "949 Korean Wansung", "950 Chinese: Traditional chars--Taiwan and Hong Kong", "1361 Korean Johab", null, null, null, null, null, null, null, "Macintosh Character Set (US Roman)", "OEM Character Set", "Symbol Character Set", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, "869 IBM Greek", "866 MS-DOS Russian", "865 MS-DOS Nordic", "864 Arabic", "863 MS-DOS Canadian French", "862 Hebrew", "861 MS-DOS Icelandic", "860 MS-DOS Portuguese", "857 IBM Turkish", "855 IBM Cyrillic; primarily Russian", "852 Latin 2", "775 MS-DOS Baltic", "737 Greek; former 437 G", "708 Arabic; ASMO 708", "850 WE/Latin 1", "437 US"};
    protected boolean A;
    protected int B;
    protected int C;
    protected int D;
    protected String E;
    protected String F;
    protected a G;
    protected b H;
    protected c I;
    protected int[] J;
    protected int[][] K;
    protected HashMap<Integer, int[]> L;
    protected HashMap<Integer, int[]> M;
    protected HashMap<Integer, int[]> N;
    protected x O;
    protected String P;
    protected String[][] Q;
    protected String[][] R;
    protected String[][] S;
    protected double T;
    protected boolean U;
    protected int V;
    protected int W;

    /* renamed from: w  reason: collision with root package name */
    protected boolean f30140w;

    /* renamed from: x  reason: collision with root package name */
    protected HashMap<String, int[]> f30141x;

    /* renamed from: y  reason: collision with root package name */
    protected t3 f30142y;

    /* renamed from: z  reason: collision with root package name */
    protected String f30143z;

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: TrueTypeFont.java */
    /* loaded from: classes4.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        int f30144a;

        /* renamed from: b  reason: collision with root package name */
        int f30145b;

        /* renamed from: c  reason: collision with root package name */
        short f30146c;

        /* renamed from: d  reason: collision with root package name */
        short f30147d;

        /* renamed from: e  reason: collision with root package name */
        short f30148e;

        /* renamed from: f  reason: collision with root package name */
        short f30149f;

        /* renamed from: g  reason: collision with root package name */
        int f30150g;

        protected a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: TrueTypeFont.java */
    /* loaded from: classes4.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        short f30151a;

        /* renamed from: b  reason: collision with root package name */
        short f30152b;

        /* renamed from: c  reason: collision with root package name */
        short f30153c;

        /* renamed from: d  reason: collision with root package name */
        int f30154d;

        /* renamed from: e  reason: collision with root package name */
        short f30155e;

        /* renamed from: f  reason: collision with root package name */
        short f30156f;

        /* renamed from: g  reason: collision with root package name */
        short f30157g;

        /* renamed from: h  reason: collision with root package name */
        short f30158h;

        /* renamed from: i  reason: collision with root package name */
        short f30159i;

        /* renamed from: j  reason: collision with root package name */
        int f30160j;

        protected b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: TrueTypeFont.java */
    /* loaded from: classes4.dex */
    public static class c {
        int A;
        int B;

        /* renamed from: a  reason: collision with root package name */
        short f30161a;

        /* renamed from: b  reason: collision with root package name */
        int f30162b;

        /* renamed from: c  reason: collision with root package name */
        int f30163c;

        /* renamed from: d  reason: collision with root package name */
        short f30164d;

        /* renamed from: e  reason: collision with root package name */
        short f30165e;

        /* renamed from: f  reason: collision with root package name */
        short f30166f;

        /* renamed from: g  reason: collision with root package name */
        short f30167g;

        /* renamed from: h  reason: collision with root package name */
        short f30168h;

        /* renamed from: i  reason: collision with root package name */
        short f30169i;

        /* renamed from: j  reason: collision with root package name */
        short f30170j;

        /* renamed from: k  reason: collision with root package name */
        short f30171k;

        /* renamed from: l  reason: collision with root package name */
        short f30172l;

        /* renamed from: m  reason: collision with root package name */
        short f30173m;

        /* renamed from: n  reason: collision with root package name */
        short f30174n;

        /* renamed from: o  reason: collision with root package name */
        short f30175o;

        /* renamed from: p  reason: collision with root package name */
        byte[] f30176p = new byte[10];

        /* renamed from: q  reason: collision with root package name */
        byte[] f30177q = new byte[4];

        /* renamed from: r  reason: collision with root package name */
        int f30178r;

        /* renamed from: s  reason: collision with root package name */
        int f30179s;

        /* renamed from: t  reason: collision with root package name */
        int f30180t;

        /* renamed from: u  reason: collision with root package name */
        short f30181u;

        /* renamed from: v  reason: collision with root package name */
        short f30182v;

        /* renamed from: w  reason: collision with root package name */
        short f30183w;

        /* renamed from: x  reason: collision with root package name */
        int f30184x;

        /* renamed from: y  reason: collision with root package name */
        int f30185y;

        /* renamed from: z  reason: collision with root package name */
        int f30186z;

        protected c() {
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public z3() {
        this.f30140w = false;
        this.A = false;
        this.F = "";
        this.G = new a();
        this.H = new b();
        this.I = new c();
        this.O = new x();
        this.U = false;
    }

    protected static int[] P(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            int[] iArr = (int[]) it2.next();
            for (int i10 = 0; i10 < iArr.length; i10 += 2) {
                int i11 = i10 + 1;
                if (iArr.length > i11) {
                    arrayList2.add(new int[]{Math.max(0, Math.min(iArr[i10], iArr[i11])), Math.min((int) Settings.DEFAULT_INITIAL_WINDOW_SIZE, Math.max(iArr[i10], iArr[i11]))});
                }
            }
        }
        int i12 = 0;
        while (i12 < arrayList2.size() - 1) {
            int i13 = i12 + 1;
            int i14 = i13;
            while (i14 < arrayList2.size()) {
                int[] iArr2 = (int[]) arrayList2.get(i12);
                int[] iArr3 = (int[]) arrayList2.get(i14);
                int i15 = iArr2[0];
                int i16 = iArr3[0];
                if ((i15 >= i16 && i15 <= iArr3[1]) || (iArr2[1] >= i16 && i15 <= iArr3[1])) {
                    iArr2[0] = Math.min(i15, i16);
                    iArr2[1] = Math.max(iArr2[1], iArr3[1]);
                    arrayList2.remove(i14);
                    i14--;
                }
                i14++;
            }
            i12 = i13;
        }
        int[] iArr4 = new int[arrayList2.size() * 2];
        for (int i17 = 0; i17 < arrayList2.size(); i17++) {
            int[] iArr5 = (int[]) arrayList2.get(i17);
            int i18 = i17 * 2;
            iArr4[i18] = iArr5[0];
            iArr4[i18 + 1] = iArr5[1];
        }
        return iArr4;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static String Z(String str) {
        int indexOf = str.toLowerCase().indexOf(".ttc,");
        if (indexOf < 0) {
            return str;
        }
        return str.substring(0, indexOf + 4);
    }

    private void b0() {
        boolean z10;
        int[] iArr;
        int[] iArr2 = this.f30141x.get("head");
        if (iArr2 != null) {
            this.f30142y.t(iArr2[0] + 51);
            if (this.f30142y.readUnsignedShort() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            int[] iArr3 = this.f30141x.get("loca");
            if (iArr3 == null) {
                return;
            }
            this.f30142y.t(iArr3[0]);
            if (z10) {
                int i10 = iArr3[1] / 2;
                iArr = new int[i10];
                for (int i11 = 0; i11 < i10; i11++) {
                    iArr[i11] = this.f30142y.readUnsignedShort() * 2;
                }
            } else {
                int i12 = iArr3[1] / 4;
                iArr = new int[i12];
                for (int i13 = 0; i13 < i12; i13++) {
                    iArr[i13] = this.f30142y.readInt();
                }
            }
            int[] iArr4 = this.f30141x.get("glyf");
            if (iArr4 != null) {
                int i14 = iArr4[0];
                this.K = new int[iArr.length - 1];
                int i15 = 0;
                while (i15 < iArr.length - 1) {
                    int i16 = iArr[i15];
                    int i17 = i15 + 1;
                    if (i16 != iArr[i17]) {
                        this.f30142y.t(i16 + i14 + 2);
                        int[][] iArr5 = this.K;
                        int[] iArr6 = new int[4];
                        iArr6[0] = (this.f30142y.readShort() * 1000) / this.G.f30145b;
                        iArr6[1] = (this.f30142y.readShort() * 1000) / this.G.f30145b;
                        iArr6[2] = (this.f30142y.readShort() * 1000) / this.G.f30145b;
                        iArr6[3] = (this.f30142y.readShort() * 1000) / this.G.f30145b;
                        iArr5[i15] = iArr6;
                    }
                    i15 = i17;
                }
                return;
            }
            throw new DocumentException(p003if.a.d("table.1.does.not.exist.in.2", "glyf", this.f30143z + this.F));
        }
        throw new DocumentException(p003if.a.d("table.1.does.not.exist.in.2", "head", this.f30143z + this.F));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.lowagie.text.pdf.c
    public void M(q3 q3Var, u1 u1Var, Object[] objArr) {
        boolean z10;
        int i10;
        int i11;
        u1 u1Var2;
        byte[] h10;
        int[] X2;
        int intValue = ((Integer) objArr[0]).intValue();
        int intValue2 = ((Integer) objArr[1]).intValue();
        byte[] bArr = (byte[]) objArr[2];
        if (((Boolean) objArr[3]).booleanValue() && this.f29371m) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            int length = bArr.length - 1;
            for (int i12 = 0; i12 < bArr.length; i12++) {
                bArr[i12] = 1;
            }
            i11 = 0;
            i10 = length;
        } else {
            i10 = intValue2;
            i11 = intValue;
        }
        String str = "";
        if (this.f29366h) {
            if (this.A) {
                u1Var2 = q3Var.B(new c.a(d0(), "Type1C", this.f29367i)).a();
            } else {
                if (z10) {
                    str = i();
                }
                HashMap hashMap = new HashMap();
                for (int i13 = i11; i13 <= i10; i13++) {
                    if (bArr[i13] != 0) {
                        if (this.f29373o != null) {
                            int[] a10 = u.a(this.f29362d[i13]);
                            if (a10 != null) {
                                X2 = X(a10[0]);
                            } else {
                                X2 = null;
                            }
                        } else if (this.f29368j) {
                            X2 = X(i13);
                        } else {
                            X2 = X(this.f29363e[i13]);
                        }
                        if (X2 != null) {
                            hashMap.put(Integer.valueOf(X2[0]), null);
                        }
                    }
                }
                N(hashMap, false, z10);
                if (!z10 && this.D == 0 && this.f29359a == null) {
                    h10 = V();
                } else {
                    h10 = new a4(this.f30143z, new t3(this.f30142y), hashMap, this.D, true, !z10).h();
                }
                u1Var2 = q3Var.B(new c.a(h10, new int[]{h10.length}, this.f29367i)).a();
            }
        } else {
            u1Var2 = null;
        }
        String str2 = str;
        d1 U = U(u1Var2, str2, null);
        if (U != null) {
            u1Var2 = q3Var.B(U).a();
        }
        q3Var.E(T(u1Var2, str2, i11, i10, bArr), u1Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void N(Map<Integer, int[]> map, boolean z10, boolean z11) {
        int[] P;
        HashMap<Integer, int[]> hashMap;
        boolean z12;
        int i10;
        if (!z11) {
            ArrayList<int[]> arrayList = this.f29359a;
            if (arrayList != null || this.D > 0) {
                if (arrayList == null && this.D > 0) {
                    P = new int[]{0, Settings.DEFAULT_INITIAL_WINDOW_SIZE};
                } else {
                    P = P(arrayList);
                }
                boolean z13 = this.f29368j;
                if ((z13 || (hashMap = this.M) == null) && ((!z13 || (hashMap = this.L) == null) && (hashMap = this.M) == null)) {
                    hashMap = this.L;
                }
                for (Map.Entry<Integer, int[]> entry : hashMap.entrySet()) {
                    int[] value = entry.getValue();
                    Integer valueOf = Integer.valueOf(value[0]);
                    if (!map.containsKey(valueOf)) {
                        int intValue = entry.getKey().intValue();
                        int i11 = 0;
                        while (true) {
                            if (i11 < P.length) {
                                if (intValue >= P[i11] && P.length > (i10 = i11 + 1) && intValue <= P[i10]) {
                                    z12 = false;
                                    break;
                                }
                                i11 += 2;
                            } else {
                                z12 = true;
                                break;
                            }
                        }
                        if (!z12) {
                            map.put(valueOf, z10 ? new int[]{value[0], value[1], intValue} : null);
                        }
                    }
                }
            }
        }
    }

    void O() {
        int[] iArr = this.f30141x.get("CFF ");
        if (iArr != null) {
            this.A = true;
            this.B = iArr[0];
            this.C = iArr[1];
        }
    }

    void Q() {
        int[] iArr = this.f30141x.get("head");
        if (iArr != null) {
            boolean z10 = false;
            this.f30142y.t(iArr[0] + 16);
            this.G.f30144a = this.f30142y.readUnsignedShort();
            this.G.f30145b = this.f30142y.readUnsignedShort();
            this.f30142y.skipBytes(16);
            this.G.f30146c = this.f30142y.readShort();
            this.G.f30147d = this.f30142y.readShort();
            this.G.f30148e = this.f30142y.readShort();
            this.G.f30149f = this.f30142y.readShort();
            this.G.f30150g = this.f30142y.readUnsignedShort();
            int[] iArr2 = this.f30141x.get("hhea");
            if (iArr2 != null) {
                this.f30142y.t(iArr2[0] + 4);
                this.H.f30151a = this.f30142y.readShort();
                this.H.f30152b = this.f30142y.readShort();
                this.H.f30153c = this.f30142y.readShort();
                this.H.f30154d = this.f30142y.readUnsignedShort();
                this.H.f30155e = this.f30142y.readShort();
                this.H.f30156f = this.f30142y.readShort();
                this.H.f30157g = this.f30142y.readShort();
                this.H.f30158h = this.f30142y.readShort();
                this.H.f30159i = this.f30142y.readShort();
                this.f30142y.skipBytes(12);
                this.H.f30160j = this.f30142y.readUnsignedShort();
                int[] iArr3 = this.f30141x.get("OS/2");
                if (iArr3 != null) {
                    this.f30142y.t(iArr3[0]);
                    int readUnsignedShort = this.f30142y.readUnsignedShort();
                    this.I.f30161a = this.f30142y.readShort();
                    this.I.f30162b = this.f30142y.readUnsignedShort();
                    this.I.f30163c = this.f30142y.readUnsignedShort();
                    this.I.f30164d = this.f30142y.readShort();
                    this.I.f30165e = this.f30142y.readShort();
                    this.I.f30166f = this.f30142y.readShort();
                    this.I.f30167g = this.f30142y.readShort();
                    this.I.f30168h = this.f30142y.readShort();
                    this.I.f30169i = this.f30142y.readShort();
                    this.I.f30170j = this.f30142y.readShort();
                    this.I.f30171k = this.f30142y.readShort();
                    this.I.f30172l = this.f30142y.readShort();
                    this.I.f30173m = this.f30142y.readShort();
                    this.I.f30174n = this.f30142y.readShort();
                    this.I.f30175o = this.f30142y.readShort();
                    this.f30142y.readFully(this.I.f30176p);
                    this.f30142y.skipBytes(16);
                    this.f30142y.readFully(this.I.f30177q);
                    this.I.f30178r = this.f30142y.readUnsignedShort();
                    this.I.f30179s = this.f30142y.readUnsignedShort();
                    this.I.f30180t = this.f30142y.readUnsignedShort();
                    this.I.f30181u = this.f30142y.readShort();
                    this.I.f30182v = this.f30142y.readShort();
                    c cVar = this.I;
                    short s10 = cVar.f30182v;
                    if (s10 > 0) {
                        cVar.f30182v = (short) (-s10);
                    }
                    cVar.f30183w = this.f30142y.readShort();
                    this.I.f30184x = this.f30142y.readUnsignedShort();
                    this.I.f30185y = this.f30142y.readUnsignedShort();
                    c cVar2 = this.I;
                    cVar2.f30186z = 0;
                    cVar2.A = 0;
                    if (readUnsignedShort > 0) {
                        cVar2.f30186z = this.f30142y.readInt();
                        this.I.A = this.f30142y.readInt();
                    }
                    if (readUnsignedShort > 1) {
                        this.f30142y.skipBytes(2);
                        this.I.B = this.f30142y.readShort();
                    } else {
                        this.I.B = (int) (this.G.f30145b * 0.7d);
                    }
                    int[] iArr4 = this.f30141x.get("post");
                    if (iArr4 == null) {
                        b bVar = this.H;
                        this.T = ((-Math.atan2(bVar.f30159i, bVar.f30158h)) * 180.0d) / 3.141592653589793d;
                        return;
                    }
                    this.f30142y.t(iArr4[0] + 4);
                    this.T = this.f30142y.readShort() + (this.f30142y.readUnsignedShort() / 16384.0d);
                    this.V = this.f30142y.readShort();
                    this.W = this.f30142y.readShort();
                    if (this.f30142y.readInt() != 0) {
                        z10 = true;
                    }
                    this.U = z10;
                    return;
                }
                throw new DocumentException(p003if.a.d("table.1.does.not.exist.in.2", "OS/2", this.f30143z + this.F));
            }
            throw new DocumentException(p003if.a.d("table.1.does.not.exist.in.2", "hhea", this.f30143z + this.F));
        }
        throw new DocumentException(p003if.a.d("table.1.does.not.exist.in.2", "head", this.f30143z + this.F));
    }

    String[][] R() {
        String l02;
        int[] iArr = this.f30141x.get("name");
        if (iArr != null) {
            this.f30142y.t(iArr[0] + 2);
            int readUnsignedShort = this.f30142y.readUnsignedShort();
            int readUnsignedShort2 = this.f30142y.readUnsignedShort();
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < readUnsignedShort; i10++) {
                int readUnsignedShort3 = this.f30142y.readUnsignedShort();
                int readUnsignedShort4 = this.f30142y.readUnsignedShort();
                int readUnsignedShort5 = this.f30142y.readUnsignedShort();
                int readUnsignedShort6 = this.f30142y.readUnsignedShort();
                int readUnsignedShort7 = this.f30142y.readUnsignedShort();
                int readUnsignedShort8 = this.f30142y.readUnsignedShort();
                int c10 = this.f30142y.c();
                this.f30142y.t(iArr[0] + readUnsignedShort2 + readUnsignedShort8);
                if (readUnsignedShort3 != 0 && readUnsignedShort3 != 3 && (readUnsignedShort3 != 2 || readUnsignedShort4 != 1)) {
                    l02 = k0(readUnsignedShort7);
                } else {
                    l02 = l0(readUnsignedShort7);
                }
                arrayList.add(new String[]{String.valueOf(readUnsignedShort6), String.valueOf(readUnsignedShort3), String.valueOf(readUnsignedShort4), String.valueOf(readUnsignedShort5), l02});
                this.f30142y.t(c10);
            }
            String[][] strArr = new String[arrayList.size()];
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                strArr[i11] = (String[]) arrayList.get(i11);
            }
            return strArr;
        }
        throw new DocumentException(p003if.a.d("table.1.does.not.exist.in.2", "name", this.f30143z + this.F));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public String S() {
        int[] iArr = this.f30141x.get("name");
        if (iArr != null) {
            this.f30142y.t(iArr[0] + 2);
            int readUnsignedShort = this.f30142y.readUnsignedShort();
            int readUnsignedShort2 = this.f30142y.readUnsignedShort();
            for (int i10 = 0; i10 < readUnsignedShort; i10++) {
                int readUnsignedShort3 = this.f30142y.readUnsignedShort();
                this.f30142y.readUnsignedShort();
                this.f30142y.readUnsignedShort();
                int readUnsignedShort4 = this.f30142y.readUnsignedShort();
                int readUnsignedShort5 = this.f30142y.readUnsignedShort();
                int readUnsignedShort6 = this.f30142y.readUnsignedShort();
                if (readUnsignedShort4 == 6) {
                    this.f30142y.t(iArr[0] + readUnsignedShort2 + readUnsignedShort6);
                    if (readUnsignedShort3 != 0 && readUnsignedShort3 != 3) {
                        return k0(readUnsignedShort5);
                    }
                    return l0(readUnsignedShort5);
                }
            }
            return new File(this.f30143z).getName().replace(' ', '-');
        }
        throw new DocumentException(p003if.a.d("table.1.does.not.exist.in.2", "name", this.f30143z + this.F));
    }

    protected d1 T(u1 u1Var, String str, int i10, int i11, byte[] bArr) {
        h2 h2Var;
        d1 d1Var = new d1(a2.f29050e5);
        if (this.A) {
            d1Var.D(a2.Xa, a2.Vb);
            d1Var.D(a2.V, new a2(this.P + this.F));
        } else {
            d1Var.D(a2.Xa, a2.Mb);
            d1Var.D(a2.V, new a2(str + this.P + this.F));
        }
        d1Var.D(a2.V, new a2(str + this.P + this.F));
        if (!this.f29368j) {
            int i12 = i10;
            while (true) {
                if (i12 > i11) {
                    break;
                } else if (!this.f29362d[i12].equals(".notdef")) {
                    i10 = i12;
                    break;
                } else {
                    i12++;
                }
            }
            if (!this.f29365g.equals("Cp1252") && !this.f29365g.equals("MacRoman")) {
                d1 d1Var2 = new d1(a2.f29184p4);
                p0 p0Var = new p0();
                boolean z10 = true;
                for (int i13 = i10; i13 <= i11; i13++) {
                    if (bArr[i13] != 0) {
                        if (z10) {
                            p0Var.s(new d2(i13));
                            z10 = false;
                        }
                        p0Var.s(new a2(this.f29362d[i13]));
                    } else {
                        z10 = true;
                    }
                }
                d1Var2.D(a2.L3, p0Var);
                d1Var.D(a2.f29184p4, d1Var2);
            } else {
                a2 a2Var = a2.f29184p4;
                if (this.f29365g.equals("Cp1252")) {
                    h2Var = a2.Lc;
                } else {
                    h2Var = a2.f29115j7;
                }
                d1Var.D(a2Var, h2Var);
            }
        }
        d1Var.D(a2.P4, new d2(i10));
        d1Var.D(a2.O6, new d2(i11));
        p0 p0Var2 = new p0();
        while (i10 <= i11) {
            if (bArr[i10] == 0) {
                p0Var2.s(new d2(0));
            } else {
                p0Var2.s(new d2(this.f29361c[i10]));
            }
            i10++;
        }
        d1Var.D(a2.Jc, p0Var2);
        if (u1Var != null) {
            d1Var.D(a2.f29076g5, u1Var);
        }
        return d1Var;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public d1 U(u1 u1Var, String str, u1 u1Var2) {
        int i10;
        d1 d1Var = new d1(a2.f29076g5);
        d1Var.D(a2.K, new d2((this.I.f30181u * 1000) / this.G.f30145b));
        d1Var.D(a2.A0, new d2((this.I.B * 1000) / this.G.f30145b));
        d1Var.D(a2.D3, new d2((this.I.f30182v * 1000) / this.G.f30145b));
        a2 a2Var = a2.f29063f5;
        a aVar = this.G;
        int i11 = aVar.f30145b;
        d1Var.D(a2Var, new y2((aVar.f30146c * 1000) / i11, (aVar.f30147d * 1000) / i11, (aVar.f30148e * 1000) / i11, (aVar.f30149f * 1000) / i11));
        if (u1Var2 != null) {
            d1Var.D(a2.Q0, u1Var2);
        }
        if (this.A) {
            if (this.f29365g.startsWith("Identity-")) {
                a2 a2Var2 = a2.f29137l5;
                d1Var.D(a2Var2, new a2(str + this.P + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + this.f29365g));
            } else {
                a2 a2Var3 = a2.f29137l5;
                d1Var.D(a2Var3, new a2(str + this.P + this.F));
            }
        } else {
            a2 a2Var4 = a2.f29137l5;
            d1Var.D(a2Var4, new a2(str + this.P + this.F));
        }
        d1Var.D(a2.f29294y6, new d2(this.T));
        d1Var.D(a2.Ma, new d2(80));
        if (u1Var != null) {
            if (this.A) {
                d1Var.D(a2.f29113j5, u1Var);
            } else {
                d1Var.D(a2.f29101i5, u1Var);
            }
        }
        boolean z10 = this.U;
        if (this.f29368j) {
            i10 = 4;
        } else {
            i10 = 32;
        }
        int i12 = (z10 ? 1 : 0) | i10;
        int i13 = this.G.f30150g;
        if ((i13 & 2) != 0) {
            i12 |= 64;
        }
        if ((i13 & 1) != 0) {
            i12 |= MediaHttpUploader.MINIMUM_CHUNK_SIZE;
        }
        d1Var.D(a2.Z4, new d2(i12));
        return d1Var;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public byte[] V() {
        t3 t3Var;
        Throwable th2;
        try {
            t3Var = new t3(this.f30142y);
            try {
                t3Var.n();
                byte[] bArr = new byte[t3Var.f()];
                t3Var.readFully(bArr);
                try {
                    t3Var.close();
                } catch (Exception unused) {
                }
                return bArr;
            } catch (Throwable th3) {
                th2 = th3;
                if (t3Var != null) {
                    try {
                        t3Var.close();
                    } catch (Exception unused2) {
                    }
                }
                throw th2;
            }
        } catch (Throwable th4) {
            t3Var = null;
            th2 = th4;
        }
    }

    protected int W(int i10) {
        int[] iArr = this.J;
        if (i10 >= iArr.length) {
            i10 = iArr.length - 1;
        }
        return iArr[i10];
    }

    public int[] X(int i10) {
        HashMap<Integer, int[]> hashMap;
        HashMap<Integer, int[]> hashMap2;
        HashMap<Integer, int[]> hashMap3 = this.N;
        if (hashMap3 != null) {
            return hashMap3.get(Integer.valueOf(i10));
        }
        boolean z10 = this.f29368j;
        if (!z10 && (hashMap2 = this.M) != null) {
            return hashMap2.get(Integer.valueOf(i10));
        }
        if (z10 && (hashMap = this.L) != null) {
            return hashMap.get(Integer.valueOf(i10));
        }
        HashMap<Integer, int[]> hashMap4 = this.M;
        if (hashMap4 != null) {
            return hashMap4.get(Integer.valueOf(i10));
        }
        HashMap<Integer, int[]> hashMap5 = this.L;
        if (hashMap5 != null) {
            return hashMap5.get(Integer.valueOf(i10));
        }
        return null;
    }

    String[][] Y(int i10) {
        String l02;
        int[] iArr = this.f30141x.get("name");
        if (iArr != null) {
            this.f30142y.t(iArr[0] + 2);
            int readUnsignedShort = this.f30142y.readUnsignedShort();
            int readUnsignedShort2 = this.f30142y.readUnsignedShort();
            ArrayList arrayList = new ArrayList();
            for (int i11 = 0; i11 < readUnsignedShort; i11++) {
                int readUnsignedShort3 = this.f30142y.readUnsignedShort();
                int readUnsignedShort4 = this.f30142y.readUnsignedShort();
                int readUnsignedShort5 = this.f30142y.readUnsignedShort();
                int readUnsignedShort6 = this.f30142y.readUnsignedShort();
                int readUnsignedShort7 = this.f30142y.readUnsignedShort();
                int readUnsignedShort8 = this.f30142y.readUnsignedShort();
                if (readUnsignedShort6 == i10) {
                    int c10 = this.f30142y.c();
                    this.f30142y.t(iArr[0] + readUnsignedShort2 + readUnsignedShort8);
                    if (readUnsignedShort3 != 0 && readUnsignedShort3 != 3 && (readUnsignedShort3 != 2 || readUnsignedShort4 != 1)) {
                        l02 = k0(readUnsignedShort7);
                    } else {
                        l02 = l0(readUnsignedShort7);
                    }
                    arrayList.add(new String[]{String.valueOf(readUnsignedShort3), String.valueOf(readUnsignedShort4), String.valueOf(readUnsignedShort5), l02});
                    this.f30142y.t(c10);
                }
            }
            String[][] strArr = new String[arrayList.size()];
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                strArr[i12] = (String[]) arrayList.get(i12);
            }
            return strArr;
        }
        throw new DocumentException(p003if.a.d("table.1.does.not.exist.in.2", "name", this.f30143z + this.F));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a0(byte[] bArr, boolean z10) {
        this.f30141x = new HashMap<>();
        try {
            if (bArr == null) {
                this.f30142y = new t3(this.f30143z, z10, com.lowagie.text.i.f28913t);
            } else {
                this.f30142y = new t3(bArr);
            }
            if (this.E.length() > 0) {
                int parseInt = Integer.parseInt(this.E);
                if (parseInt >= 0) {
                    if (k0(4).equals("ttcf")) {
                        this.f30142y.skipBytes(4);
                        int readInt = this.f30142y.readInt();
                        if (parseInt < readInt) {
                            this.f30142y.skipBytes(parseInt * 4);
                            this.D = this.f30142y.readInt();
                        } else {
                            throw new DocumentException(p003if.a.e("the.font.index.for.1.must.be.between.0.and.2.it.was.3", this.f30143z, String.valueOf(readInt - 1), String.valueOf(parseInt)));
                        }
                    } else {
                        throw new DocumentException(p003if.a.c("1.is.not.a.valid.ttc.file", this.f30143z));
                    }
                } else {
                    throw new DocumentException(p003if.a.c("the.font.index.for.1.must.be.positive", this.f30143z));
                }
            }
            this.f30142y.t(this.D);
            int readInt2 = this.f30142y.readInt();
            if (readInt2 != 65536 && readInt2 != 1330926671) {
                throw new DocumentException(p003if.a.c("1.is.not.a.valid.ttf.or.otf.file", this.f30143z));
            }
            int readUnsignedShort = this.f30142y.readUnsignedShort();
            this.f30142y.skipBytes(6);
            for (int i10 = 0; i10 < readUnsignedShort; i10++) {
                String k02 = k0(4);
                this.f30142y.skipBytes(4);
                this.f30141x.put(k02, new int[]{this.f30142y.readInt(), this.f30142y.readInt()});
            }
            O();
            this.P = S();
            this.Q = Y(4);
            this.S = Y(1);
            this.R = R();
            if (!this.f30140w) {
                Q();
                i0();
                c0();
                j0();
                b0();
            }
        } finally {
            t3 t3Var = this.f30142y;
            if (t3Var != null) {
                t3Var.close();
                if (!this.f29366h) {
                    this.f30142y = null;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void c0() {
        int[] iArr = this.f30141x.get("cmap");
        if (iArr != null) {
            this.f30142y.t(iArr[0]);
            this.f30142y.skipBytes(2);
            int readUnsignedShort = this.f30142y.readUnsignedShort();
            this.f29368j = false;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            for (int i14 = 0; i14 < readUnsignedShort; i14++) {
                int readUnsignedShort2 = this.f30142y.readUnsignedShort();
                int readUnsignedShort3 = this.f30142y.readUnsignedShort();
                int readInt = this.f30142y.readInt();
                if (readUnsignedShort2 == 3 && readUnsignedShort3 == 0) {
                    this.f29368j = true;
                    i12 = readInt;
                } else if (readUnsignedShort2 == 3 && readUnsignedShort3 == 1) {
                    i11 = readInt;
                } else if (readUnsignedShort2 == 3 && readUnsignedShort3 == 10) {
                    i13 = readInt;
                }
                if (readUnsignedShort2 == 1 && readUnsignedShort3 == 0) {
                    i10 = readInt;
                }
            }
            if (i10 > 0) {
                this.f30142y.t(iArr[0] + i10);
                int readUnsignedShort4 = this.f30142y.readUnsignedShort();
                if (readUnsignedShort4 != 0) {
                    if (readUnsignedShort4 != 4) {
                        if (readUnsignedShort4 == 6) {
                            this.L = h0();
                        }
                    } else {
                        this.L = g0();
                    }
                } else {
                    this.L = e0();
                }
            }
            if (i11 > 0) {
                this.f30142y.t(iArr[0] + i11);
                if (this.f30142y.readUnsignedShort() == 4) {
                    this.M = g0();
                }
            }
            if (i12 > 0) {
                this.f30142y.t(iArr[0] + i12);
                if (this.f30142y.readUnsignedShort() == 4) {
                    this.L = g0();
                }
            }
            if (i13 > 0) {
                this.f30142y.t(iArr[0] + i13);
                int readUnsignedShort5 = this.f30142y.readUnsignedShort();
                if (readUnsignedShort5 != 0) {
                    if (readUnsignedShort5 != 4) {
                        if (readUnsignedShort5 != 6) {
                            if (readUnsignedShort5 == 12) {
                                this.N = f0();
                                return;
                            }
                            return;
                        }
                        this.N = h0();
                        return;
                    }
                    this.N = g0();
                    return;
                }
                this.N = e0();
                return;
            }
            return;
        }
        throw new DocumentException(p003if.a.d("table.1.does.not.exist.in.2", "cmap", this.f30143z + this.F));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public byte[] d0() {
        t3 t3Var = new t3(this.f30142y);
        byte[] bArr = new byte[this.C];
        try {
            t3Var.n();
            t3Var.t(this.B);
            t3Var.readFully(bArr);
            return bArr;
        } finally {
            try {
                t3Var.close();
            } catch (Exception unused) {
            }
        }
    }

    HashMap<Integer, int[]> e0() {
        HashMap<Integer, int[]> hashMap = new HashMap<>();
        this.f30142y.skipBytes(4);
        for (int i10 = 0; i10 < 256; i10++) {
            int readUnsignedByte = this.f30142y.readUnsignedByte();
            hashMap.put(Integer.valueOf(i10), new int[]{readUnsignedByte, W(readUnsignedByte)});
        }
        return hashMap;
    }

    HashMap<Integer, int[]> f0() {
        HashMap<Integer, int[]> hashMap = new HashMap<>();
        this.f30142y.skipBytes(2);
        this.f30142y.readInt();
        this.f30142y.skipBytes(4);
        int readInt = this.f30142y.readInt();
        for (int i10 = 0; i10 < readInt; i10++) {
            int readInt2 = this.f30142y.readInt();
            int readInt3 = this.f30142y.readInt();
            for (int readInt4 = this.f30142y.readInt(); readInt4 <= readInt2; readInt4++) {
                hashMap.put(Integer.valueOf(readInt4), new int[]{readInt3, W(readInt3)});
                readInt3++;
            }
        }
        return hashMap;
    }

    HashMap<Integer, int[]> g0() {
        int i10;
        int i11;
        HashMap<Integer, int[]> hashMap = new HashMap<>();
        int readUnsignedShort = this.f30142y.readUnsignedShort();
        this.f30142y.skipBytes(2);
        int readUnsignedShort2 = this.f30142y.readUnsignedShort() / 2;
        this.f30142y.skipBytes(6);
        int[] iArr = new int[readUnsignedShort2];
        for (int i12 = 0; i12 < readUnsignedShort2; i12++) {
            iArr[i12] = this.f30142y.readUnsignedShort();
        }
        this.f30142y.skipBytes(2);
        int[] iArr2 = new int[readUnsignedShort2];
        for (int i13 = 0; i13 < readUnsignedShort2; i13++) {
            iArr2[i13] = this.f30142y.readUnsignedShort();
        }
        int[] iArr3 = new int[readUnsignedShort2];
        for (int i14 = 0; i14 < readUnsignedShort2; i14++) {
            iArr3[i14] = this.f30142y.readUnsignedShort();
        }
        int[] iArr4 = new int[readUnsignedShort2];
        for (int i15 = 0; i15 < readUnsignedShort2; i15++) {
            iArr4[i15] = this.f30142y.readUnsignedShort();
        }
        int i16 = ((readUnsignedShort / 2) - 8) - (readUnsignedShort2 * 4);
        int[] iArr5 = new int[i16];
        for (int i17 = 0; i17 < i16; i17++) {
            iArr5[i17] = this.f30142y.readUnsignedShort();
        }
        for (int i18 = 0; i18 < readUnsignedShort2; i18++) {
            for (int i19 = iArr2[i18]; i19 <= iArr[i18] && i19 != 65535; i19++) {
                int i20 = iArr4[i18];
                if (i20 == 0) {
                    i10 = iArr3[i18] + i19;
                } else {
                    int i21 = ((((i20 / 2) + i18) - readUnsignedShort2) + i19) - iArr2[i18];
                    if (i21 < i16) {
                        i10 = iArr5[i21] + iArr3[i18];
                    }
                }
                int i22 = 65535 & i10;
                int[] iArr6 = {i22, W(i22)};
                if (this.f29368j && (65280 & i19) == 61440) {
                    i11 = i19 & LoaderCallbackInterface.INIT_FAILED;
                } else {
                    i11 = i19;
                }
                hashMap.put(Integer.valueOf(i11), iArr6);
            }
        }
        return hashMap;
    }

    HashMap<Integer, int[]> h0() {
        HashMap<Integer, int[]> hashMap = new HashMap<>();
        this.f30142y.skipBytes(4);
        int readUnsignedShort = this.f30142y.readUnsignedShort();
        int readUnsignedShort2 = this.f30142y.readUnsignedShort();
        for (int i10 = 0; i10 < readUnsignedShort2; i10++) {
            int readUnsignedShort3 = this.f30142y.readUnsignedShort();
            hashMap.put(Integer.valueOf(i10 + readUnsignedShort), new int[]{readUnsignedShort3, W(readUnsignedShort3)});
        }
        return hashMap;
    }

    protected void i0() {
        int[] iArr = this.f30141x.get("hmtx");
        if (iArr != null) {
            this.f30142y.t(iArr[0]);
            this.J = new int[this.H.f30160j];
            for (int i10 = 0; i10 < this.H.f30160j; i10++) {
                this.J[i10] = (this.f30142y.readUnsignedShort() * 1000) / this.G.f30145b;
                this.f30142y.readUnsignedShort();
            }
            return;
        }
        throw new DocumentException(p003if.a.d("table.1.does.not.exist.in.2", "hmtx", this.f30143z + this.F));
    }

    void j0() {
        int[] iArr = this.f30141x.get("kern");
        if (iArr == null) {
            return;
        }
        this.f30142y.t(iArr[0] + 2);
        int readUnsignedShort = this.f30142y.readUnsignedShort();
        int i10 = iArr[0] + 4;
        int i11 = 0;
        for (int i12 = 0; i12 < readUnsignedShort; i12++) {
            i10 += i11;
            this.f30142y.t(i10);
            this.f30142y.skipBytes(2);
            i11 = this.f30142y.readUnsignedShort();
            if ((this.f30142y.readUnsignedShort() & 65527) == 1) {
                int readUnsignedShort2 = this.f30142y.readUnsignedShort();
                this.f30142y.skipBytes(6);
                for (int i13 = 0; i13 < readUnsignedShort2; i13++) {
                    this.O.g(this.f30142y.readInt(), (this.f30142y.readShort() * 1000) / this.G.f30145b);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String k0(int i10) {
        byte[] bArr = new byte[i10];
        this.f30142y.readFully(bArr);
        try {
            return new String(bArr, "Cp1252");
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }

    protected String l0(int i10) {
        StringBuilder sb2 = new StringBuilder();
        int i11 = i10 / 2;
        for (int i12 = 0; i12 < i11; i12++) {
            sb2.append(this.f30142y.readChar());
        }
        return sb2.toString();
    }

    @Override // com.lowagie.text.pdf.c
    public String[][] s() {
        return this.S;
    }

    @Override // com.lowagie.text.pdf.c
    public float t(int i10, float f10) {
        float f11;
        int i11;
        switch (i10) {
            case 1:
                return (this.I.f30181u * f10) / this.G.f30145b;
            case 2:
                return (this.I.B * f10) / this.G.f30145b;
            case 3:
                return (this.I.f30182v * f10) / this.G.f30145b;
            case 4:
                return (float) this.T;
            case 5:
                a aVar = this.G;
                f11 = f10 * aVar.f30146c;
                i11 = aVar.f30145b;
                break;
            case 6:
                a aVar2 = this.G;
                f11 = f10 * aVar2.f30147d;
                i11 = aVar2.f30145b;
                break;
            case 7:
                a aVar3 = this.G;
                f11 = f10 * aVar3.f30148e;
                i11 = aVar3.f30145b;
                break;
            case 8:
                a aVar4 = this.G;
                f11 = f10 * aVar4.f30149f;
                i11 = aVar4.f30145b;
                break;
            case 9:
                f11 = f10 * this.H.f30151a;
                i11 = this.G.f30145b;
                break;
            case 10:
                f11 = f10 * this.H.f30152b;
                i11 = this.G.f30145b;
                break;
            case 11:
                f11 = f10 * this.H.f30153c;
                i11 = this.G.f30145b;
                break;
            case 12:
                f11 = f10 * this.H.f30154d;
                i11 = this.G.f30145b;
                break;
            case 13:
                return ((this.V - (this.W / 2)) * f10) / this.G.f30145b;
            case 14:
                return (this.W * f10) / this.G.f30145b;
            case 15:
                return (this.I.f30174n * f10) / this.G.f30145b;
            case 16:
                return (this.I.f30173m * f10) / this.G.f30145b;
            case 17:
                return (this.I.f30166f * f10) / this.G.f30145b;
            case 18:
                return ((-this.I.f30168h) * f10) / this.G.f30145b;
            case 19:
                return (this.I.f30170j * f10) / this.G.f30145b;
            case 20:
                return (this.I.f30172l * f10) / this.G.f30145b;
            default:
                return 0.0f;
        }
        return f11 / i11;
    }

    @Override // com.lowagie.text.pdf.c
    public String[][] v() {
        return this.Q;
    }

    @Override // com.lowagie.text.pdf.c
    public String w() {
        return this.P;
    }

    @Override // com.lowagie.text.pdf.c
    protected int[] x(int i10, String str) {
        HashMap<Integer, int[]> hashMap;
        int[] iArr;
        int[][] iArr2;
        if (str == null || (hashMap = this.M) == null) {
            hashMap = this.L;
        }
        if (hashMap == null || (iArr = hashMap.get(Integer.valueOf(i10))) == null || (iArr2 = this.K) == null) {
            return null;
        }
        return iArr2[iArr[0]];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.lowagie.text.pdf.c
    public int y(int i10, String str) {
        int[] X2 = X(i10);
        if (X2 == null) {
            return 0;
        }
        return X2[1];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public z3(String str, String str2, boolean z10, byte[] bArr, boolean z11, boolean z12) {
        this.f30140w = false;
        this.A = false;
        this.F = "";
        this.G = new a();
        this.H = new b();
        this.I = new c();
        this.O = new x();
        this.U = false;
        this.f30140w = z11;
        String n10 = com.lowagie.text.pdf.c.n(str);
        String Z = Z(n10);
        if (n10.length() < str.length()) {
            this.F = str.substring(n10.length());
        }
        this.f29365g = str2;
        this.f29366h = z10;
        this.f30143z = Z;
        this.f29360b = 1;
        this.E = "";
        if (Z.length() < n10.length()) {
            this.E = n10.substring(Z.length() + 1);
        }
        if (!this.f30143z.toLowerCase().endsWith(".ttf") && !this.f30143z.toLowerCase().endsWith(".otf") && !this.f30143z.toLowerCase().endsWith(".ttc")) {
            throw new DocumentException(p003if.a.c("1.is.not.a.ttf.otf.or.ttc.font.file", this.f30143z + this.F));
        }
        a0(bArr, z12);
        if (!z11 && this.f29366h && this.I.f30164d == 2) {
            throw new DocumentException(p003if.a.c("1.cannot.be.embedded.due.to.licensing.restrictions", this.f30143z + this.F));
        }
        if (!this.f29365g.startsWith("#")) {
            h1.c(TokenAuthenticationScheme.SCHEME_DELIMITER, str2);
        }
        d();
    }
}
