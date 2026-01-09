package com.lowagie.text.pdf;

import com.facebook.spectrum.image.ImageSize;
import com.inmobi.commons.core.configs.AdConfig;
import com.lowagie.text.DocumentException;
import com.lowagie.text.ExceptionConverter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
/* compiled from: TrueTypeFontSubSet.java */
/* loaded from: classes4.dex */
class a4 {

    /* renamed from: s  reason: collision with root package name */
    static final String[] f29314s = {"cvt ", "fpgm", "glyf", "head", "hhea", "hmtx", "loca", "maxp", "prep"};

    /* renamed from: t  reason: collision with root package name */
    static final String[] f29315t = {"cmap", "cvt ", "fpgm", "glyf", "head", "hhea", "hmtx", "loca", "maxp", "prep"};

    /* renamed from: u  reason: collision with root package name */
    static final String[] f29316u = {"OS/2", "cmap", "cvt ", "fpgm", "glyf", "head", "hhea", "hmtx", "loca", "maxp", "name, prep"};

    /* renamed from: v  reason: collision with root package name */
    static final int[] f29317v = {0, 0, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4};

    /* renamed from: a  reason: collision with root package name */
    protected HashMap<String, int[]> f29318a;

    /* renamed from: b  reason: collision with root package name */
    protected t3 f29319b;

    /* renamed from: c  reason: collision with root package name */
    protected String f29320c;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f29321d;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f29322e;

    /* renamed from: f  reason: collision with root package name */
    protected boolean f29323f;

    /* renamed from: g  reason: collision with root package name */
    protected int[] f29324g;

    /* renamed from: h  reason: collision with root package name */
    protected HashMap<Integer, int[]> f29325h;

    /* renamed from: i  reason: collision with root package name */
    protected ArrayList<Integer> f29326i;

    /* renamed from: j  reason: collision with root package name */
    protected int f29327j;

    /* renamed from: k  reason: collision with root package name */
    protected int[] f29328k;

    /* renamed from: l  reason: collision with root package name */
    protected byte[] f29329l;

    /* renamed from: m  reason: collision with root package name */
    protected byte[] f29330m;

    /* renamed from: n  reason: collision with root package name */
    protected int f29331n;

    /* renamed from: o  reason: collision with root package name */
    protected int f29332o;

    /* renamed from: p  reason: collision with root package name */
    protected byte[] f29333p;

    /* renamed from: q  reason: collision with root package name */
    protected int f29334q;

    /* renamed from: r  reason: collision with root package name */
    protected int f29335r;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a4(String str, t3 t3Var, HashMap<Integer, int[]> hashMap, int i10, boolean z10, boolean z11) {
        this.f29320c = str;
        this.f29319b = t3Var;
        this.f29325h = hashMap;
        this.f29321d = z10;
        this.f29322e = z11;
        this.f29335r = i10;
        this.f29326i = new ArrayList<>(hashMap.keySet());
    }

    protected void a() {
        String[] strArr;
        int i10;
        int[] iArr;
        if (this.f29322e) {
            strArr = f29316u;
        } else if (this.f29321d) {
            strArr = f29315t;
        } else {
            strArr = f29314s;
        }
        int i11 = 2;
        int i12 = 0;
        for (String str : strArr) {
            if (!str.equals("glyf") && !str.equals("loca") && (iArr = this.f29318a.get(str)) != null) {
                i11++;
                i12 += (iArr[2] + 3) & (-4);
            }
        }
        int i13 = (i11 * 16) + 12;
        this.f29333p = new byte[i12 + this.f29329l.length + this.f29330m.length + i13];
        this.f29334q = 0;
        k(ImageSize.MAX_IMAGE_SIDE_DIMENSION);
        l(i11);
        int i14 = f29317v[i11];
        int i15 = 1 << i14;
        l(i15 * 16);
        l(i14);
        l((i11 - i15) * 16);
        for (String str2 : strArr) {
            int[] iArr2 = this.f29318a.get(str2);
            if (iArr2 != null) {
                m(str2);
                if (str2.equals("glyf")) {
                    k(b(this.f29330m));
                    i10 = this.f29331n;
                } else if (str2.equals("loca")) {
                    k(b(this.f29329l));
                    i10 = this.f29332o;
                } else {
                    k(iArr2[0]);
                    i10 = iArr2[2];
                }
                k(i13);
                k(i10);
                i13 += (i10 + 3) & (-4);
            }
        }
        for (String str3 : strArr) {
            int[] iArr3 = this.f29318a.get(str3);
            if (iArr3 != null) {
                if (str3.equals("glyf")) {
                    byte[] bArr = this.f29330m;
                    System.arraycopy(bArr, 0, this.f29333p, this.f29334q, bArr.length);
                    this.f29334q += this.f29330m.length;
                    this.f29330m = null;
                } else if (str3.equals("loca")) {
                    byte[] bArr2 = this.f29329l;
                    System.arraycopy(bArr2, 0, this.f29333p, this.f29334q, bArr2.length);
                    this.f29334q += this.f29329l.length;
                    this.f29329l = null;
                } else {
                    this.f29319b.t(iArr3[1]);
                    this.f29319b.readFully(this.f29333p, this.f29334q, iArr3[2]);
                    this.f29334q += (iArr3[2] + 3) & (-4);
                }
            }
        }
    }

    protected int b(byte[] bArr) {
        int length = bArr.length / 4;
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        for (int i15 = 0; i15 < length; i15++) {
            int i16 = i14 + 1;
            i13 += bArr[i14] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            int i17 = i16 + 1;
            i12 += bArr[i16] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            int i18 = i17 + 1;
            i11 += bArr[i17] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            i14 = i18 + 1;
            i10 += bArr[i18] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        }
        return i10 + (i11 << 8) + (i12 << 16) + (i13 << 24);
    }

    protected void c(int i10) {
        int i11;
        int[] iArr = this.f29324g;
        int i12 = iArr[i10];
        if (i12 == iArr[i10 + 1]) {
            return;
        }
        this.f29319b.t(this.f29327j + i12);
        if (this.f29319b.readShort() >= 0) {
            return;
        }
        this.f29319b.skipBytes(8);
        while (true) {
            int readUnsignedShort = this.f29319b.readUnsignedShort();
            Integer valueOf = Integer.valueOf(this.f29319b.readUnsignedShort());
            if (!this.f29325h.containsKey(valueOf)) {
                this.f29325h.put(valueOf, null);
                this.f29326i.add(valueOf);
            }
            if ((readUnsignedShort & 32) == 0) {
                return;
            }
            if ((readUnsignedShort & 1) != 0) {
                i11 = 4;
            } else {
                i11 = 2;
            }
            if ((readUnsignedShort & 8) != 0) {
                i11 += 2;
            } else if ((readUnsignedShort & 64) != 0) {
                i11 += 4;
            }
            if ((readUnsignedShort & 128) != 0) {
                i11 += 8;
            }
            this.f29319b.skipBytes(i11);
        }
    }

    protected void d() {
        int i10;
        this.f29328k = new int[this.f29324g.length];
        int size = this.f29326i.size();
        int[] iArr = new int[size];
        for (int i11 = 0; i11 < size; i11++) {
            iArr[i11] = this.f29326i.get(i11).intValue();
        }
        Arrays.sort(iArr);
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            int i14 = iArr[i13];
            int[] iArr2 = this.f29324g;
            i12 += iArr2[i14 + 1] - iArr2[i14];
        }
        this.f29331n = i12;
        this.f29330m = new byte[(i12 + 3) & (-4)];
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        while (true) {
            int[] iArr3 = this.f29328k;
            if (i15 < iArr3.length) {
                iArr3[i15] = i16;
                if (i17 < size && iArr[i17] == i15) {
                    i17++;
                    iArr3[i15] = i16;
                    int[] iArr4 = this.f29324g;
                    int i18 = iArr4[i15];
                    int i19 = i15 + 1;
                    if (iArr4.length > i19) {
                        i10 = iArr4[i19] - i18;
                    } else {
                        i10 = 0;
                    }
                    if (i10 > 0) {
                        this.f29319b.t(this.f29327j + i18);
                        this.f29319b.readFully(this.f29330m, i16, i10);
                        i16 += i10;
                    }
                }
                i15++;
            } else {
                return;
            }
        }
    }

    protected void e() {
        this.f29318a = new HashMap<>();
        this.f29319b.t(this.f29335r);
        if (this.f29319b.readInt() == 65536) {
            int readUnsignedShort = this.f29319b.readUnsignedShort();
            this.f29319b.skipBytes(6);
            for (int i10 = 0; i10 < readUnsignedShort; i10++) {
                this.f29318a.put(j(4), new int[]{this.f29319b.readInt(), this.f29319b.readInt(), this.f29319b.readInt()});
            }
            return;
        }
        throw new DocumentException(p003if.a.c("1.is.not.a.true.type.file", this.f29320c));
    }

    protected void f() {
        int[] iArr = this.f29318a.get("glyf");
        if (iArr != null) {
            if (!this.f29325h.containsKey(0)) {
                this.f29325h.put(0, null);
                this.f29326i.add(0);
            }
            this.f29327j = iArr[1];
            for (int i10 = 0; i10 < this.f29326i.size(); i10++) {
                c(this.f29326i.get(i10).intValue());
            }
            return;
        }
        throw new DocumentException(p003if.a.d("table.1.does.not.exist.in.2", "glyf", this.f29320c));
    }

    protected void g() {
        int[] iArr;
        if (this.f29323f) {
            this.f29332o = this.f29328k.length * 2;
        } else {
            this.f29332o = this.f29328k.length * 4;
        }
        byte[] bArr = new byte[(this.f29332o + 3) & (-4)];
        this.f29329l = bArr;
        this.f29333p = bArr;
        this.f29334q = 0;
        for (int i10 : this.f29328k) {
            if (this.f29323f) {
                l(i10 / 2);
            } else {
                k(i10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[] h() {
        try {
            this.f29319b.n();
            e();
            i();
            f();
            d();
            g();
            a();
            return this.f29333p;
        } finally {
            try {
                this.f29319b.close();
            } catch (Exception unused) {
            }
        }
    }

    protected void i() {
        boolean z10;
        int[] iArr = this.f29318a.get("head");
        if (iArr != null) {
            this.f29319b.t(iArr[1] + 51);
            int i10 = 0;
            if (this.f29319b.readUnsignedShort() == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f29323f = z10;
            int[] iArr2 = this.f29318a.get("loca");
            if (iArr2 != null) {
                this.f29319b.t(iArr2[1]);
                if (this.f29323f) {
                    int i11 = iArr2[2] / 2;
                    this.f29324g = new int[i11];
                    while (i10 < i11) {
                        this.f29324g[i10] = this.f29319b.readUnsignedShort() * 2;
                        i10++;
                    }
                    return;
                }
                int i12 = iArr2[2] / 4;
                this.f29324g = new int[i12];
                while (i10 < i12) {
                    this.f29324g[i10] = this.f29319b.readInt();
                    i10++;
                }
                return;
            }
            throw new DocumentException(p003if.a.d("table.1.does.not.exist.in.2", "loca", this.f29320c));
        }
        throw new DocumentException(p003if.a.d("table.1.does.not.exist.in.2", "head", this.f29320c));
    }

    protected String j(int i10) {
        byte[] bArr = new byte[i10];
        this.f29319b.readFully(bArr);
        try {
            return new String(bArr, "Cp1252");
        } catch (Exception e10) {
            throw new ExceptionConverter(e10);
        }
    }

    protected void k(int i10) {
        byte[] bArr = this.f29333p;
        int i11 = this.f29334q;
        int i12 = i11 + 1;
        bArr[i11] = (byte) (i10 >> 24);
        int i13 = i12 + 1;
        bArr[i12] = (byte) (i10 >> 16);
        int i14 = i13 + 1;
        bArr[i13] = (byte) (i10 >> 8);
        this.f29334q = i14 + 1;
        bArr[i14] = (byte) i10;
    }

    protected void l(int i10) {
        byte[] bArr = this.f29333p;
        int i11 = this.f29334q;
        int i12 = i11 + 1;
        bArr[i11] = (byte) (i10 >> 8);
        this.f29334q = i12 + 1;
        bArr[i12] = (byte) i10;
    }

    protected void m(String str) {
        byte[] c10 = h1.c(str, "Cp1252");
        System.arraycopy(c10, 0, this.f29333p, this.f29334q, c10.length);
        this.f29334q += c10.length;
    }
}
