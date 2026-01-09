package com.lowagie.text.pdf;

import com.ironsource.cc;
import com.lowagie.text.pdf.f;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: CFFFontSubset.java */
/* loaded from: classes4.dex */
public class g extends f {
    static final String[] H = {"RESERVED_0", "hstem", "RESERVED_2", "vstem", "vmoveto", "rlineto", "hlineto", "vlineto", "rrcurveto", "RESERVED_9", "callsubr", "return", "escape", "RESERVED_13", "endchar", "RESERVED_15", "RESERVED_16", "RESERVED_17", "hstemhm", "hintmask", "cntrmask", "rmoveto", "hmoveto", "vstemhm", "rcurveline", "rlinecurve", "vvcurveto", "hhcurveto", "shortint", "callgsubr", "vhcurveto", "hvcurveto"};
    static final String[] I = {"RESERVED_0", "RESERVED_1", "RESERVED_2", "and", "or", "not", "RESERVED_6", "RESERVED_7", "RESERVED_8", "abs", "add", "sub", "div", "RESERVED_13", "neg", "eq", "RESERVED_16", "RESERVED_17", "drop", "RESERVED_19", "put", "get", "ifelse", "random", "mul", "RESERVED_25", "sqrt", "dup", "exch", "index", "roll", "RESERVED_31", "RESERVED_32", "RESERVED_33", "hflex", "flex", "hflex1", "flex1", "RESERVED_REST"};
    byte[][] A;
    byte[] B;
    byte[] C;
    byte[] D;
    int E;
    LinkedList<f.g> F;
    int G;

    /* renamed from: r  reason: collision with root package name */
    HashMap<Integer, int[]> f29578r;

    /* renamed from: s  reason: collision with root package name */
    ArrayList<Integer> f29579s;

    /* renamed from: t  reason: collision with root package name */
    HashMap<Integer, Object> f29580t;

    /* renamed from: u  reason: collision with root package name */
    HashMap<Integer, int[]>[] f29581u;

    /* renamed from: v  reason: collision with root package name */
    ArrayList<Integer>[] f29582v;

    /* renamed from: w  reason: collision with root package name */
    HashMap<Integer, int[]> f29583w;

    /* renamed from: x  reason: collision with root package name */
    ArrayList<Integer> f29584x;

    /* renamed from: y  reason: collision with root package name */
    HashMap<Integer, int[]> f29585y;

    /* renamed from: z  reason: collision with root package name */
    ArrayList<Integer> f29586z;

    public g(t3 t3Var, HashMap<Integer, int[]> hashMap) {
        super(t3Var);
        this.f29580t = new HashMap<>();
        this.f29583w = new HashMap<>();
        this.f29584x = new ArrayList<>();
        this.f29585y = new HashMap<>();
        this.f29586z = new ArrayList<>();
        int i10 = 0;
        this.E = 0;
        this.G = 0;
        this.f29578r = hashMap;
        this.f29579s = new ArrayList<>(hashMap.keySet());
        while (true) {
            f.c[] cVarArr = this.f29522o;
            if (i10 < cVarArr.length) {
                l(cVarArr[i10].f29532g);
                this.f29522o[i10].f29539n = a();
                l(this.f29516i);
                this.f29522o[i10].f29540o = a() + f.f29507q.length;
                f.c cVar = this.f29522o[i10];
                cVar.f29542q = e(cVar.f29532g);
                if (this.f29522o[i10].f29536k >= 0) {
                    W(i10);
                    n(i10);
                }
                if (this.f29522o[i10].f29528c) {
                    Q(i10);
                }
                f.c cVar2 = this.f29522o[i10];
                cVar2.f29541p = A(cVar2.f29534i, cVar2.f29539n);
                i10++;
            } else {
                return;
            }
        }
    }

    int A(int i10, int i11) {
        int B;
        l(i10);
        char b10 = b();
        if (b10 != 0) {
            if (b10 != 1) {
                if (b10 != 2) {
                    return 0;
                }
                B = B(i11, 2) * 4;
            } else {
                B = B(i11, 1) * 3;
            }
            return B + 1;
        }
        return (i11 * 2) + 1;
    }

    int B(int i10, int i11) {
        char a10;
        int i12 = 0;
        int i13 = 1;
        while (i13 < i10) {
            i12++;
            a();
            if (i11 == 1) {
                a10 = b();
            } else {
                a10 = a();
            }
            i13 += a10 + 1;
        }
        return i12;
    }

    protected void C(f.i iVar, int i10) {
        this.F.addLast(new f.h(iVar));
        this.F.addLast(new f.p((char) 2));
        this.F.addLast(new f.m((char) 1));
        this.F.addLast(new f.m((char) (i10 - 1)));
    }

    protected void D(f.i iVar, f.i iVar2, int i10) {
        this.F.addLast(new f.h(iVar));
        q(1, 1, 1);
        f.C0429f c0429f = new f.C0429f(1);
        this.F.addLast(c0429f);
        f.d dVar = new f.d();
        this.F.addLast(dVar);
        f.c cVar = this.f29522o[i10];
        int i11 = cVar.f29530e;
        int y10 = y(cVar.f29529d, i11);
        if (y10 != 0) {
            i11 += 5 - y10;
        }
        this.F.addLast(new f.a(i11));
        this.F.addLast(iVar2);
        this.F.addLast(new f.p((char) 18));
        this.F.addLast(new f.e(c0429f, dVar));
    }

    protected void E(f.i iVar, int i10) {
        this.F.addLast(new f.h(iVar));
        this.F.addLast(new f.p((char) 3));
        this.F.addLast(new f.m((char) 1));
        this.F.addLast(new f.m((char) 0));
        this.F.addLast(new f.p((char) 0));
        this.F.addLast(new f.m((char) i10));
    }

    protected void F(f.i iVar, f.i iVar2, f.i iVar3, f.i iVar4) {
        this.F.addLast(iVar);
        this.F.addLast(new f.p('\f'));
        this.F.addLast(new f.p('$'));
        this.F.addLast(iVar2);
        this.F.addLast(new f.p('\f'));
        this.F.addLast(new f.p('%'));
        this.F.addLast(iVar3);
        this.F.addLast(new f.p((char) 15));
        this.F.addLast(iVar4);
        this.F.addLast(new f.p((char) 17));
    }

    protected void G(int i10) {
        int i11;
        String str = this.f29522o[i10].f29526a + "-OneRange";
        if (str.length() > 127) {
            str = str.substring(0, 127);
        }
        String str2 = "AdobeIdentity" + str;
        int[] iArr = this.f29520m;
        int i12 = iArr[iArr.length - 1];
        int i13 = iArr[0];
        int i14 = i12 - i13;
        int i15 = i13 - 1;
        if (str2.length() + i14 <= 255) {
            i11 = 1;
        } else if (str2.length() + i14 <= 65535) {
            i11 = 2;
        } else if (str2.length() + i14 <= 16777215) {
            i11 = 3;
        } else {
            i11 = 4;
        }
        this.F.addLast(new f.m((char) ((this.f29520m.length - 1) + 3)));
        this.F.addLast(new f.p((char) i11));
        for (int i16 : this.f29520m) {
            this.F.addLast(new f.C0429f(i11, i16 - i15));
        }
        int[] iArr2 = this.f29520m;
        int i17 = (iArr2[iArr2.length - 1] - i15) + 5;
        this.F.addLast(new f.C0429f(i11, i17));
        int i18 = i17 + 8;
        this.F.addLast(new f.C0429f(i11, i18));
        this.F.addLast(new f.C0429f(i11, i18 + str.length()));
        this.F.addLast(new f.j(this.f29512e, this.f29520m[0], i14));
        this.F.addLast(new f.k(str2));
    }

    void H(int i10, f.i iVar) {
        l(this.f29522o[i10].f29529d);
        while (true) {
            int i11 = i();
            f.c cVar = this.f29522o[i10];
            if (i11 < cVar.f29529d + cVar.f29530e) {
                int i12 = i();
                c();
                int i13 = i();
                if (Objects.equals(this.f29509b, "Subrs")) {
                    this.F.addLast(iVar);
                    this.F.addLast(new f.p((char) 19));
                } else {
                    this.F.addLast(new f.j(this.f29512e, i12, i13 - i12));
                }
            } else {
                return;
            }
        }
    }

    void I(int i10, f.d dVar, f.i iVar) {
        this.F.addLast(new f.l(iVar, dVar));
        byte[] bArr = this.B;
        if (bArr != null) {
            this.F.addLast(new f.j(new t3(bArr), 0, this.B.length));
        }
    }

    protected void J() {
        for (int i10 = 0; i10 < this.f29511d; i10++) {
            this.f29510c[i10] = null;
        }
        this.f29511d = 0;
    }

    protected void K() {
        int V = V();
        if (V < 2) {
            if (V == 1) {
                N();
                return;
            }
            int i10 = V * (-1);
            for (int i11 = 0; i11 < i10; i11++) {
                L();
            }
            return;
        }
        J();
    }

    protected void L() {
        int i10 = this.f29511d;
        if (i10 > 0) {
            this.f29510c[i10 - 1] = null;
            this.f29511d = i10 - 1;
        }
    }

    public byte[] M(String str) {
        try {
            this.f29512e.n();
            int i10 = 0;
            while (true) {
                f.c[] cVarArr = this.f29522o;
                if (i10 >= cVarArr.length || str.equals(cVarArr[i10].f29526a)) {
                    break;
                }
                i10++;
            }
            if (i10 == this.f29522o.length) {
                try {
                    this.f29512e.close();
                    return null;
                } catch (Exception unused) {
                    return null;
                }
            }
            int i11 = this.f29517j;
            if (i11 >= 0) {
                this.E = w(i11, i10);
            }
            r(i10);
            u(i10);
            return s(i10);
        } finally {
            try {
                this.f29512e.close();
            } catch (Exception unused2) {
            }
        }
    }

    protected void N() {
        this.f29511d++;
    }

    protected void O(int i10, int i11, int i12, int i13, Map<Integer, int[]> map, List<Integer> list, int[] iArr) {
        Object obj;
        J();
        this.G = 0;
        l(i10);
        while (i() < i11) {
            P();
            int i14 = i();
            int i15 = this.f29511d;
            if (i15 > 0) {
                obj = this.f29510c[i15 - 1];
            } else {
                obj = null;
            }
            if (obj == null) {
                obj = 0;
            }
            int i16 = this.f29511d;
            K();
            if (Objects.equals(this.f29509b, "callsubr")) {
                if (i16 > 0) {
                    int intValue = ((Integer) obj).intValue() + i13;
                    if (!map.containsKey(Integer.valueOf(intValue))) {
                        map.put(Integer.valueOf(intValue), null);
                        list.add(Integer.valueOf(intValue));
                    }
                    if (iArr != null) {
                        x(iArr[intValue], iArr[intValue + 1], i13, i12, iArr);
                    }
                    l(i14);
                }
            } else if (Objects.equals(this.f29509b, "callgsubr")) {
                if (i16 > 0) {
                    int intValue2 = ((Integer) obj).intValue() + i12;
                    if (!this.f29583w.containsKey(Integer.valueOf(intValue2))) {
                        this.f29583w.put(Integer.valueOf(intValue2), null);
                        this.f29584x.add(Integer.valueOf(intValue2));
                    }
                    int[] iArr2 = this.f29521n;
                    x(iArr2[intValue2], iArr2[intValue2 + 1], i13, i12, iArr);
                    l(i14);
                }
            } else if (Objects.equals(this.f29509b, "hstem") || Objects.equals(this.f29509b, "vstem") || Objects.equals(this.f29509b, "hstemhm") || Objects.equals(this.f29509b, "vstemhm")) {
                this.G += i16 / 2;
            } else if (Objects.equals(this.f29509b, "hintmask") || Objects.equals(this.f29509b, "cntrmask")) {
                int i17 = this.G;
                int i18 = i17 / 8;
                if (i17 % 8 != 0 || i18 == 0) {
                    i18++;
                }
                for (int i19 = 0; i19 < i18; i19++) {
                    b();
                }
            }
        }
    }

    protected void P() {
        this.f29509b = null;
        boolean z10 = false;
        while (!z10) {
            char b10 = b();
            if (b10 == 28) {
                this.f29510c[this.f29511d] = Integer.valueOf((b() << '\b') | b());
                this.f29511d++;
            } else if (b10 >= ' ' && b10 <= 246) {
                this.f29510c[this.f29511d] = Integer.valueOf(b10 - 139);
                this.f29511d++;
            } else if (b10 >= 247 && b10 <= 250) {
                this.f29510c[this.f29511d] = Integer.valueOf(((b10 - 247) * 256) + b() + 108);
                this.f29511d++;
            } else if (b10 >= 251 && b10 <= 254) {
                this.f29510c[this.f29511d] = Integer.valueOf((((-(b10 - 251)) * 256) - b()) - 108);
                this.f29511d++;
            } else if (b10 == 255) {
                this.f29510c[this.f29511d] = Integer.valueOf((b() << 24) | (b() << 16) | (b() << '\b') | b());
                this.f29511d++;
            } else if (b10 <= 31) {
                if (b10 == '\f') {
                    int b11 = b();
                    String[] strArr = I;
                    if (b11 > strArr.length - 1) {
                        b11 = strArr.length - 1;
                    }
                    this.f29509b = strArr[b11];
                } else {
                    this.f29509b = H[b10];
                }
                z10 = true;
            }
        }
    }

    protected void Q(int i10) {
        l(this.f29522o[i10].f29535j);
        this.f29522o[i10].f29547v = a();
        this.f29522o[i10].f29548w = b();
        f.c cVar = this.f29522o[i10];
        int i11 = cVar.f29548w;
        if (i11 < 4) {
            cVar.f29548w = i11 + 1;
        }
        cVar.f29549x = e(cVar.f29535j);
    }

    void R(int i10) {
        f.c cVar = this.f29522o[i10];
        f.b[] bVarArr = new f.b[cVar.f29549x.length - 1];
        int[] iArr = cVar.f29537l;
        f.d[] dVarArr = new f.d[iArr.length];
        f.b[] bVarArr2 = new f.b[iArr.length];
        S(i10, bVarArr);
        T(i10, bVarArr, dVarArr, bVarArr2);
        U(i10, dVarArr, bVarArr2);
    }

    void S(int i10, f.i[] iVarArr) {
        f.c cVar = this.f29522o[i10];
        q(cVar.f29547v, cVar.f29548w, 1);
        f.C0429f[] c0429fArr = new f.C0429f[this.f29522o[i10].f29549x.length - 1];
        int i11 = 0;
        while (true) {
            f.c cVar2 = this.f29522o[i10];
            if (i11 >= cVar2.f29549x.length - 1) {
                break;
            }
            f.C0429f c0429f = new f.C0429f(cVar2.f29548w);
            c0429fArr[i11] = c0429f;
            this.F.addLast(c0429f);
            i11++;
        }
        f.d dVar = new f.d();
        this.F.addLast(dVar);
        for (int i12 = 0; i12 < this.f29522o[i10].f29549x.length - 1; i12++) {
            if (this.f29580t.containsKey(Integer.valueOf(i12))) {
                l(this.f29522o[i10].f29549x[i12]);
                while (i() < this.f29522o[i10].f29549x[i12 + 1]) {
                    int i13 = i();
                    c();
                    int i14 = i();
                    if (Objects.equals(this.f29509b, "Private")) {
                        int intValue = ((Integer) this.f29510c[0]).intValue();
                        f.c cVar3 = this.f29522o[i10];
                        int y10 = y(cVar3.f29537l[i12], cVar3.f29538m[i12]);
                        if (y10 != 0) {
                            intValue += 5 - y10;
                        }
                        this.F.addLast(new f.a(intValue));
                        f.b bVar = new f.b();
                        iVarArr[i12] = bVar;
                        this.F.addLast(bVar);
                        this.F.addLast(new f.p((char) 18));
                        l(i14);
                    } else {
                        this.F.addLast(new f.j(this.f29512e, i13, i14 - i13));
                    }
                }
            }
            this.F.addLast(new f.e(c0429fArr[i12], dVar));
        }
    }

    void T(int i10, f.i[] iVarArr, f.d[] dVarArr, f.i[] iVarArr2) {
        for (int i11 = 0; i11 < this.f29522o[i10].f29537l.length; i11++) {
            if (this.f29580t.containsKey(Integer.valueOf(i11))) {
                this.F.addLast(new f.h(iVarArr[i11]));
                f.d dVar = new f.d();
                dVarArr[i11] = dVar;
                this.F.addLast(dVar);
                l(this.f29522o[i10].f29537l[i11]);
                while (true) {
                    int i12 = i();
                    f.c cVar = this.f29522o[i10];
                    if (i12 < cVar.f29537l[i11] + cVar.f29538m[i11]) {
                        int i13 = i();
                        c();
                        int i14 = i();
                        if (Objects.equals(this.f29509b, "Subrs")) {
                            f.b bVar = new f.b();
                            iVarArr2[i11] = bVar;
                            this.F.addLast(bVar);
                            this.F.addLast(new f.p((char) 19));
                        } else {
                            this.F.addLast(new f.j(this.f29512e, i13, i14 - i13));
                        }
                    }
                }
            }
        }
    }

    void U(int i10, f.d[] dVarArr, f.i[] iVarArr) {
        int i11 = 0;
        while (true) {
            f.c cVar = this.f29522o[i10];
            if (i11 < cVar.f29538m.length) {
                f.i iVar = iVarArr[i11];
                if (iVar != null && cVar.f29550y[i11] >= 0) {
                    this.F.addLast(new f.l(iVar, dVarArr[i11]));
                    this.F.addLast(new f.j(new t3(this.A[i11]), 0, this.A[i11].length));
                }
                i11++;
            } else {
                return;
            }
        }
    }

    protected int V() {
        if (Objects.equals(this.f29509b, "ifelse")) {
            return -3;
        }
        if (!Objects.equals(this.f29509b, "roll") && !Objects.equals(this.f29509b, "put")) {
            if (!Objects.equals(this.f29509b, "callsubr") && !Objects.equals(this.f29509b, "callgsubr") && !Objects.equals(this.f29509b, "add") && !Objects.equals(this.f29509b, "sub") && !Objects.equals(this.f29509b, "div") && !Objects.equals(this.f29509b, "mul") && !Objects.equals(this.f29509b, "drop") && !Objects.equals(this.f29509b, "and") && !Objects.equals(this.f29509b, "or") && !Objects.equals(this.f29509b, "eq")) {
                if (!Objects.equals(this.f29509b, "abs") && !Objects.equals(this.f29509b, "neg") && !Objects.equals(this.f29509b, "sqrt") && !Objects.equals(this.f29509b, "exch") && !Objects.equals(this.f29509b, "index") && !Objects.equals(this.f29509b, "get") && !Objects.equals(this.f29509b, "not") && !Objects.equals(this.f29509b, "return")) {
                    if (!Objects.equals(this.f29509b, "random") && !Objects.equals(this.f29509b, "dup")) {
                        return 2;
                    }
                    return 1;
                }
                return 0;
            }
            return -1;
        }
        return -2;
    }

    protected void W(int i10) {
        f.c cVar = this.f29522o[i10];
        int i11 = cVar.f29539n;
        int[] iArr = new int[i11];
        l(cVar.f29536k);
        this.f29522o[i10].f29545t = b();
        int i12 = this.f29522o[i10].f29545t;
        if (i12 != 0) {
            if (i12 == 3) {
                char a10 = a();
                char a11 = a();
                int i13 = 0;
                int i14 = 0;
                while (i13 < a10) {
                    char b10 = b();
                    char a12 = a();
                    int i15 = a12 - a11;
                    for (int i16 = 0; i16 < i15; i16++) {
                        iArr[i14] = b10;
                        i14++;
                    }
                    i13++;
                    a11 = a12;
                }
                this.f29522o[i10].f29544s = (a10 * 3) + 3 + 2;
            }
        } else {
            for (int i17 = 0; i17 < i11; i17++) {
                iArr[i17] = b();
            }
            f.c cVar2 = this.f29522o[i10];
            cVar2.f29544s = cVar2.f29539n + 1;
        }
        this.f29522o[i10].f29543r = iArr;
    }

    protected byte[] m(int[] iArr, byte[] bArr) {
        byte b10;
        char length = (char) (iArr.length - 1);
        int i10 = iArr[iArr.length - 1];
        if (i10 <= 255) {
            b10 = 1;
        } else if (i10 <= 65535) {
            b10 = 2;
        } else if (i10 <= 16777215) {
            b10 = 3;
        } else {
            b10 = 4;
        }
        byte[] bArr2 = new byte[((length + 1) * b10) + 3 + bArr.length];
        int i11 = 0;
        bArr2[0] = (byte) ((length >>> '\b') & LoaderCallbackInterface.INIT_FAILED);
        bArr2[1] = (byte) ((length >>> 0) & LoaderCallbackInterface.INIT_FAILED);
        bArr2[2] = b10;
        int i12 = 3;
        for (int i13 : iArr) {
            int i14 = (i13 - iArr[0]) + 1;
            if (b10 != 1) {
                if (b10 != 2) {
                    if (b10 != 3) {
                        if (b10 == 4) {
                            bArr2[i12] = (byte) ((i14 >>> 24) & LoaderCallbackInterface.INIT_FAILED);
                            i12++;
                        }
                    }
                    bArr2[i12] = (byte) ((i14 >>> 16) & LoaderCallbackInterface.INIT_FAILED);
                    i12++;
                }
                bArr2[i12] = (byte) ((i14 >>> 8) & LoaderCallbackInterface.INIT_FAILED);
                i12++;
            }
            bArr2[i12] = (byte) (i14 & LoaderCallbackInterface.INIT_FAILED);
            i12++;
        }
        int length2 = bArr.length;
        while (i11 < length2) {
            bArr2[i12] = bArr[i11];
            i11++;
            i12++;
        }
        return bArr2;
    }

    protected void n(int i10) {
        int[] iArr = this.f29522o[i10].f29543r;
        Iterator<Integer> it2 = this.f29579s.iterator();
        while (it2.hasNext()) {
            this.f29580t.put(Integer.valueOf(iArr[it2.next().intValue()]), null);
        }
    }

    protected void o(int i10, int i11) {
        f.c cVar;
        f.c cVar2 = this.f29522o[i10];
        cVar2.f29550y[i11] = -1;
        l(cVar2.f29537l[i11]);
        while (true) {
            int i12 = i();
            cVar = this.f29522o[i10];
            if (i12 >= cVar.f29537l[i11] + cVar.f29538m[i11]) {
                break;
            }
            c();
            if (Objects.equals(this.f29509b, "Subrs")) {
                this.f29522o[i10].f29550y[i11] = ((Integer) this.f29510c[0]).intValue() + this.f29522o[i10].f29537l[i11];
            }
        }
        int i13 = cVar.f29550y[i11];
        if (i13 >= 0) {
            cVar.f29551z[i11] = e(i13);
        }
    }

    protected void p(int i10) {
        int i11;
        int i12;
        int i13 = this.f29522o[i10].f29531f;
        if (i13 >= 0) {
            i11 = w(i13, i10);
            i12 = this.f29586z.size();
        } else {
            i11 = 0;
            i12 = 0;
        }
        for (int i14 = 0; i14 < this.f29584x.size(); i14++) {
            int intValue = this.f29584x.get(i14).intValue();
            int[] iArr = this.f29521n;
            if (intValue < iArr.length - 1 && intValue >= 0) {
                int i15 = iArr[intValue];
                int i16 = iArr[intValue + 1];
                f.c cVar = this.f29522o[i10];
                if (cVar.f29528c) {
                    O(i15, i16, this.E, 0, this.f29583w, this.f29584x, null);
                } else {
                    O(i15, i16, this.E, i11, this.f29585y, this.f29586z, cVar.A);
                    if (i12 < this.f29586z.size()) {
                        while (i12 < this.f29586z.size()) {
                            int intValue2 = this.f29586z.get(i12).intValue();
                            int[] iArr2 = this.f29522o[i10].A;
                            if (intValue2 < iArr2.length - 1 && intValue2 >= 0) {
                                O(iArr2[intValue2], iArr2[intValue2 + 1], this.E, i11, this.f29585y, this.f29586z, iArr2);
                            }
                            i12++;
                        }
                        i12 = this.f29586z.size();
                    }
                }
            }
        }
    }

    protected void q(int i10, int i11, int i12) {
        this.F.addLast(new f.m((char) i10));
        this.F.addLast(new f.p((char) i11));
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 == 4) {
                        this.F.addLast(new f.o((char) i12));
                        return;
                    }
                    return;
                }
                this.F.addLast(new f.n((char) i12));
                return;
            }
            this.F.addLast(new f.m((char) i12));
            return;
        }
        this.F.addLast(new f.p((char) i12));
    }

    protected void r(int i10) {
        this.D = t(this.f29522o[i10].f29542q, this.f29578r, (byte) 14);
    }

    protected byte[] s(int i10) {
        boolean z10;
        this.F = new LinkedList<>();
        z();
        q(1, 1, 1);
        this.F.addLast(new f.p((char) (this.f29522o[i10].f29526a.length() + 1)));
        this.F.addLast(new f.k(this.f29522o[i10].f29526a));
        q(1, 2, 1);
        f.C0429f c0429f = new f.C0429f(2);
        this.F.addLast(c0429f);
        f.d dVar = new f.d();
        this.F.addLast(dVar);
        f.b bVar = new f.b();
        f.b bVar2 = new f.b();
        f.b bVar3 = new f.b();
        f.b bVar4 = new f.b();
        f.b bVar5 = new f.b();
        f.c cVar = this.f29522o[i10];
        if (!cVar.f29528c) {
            this.F.addLast(new f.a(cVar.f29540o));
            this.F.addLast(new f.a(this.f29522o[i10].f29540o + 1));
            this.F.addLast(new f.a(0));
            this.F.addLast(new f.p('\f'));
            this.F.addLast(new f.p((char) 30));
            this.F.addLast(new f.a(this.f29522o[i10].f29539n));
            this.F.addLast(new f.p('\f'));
            this.F.addLast(new f.p('\"'));
        }
        l(this.f29519l[i10]);
        while (i() < this.f29519l[i10 + 1]) {
            int i11 = i();
            c();
            int i12 = i();
            if (!Objects.equals(this.f29509b, "Encoding") && !Objects.equals(this.f29509b, "Private") && !Objects.equals(this.f29509b, "FDSelect") && !Objects.equals(this.f29509b, "FDArray") && !Objects.equals(this.f29509b, cc.M) && !Objects.equals(this.f29509b, "CharStrings")) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (!z10) {
                this.F.add(new f.j(this.f29512e, i11, i12 - i11));
            }
        }
        F(bVar3, bVar4, bVar, bVar2);
        this.F.addLast(new f.e(c0429f, dVar));
        if (this.f29522o[i10].f29528c) {
            this.F.addLast(d(this.f29516i));
        } else {
            G(i10);
        }
        this.F.addLast(new f.j(new t3(this.C), 0, this.C.length));
        f.c cVar2 = this.f29522o[i10];
        if (cVar2.f29528c) {
            this.F.addLast(new f.h(bVar4));
            f.c cVar3 = this.f29522o[i10];
            int i13 = cVar3.f29536k;
            if (i13 >= 0) {
                this.F.addLast(new f.j(this.f29512e, i13, cVar3.f29544s));
            } else {
                E(bVar4, cVar3.f29539n);
            }
            this.F.addLast(new f.h(bVar));
            LinkedList<f.g> linkedList = this.F;
            t3 t3Var = this.f29512e;
            f.c cVar4 = this.f29522o[i10];
            linkedList.addLast(new f.j(t3Var, cVar4.f29534i, cVar4.f29541p));
            if (this.f29522o[i10].f29535j >= 0) {
                this.F.addLast(new f.h(bVar3));
                R(i10);
            } else {
                D(bVar3, bVar5, i10);
            }
        } else {
            E(bVar4, cVar2.f29539n);
            C(bVar, this.f29522o[i10].f29539n);
            D(bVar3, bVar5, i10);
        }
        if (this.f29522o[i10].f29529d >= 0) {
            f.d dVar2 = new f.d();
            this.F.addLast(dVar2);
            this.F.addLast(new f.h(bVar5));
            f.b bVar6 = new f.b();
            H(i10, bVar6);
            I(i10, dVar2, bVar6);
        }
        this.F.addLast(new f.h(bVar2));
        this.F.addLast(new f.j(new t3(this.D), 0, this.D.length));
        int[] iArr = {0};
        Iterator<f.g> it2 = this.F.iterator();
        while (it2.hasNext()) {
            it2.next().b(iArr);
        }
        Iterator<f.g> it3 = this.F.iterator();
        while (it3.hasNext()) {
            it3.next().c();
        }
        byte[] bArr = new byte[iArr[0]];
        Iterator<f.g> it4 = this.F.iterator();
        while (it4.hasNext()) {
            it4.next().a(bArr);
        }
        return bArr;
    }

    protected byte[] t(int[] iArr, Map<Integer, int[]> map, byte b10) {
        int[] iArr2 = new int[iArr.length];
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < iArr.length; i13++) {
            iArr2[i13] = i11;
            if (map.containsKey(Integer.valueOf(i13))) {
                int i14 = i13 + 1;
                if (iArr.length > i14) {
                    i11 += iArr[i14] - iArr[i13];
                }
            } else {
                i12++;
            }
        }
        byte[] bArr = new byte[i11 + i12];
        int i15 = 0;
        while (i10 < iArr.length - 1) {
            int i16 = iArr2[i10];
            int i17 = i10 + 1;
            int i18 = iArr2[i17];
            int i19 = i16 + i15;
            iArr2[i10] = i19;
            if (i16 != i18) {
                this.f29512e.t(iArr[i10]);
                this.f29512e.readFully(bArr, i19, i18 - i16);
            } else {
                bArr[i19] = b10;
                i15++;
            }
            i10 = i17;
        }
        int length = iArr.length - 1;
        iArr2[length] = iArr2[length] + i15;
        return m(iArr2, bArr);
    }

    protected void u(int i10) {
        f.c cVar = this.f29522o[i10];
        if (cVar.f29528c) {
            this.f29581u = (HashMap[]) Array.newInstance(new HashMap().getClass(), this.f29522o[i10].f29537l.length);
            this.f29582v = (ArrayList[]) Array.newInstance(new ArrayList().getClass(), this.f29522o[i10].f29537l.length);
            f.c cVar2 = this.f29522o[i10];
            int[] iArr = cVar2.f29537l;
            this.A = new byte[iArr.length];
            cVar2.f29550y = new int[iArr.length];
            cVar2.f29551z = new int[iArr.length];
            for (Integer num : new ArrayList(this.f29580t.keySet())) {
                int intValue = num.intValue();
                this.f29581u[intValue] = new HashMap<>();
                this.f29582v[intValue] = new ArrayList<>();
                o(i10, intValue);
                f.c cVar3 = this.f29522o[i10];
                int i11 = cVar3.f29550y[intValue];
                if (i11 >= 0) {
                    v(i10, intValue, i11, cVar3.f29551z[intValue], this.f29581u[intValue], this.f29582v[intValue]);
                    this.A[intValue] = t(this.f29522o[i10].f29551z[intValue], this.f29581u[intValue], (byte) 11);
                }
            }
        } else {
            int i12 = cVar.f29531f;
            if (i12 >= 0) {
                cVar.A = e(i12);
                f.c cVar4 = this.f29522o[i10];
                v(i10, -1, cVar4.f29531f, cVar4.A, this.f29585y, this.f29586z);
            }
        }
        p(i10);
        f.c cVar5 = this.f29522o[i10];
        if (cVar5.f29531f >= 0) {
            this.B = t(cVar5.A, this.f29585y, (byte) 11);
        }
        this.C = t(this.f29521n, this.f29583w, (byte) 11);
    }

    protected void v(int i10, int i11, int i12, int[] iArr, Map<Integer, int[]> map, List<Integer> list) {
        int w10 = w(i12, i10);
        Iterator<Integer> it2 = this.f29579s.iterator();
        while (it2.hasNext()) {
            int intValue = it2.next().intValue();
            int[] iArr2 = this.f29522o[i10].f29542q;
            int i13 = iArr2[intValue];
            int i14 = iArr2[intValue + 1];
            if (i11 >= 0) {
                J();
                this.G = 0;
                if (this.f29522o[i10].f29543r[intValue] == i11) {
                    O(i13, i14, this.E, w10, map, list, iArr);
                }
            } else {
                O(i13, i14, this.E, w10, map, list, iArr);
            }
        }
        for (int i15 = 0; i15 < list.size(); i15++) {
            int intValue2 = list.get(i15).intValue();
            if (intValue2 < iArr.length - 1 && intValue2 >= 0) {
                O(iArr[intValue2], iArr[intValue2 + 1], this.E, w10, map, list, iArr);
            }
        }
    }

    protected int w(int i10, int i11) {
        l(i10);
        char a10 = a();
        if (this.f29522o[i11].f29546u == 1) {
            return 0;
        }
        if (a10 < 1240) {
            return 107;
        }
        if (a10 < 33900) {
            return 1131;
        }
        return 32768;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v11 */
    protected int x(int i10, int i11, int i12, int i13, int[] iArr) {
        Integer num;
        l(i10);
        while (i() < i11) {
            P();
            int i14 = i();
            int i15 = this.f29511d;
            if (i15 > 0) {
                num = this.f29510c[i15 - 1];
            } else {
                num = null;
            }
            K();
            if (Objects.equals(this.f29509b, "callsubr")) {
                if (i15 > 0) {
                    int intValue = num.intValue() + i12;
                    x(iArr[intValue], iArr[intValue + 1], i12, i13, iArr);
                    l(i14);
                }
            } else if (Objects.equals(this.f29509b, "callgsubr")) {
                if (i15 > 0) {
                    int intValue2 = num.intValue() + i13;
                    int[] iArr2 = this.f29521n;
                    x(iArr2[intValue2], iArr2[intValue2 + 1], i12, i13, iArr);
                    l(i14);
                }
            } else if (Objects.equals(this.f29509b, "hstem") || Objects.equals(this.f29509b, "vstem") || Objects.equals(this.f29509b, "hstemhm") || Objects.equals(this.f29509b, "vstemhm")) {
                this.G += i15 / 2;
            } else if (Objects.equals(this.f29509b, "hintmask") || Objects.equals(this.f29509b, "cntrmask")) {
                int i16 = this.G;
                int i17 = i16 / 8;
                if (i16 % 8 != 0 || i17 == 0) {
                    i17++;
                }
                for (int i18 = 0; i18 < i17; i18++) {
                    b();
                }
            }
        }
        return this.G;
    }

    int y(int i10, int i11) {
        l(i10);
        int i12 = 0;
        while (i() < i10 + i11) {
            int i13 = i();
            c();
            int i14 = i();
            if (Objects.equals(this.f29509b, "Subrs")) {
                i12 = (i14 - i13) - 1;
            }
        }
        return i12;
    }

    protected void z() {
        l(0);
        b();
        b();
        char b10 = b();
        b();
        this.f29508a = b10;
        this.F.addLast(new f.j(this.f29512e, 0, b10));
    }
}
