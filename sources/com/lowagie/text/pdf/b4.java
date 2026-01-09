package com.lowagie.text.pdf;

import com.facebook.spectrum.image.ImageSize;
import com.ironsource.b9;
import com.lowagie.text.DocumentException;
import com.lowagie.text.pdf.c;
import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import com.microsoft.identity.common.java.platform.AbstractDevicePopManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import org.opencv.android.LoaderCallbackInterface;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TrueTypeFontUnicode.java */
/* loaded from: classes4.dex */
public class b4 extends z3 implements Comparator {

    /* renamed from: a0  reason: collision with root package name */
    private static final byte[] f29352a0 = {Byte.MIN_VALUE, 64, 32, 16, 8, 4, 2, 1};
    boolean Y;
    Map<Integer, Integer> Z;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b4(String str, String str2, boolean z10, byte[] bArr, boolean z11) {
        this.Y = false;
        String n10 = c.n(str);
        String Z = z3.Z(n10);
        if (n10.length() < str.length()) {
            this.F = str.substring(n10.length());
        }
        this.f29365g = str2;
        this.f29366h = z10;
        this.f30143z = Z;
        this.E = "";
        if (Z.length() < n10.length()) {
            this.E = n10.substring(Z.length() + 1);
        }
        this.f29360b = 3;
        if ((this.f30143z.toLowerCase().endsWith(".ttf") || this.f30143z.toLowerCase().endsWith(".otf") || this.f30143z.toLowerCase().endsWith(".ttc")) && ((str2.equals("Identity-H") || str2.equals("Identity-V")) && z10)) {
            a0(bArr, z11);
            if (this.I.f30164d != 2) {
                if ((this.M == null && !this.f29368j) || (this.L == null && this.f29368j)) {
                    this.f29370l = true;
                }
                if (this.f29368j) {
                    this.f29368j = false;
                    String str3 = this.f29365g;
                    this.f29365g = "";
                    d();
                    this.f29365g = str3;
                    this.f29368j = true;
                }
                this.Y = str2.endsWith("V");
                return;
            }
            throw new DocumentException(p003if.a.c("1.cannot.be.embedded.due.to.licensing.restrictions", this.f30143z + this.F));
        }
        throw new DocumentException(p003if.a.d("1.2.is.not.a.ttf.font.file", this.f30143z, this.F));
    }

    private int[][] m0(int[][] iArr) {
        if (iArr.length == 0) {
            return iArr;
        }
        ArrayList arrayList = new ArrayList(iArr.length);
        for (int[] iArr2 : iArr) {
            if (iArr2.length >= 3) {
                arrayList.add(iArr2);
            }
        }
        if (arrayList.size() == iArr.length) {
            return iArr;
        }
        return (int[][]) arrayList.toArray(new int[0]);
    }

    private d1 n0(u1 u1Var, String str, int[][] iArr) {
        d1 d1Var = new d1(a2.f29050e5);
        if (this.A) {
            d1Var.D(a2.Xa, a2.O0);
            d1Var.D(a2.V, new a2(str + this.P + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + this.f29365g));
        } else {
            d1Var.D(a2.Xa, a2.P0);
            d1Var.D(a2.V, new a2(str + this.P));
        }
        d1Var.D(a2.f29076g5, u1Var);
        if (!this.A) {
            d1Var.D(a2.H1, a2.f29077g6);
        }
        d1 d1Var2 = new d1();
        d1Var2.D(a2.F9, new i3("Adobe"));
        d1Var2.D(a2.f29212r8, new i3(AbstractDevicePopManager.CertificateProperties.ORGANIZATION_UNIT));
        d1Var2.D(a2.Ya, new d2(0));
        d1Var.D(a2.R0, d1Var2);
        if (!this.Y) {
            d1Var.D(a2.f29049e4, new d2(1000));
            StringBuilder sb2 = new StringBuilder(b9.i.f23666d);
            int i10 = -10;
            boolean z10 = true;
            for (int[] iArr2 : iArr) {
                if (iArr2[1] != 1000) {
                    int i11 = iArr2[0];
                    if (i11 == i10 + 1) {
                        sb2.append(' ');
                        sb2.append(iArr2[1]);
                    } else {
                        if (!z10) {
                            sb2.append(']');
                        }
                        sb2.append(i11);
                        sb2.append('[');
                        sb2.append(iArr2[1]);
                        z10 = false;
                    }
                    i10 = i11;
                }
            }
            if (sb2.length() > 1) {
                sb2.append("]]");
                d1Var.D(a2.Dc, new y1(sb2.toString()));
            }
        }
        return d1Var;
    }

    private d1 o0(u1 u1Var, String str, u1 u1Var2) {
        d1 d1Var = new d1(a2.f29050e5);
        d1Var.D(a2.Xa, a2.Ub);
        if (this.A) {
            a2 a2Var = a2.V;
            d1Var.D(a2Var, new a2(str + this.P + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + this.f29365g));
        } else {
            a2 a2Var2 = a2.V;
            d1Var.D(a2Var2, new a2(str + this.P));
        }
        d1Var.D(a2.f29184p4, new a2(this.f29365g));
        d1Var.D(a2.C3, new p0(u1Var));
        if (u1Var2 != null) {
            d1Var.D(a2.Cb, u1Var2);
        }
        return d1Var;
    }

    private h3 p0(int[][] iArr) {
        int[][] m02 = m0(iArr);
        if (m02.length == 0) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder("/CIDInit /ProcSet findresource begin\n12 dict begin\nbegincmap\n/CIDSystemInfo\n<< /Registry (TTX+0)\n/Ordering (T42UV)\n/Supplement 0\n>> def\n/CMapName /TTX+0 def\n/CMapType 2 def\n1 begincodespacerange\n<0000><FFFF>\nendcodespacerange\n");
        int i10 = 0;
        for (int i11 = 0; i11 < m02.length; i11++) {
            if (i10 == 0) {
                if (i11 != 0) {
                    sb2.append("endbfrange\n");
                }
                i10 = Math.min(100, m02.length - i11);
                sb2.append(i10);
                sb2.append(" beginbfrange\n");
            }
            i10--;
            int[] iArr2 = m02[i11];
            String q02 = q0(iArr2[0]);
            sb2.append(q02);
            sb2.append(q02);
            sb2.append(q0(iArr2[2]));
            sb2.append('\n');
        }
        sb2.append("endbfrange\nendcmap\nCMapName currentdict /CMap defineresource pop\nend end\n");
        h3 h3Var = new h3(h1.c(sb2.toString(), null));
        h3Var.I(this.f29367i);
        return h3Var;
    }

    static String q0(int i10) {
        if (i10 < 65536) {
            return "<" + r0(i10) + ">";
        }
        int i11 = i10 - ImageSize.MAX_IMAGE_SIDE_DIMENSION;
        return "[<" + r0((i11 / 1024) + 55296) + r0((i11 % 1024) + 56320) + ">]";
    }

    private static String r0(int i10) {
        String str;
        return ("0000" + Integer.toHexString(i10)).substring(str.length() - 4);
    }

    @Override // com.lowagie.text.pdf.c
    public int E(int i10) {
        if (this.Y) {
            return 1000;
        }
        if (this.f29368j) {
            int i11 = 65280 & i10;
            if (i11 != 0 && i11 != 61440) {
                return 0;
            }
            return y(i10 & LoaderCallbackInterface.INIT_FAILED, null);
        }
        return y(i10, this.f29365g);
    }

    @Override // com.lowagie.text.pdf.c
    public int F(String str) {
        int i10;
        if (this.Y) {
            return str.length() * 1000;
        }
        int i11 = 0;
        if (this.f29368j) {
            char[] charArray = str.toCharArray();
            int length = charArray.length;
            int length2 = charArray.length;
            i10 = 0;
            while (i11 < length2) {
                char c10 = charArray[i11];
                int i12 = 65280 & c10;
                if (i12 == 0 || i12 == 61440) {
                    i10 += y(c10 & 255, null);
                }
                i11++;
            }
        } else {
            int length3 = str.length();
            i10 = 0;
            while (i11 < length3) {
                if (com.lowagie.text.n0.g(str, i11)) {
                    i10 += y(com.lowagie.text.n0.c(str, i11), this.f29365g);
                    i11++;
                } else {
                    i10 += y(str.charAt(i11), this.f29365g);
                }
                i11++;
            }
        }
        return i10;
    }

    @Override // com.lowagie.text.pdf.z3, com.lowagie.text.pdf.c
    void M(q3 q3Var, u1 u1Var, Object[] objArr) {
        h3 h3Var;
        u1 a10;
        byte[] h10;
        u1 a11;
        String str;
        HashMap hashMap = (HashMap) objArr[0];
        N(hashMap, true, this.f29371m);
        int[][] iArr = (int[][]) hashMap.values().toArray(new int[0]);
        Arrays.sort(iArr, this);
        u1 u1Var2 = null;
        if (q3Var.b0() != 3 && q3Var.b0() != 4) {
            a10 = null;
        } else {
            if (iArr.length == 0) {
                h3Var = new h3(new byte[]{Byte.MIN_VALUE});
            } else {
                byte[] bArr = new byte[(iArr[iArr.length - 1][0] / 8) + 1];
                for (int[] iArr2 : iArr) {
                    int i10 = iArr2[0];
                    int i11 = i10 / 8;
                    bArr[i11] = (byte) (f29352a0[i10 % 8] | bArr[i11]);
                }
                h3 h3Var2 = new h3(bArr);
                h3Var2.I(this.f29367i);
                h3Var = h3Var2;
            }
            a10 = q3Var.B(h3Var).a();
        }
        if (this.A) {
            byte[] d02 = d0();
            if (this.f29371m || this.f29359a != null) {
                g gVar = new g(new t3(d02), hashMap);
                d02 = gVar.M(gVar.g()[0]);
            }
            a11 = q3Var.B(new c.a(d02, "CIDFontType0C", this.f29367i)).a();
        } else {
            if (!this.f29371m && this.D == 0) {
                h10 = V();
            } else {
                h10 = new a4(this.f30143z, new t3(this.f30142y), hashMap, this.D, false, false).h();
            }
            a11 = q3Var.B(new c.a(h10, new int[]{h10.length}, this.f29367i)).a();
        }
        if (this.f29371m) {
            str = i();
        } else {
            str = "";
        }
        u1 a12 = q3Var.B(n0(q3Var.B(U(a11, str, a10)).a(), str, iArr)).a();
        h3 p02 = p0(iArr);
        if (p02 != null) {
            u1Var2 = q3Var.B(p02).a();
        }
        q3Var.E(o0(a12, str, u1Var2), u1Var);
    }

    @Override // com.lowagie.text.pdf.z3
    public int[] X(int i10) {
        HashMap<Integer, int[]> hashMap;
        HashMap<Integer, int[]> hashMap2 = this.N;
        if (hashMap2 != null) {
            return hashMap2.get(Integer.valueOf(i10));
        }
        boolean z10 = this.f29368j;
        if (z10) {
            hashMap = this.L;
        } else {
            hashMap = this.M;
        }
        if (hashMap == null) {
            return null;
        }
        if (z10) {
            int i11 = i10 & (-256);
            if (i11 != 0 && i11 != 61440) {
                return null;
            }
            return hashMap.get(Integer.valueOf(i10 & LoaderCallbackInterface.INIT_FAILED));
        }
        return hashMap.get(Integer.valueOf(i10));
    }

    @Override // com.lowagie.text.pdf.c
    public boolean a(int i10) {
        if (X(i10) != null) {
            return true;
        }
        return false;
    }

    @Override // com.lowagie.text.pdf.c
    byte[] b(int i10) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.lowagie.text.pdf.c
    public byte[] c(String str) {
        return null;
    }

    @Override // com.lowagie.text.pdf.z3
    void c0() {
        super.c0();
        HashMap<Integer, int[]> hashMap = this.N;
        if (hashMap == null && (hashMap = this.M) == null) {
            hashMap = null;
        }
        if (hashMap != null) {
            this.Z = new HashMap();
            for (Map.Entry<Integer, int[]> entry : hashMap.entrySet()) {
                this.Z.put(Integer.valueOf(entry.getValue()[0]), entry.getKey());
            }
        }
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return Integer.compare(((int[]) obj)[0], ((int[]) obj2)[0]);
    }

    @Override // com.lowagie.text.pdf.c
    public int[] o(int i10) {
        int[] X;
        if (this.K == null || (X = X(i10)) == null) {
            return null;
        }
        return this.K[X[0]];
    }
}
