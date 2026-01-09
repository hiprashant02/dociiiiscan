package com.bytedance.sdk.component.tU.Ry.tU;

import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.b9;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Arrays;
/* loaded from: classes.dex */
public class LbE implements Serializable, Comparable<LbE> {
    static final char[] Ry = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final Charset tU = Charset.forName("UTF-8");
    public static final LbE zJ = Ry(new byte[0]);
    transient String KN;
    final byte[] LbE;
    transient int QlQ;

    /* JADX INFO: Access modifiers changed from: package-private */
    public LbE(byte[] bArr) {
        this.LbE = bArr;
    }

    public static LbE Ry(byte... bArr) {
        if (bArr != null) {
            return new LbE((byte[]) bArr.clone());
        }
        throw new IllegalArgumentException("data == null");
    }

    public byte[] LbE() {
        return (byte[]) this.LbE.clone();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof LbE) {
            LbE lbE = (LbE) obj;
            int zJ2 = lbE.zJ();
            byte[] bArr = this.LbE;
            if (zJ2 == bArr.length && lbE.Ry(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i10 = this.QlQ;
        if (i10 != 0) {
            return i10;
        }
        int hashCode = Arrays.hashCode(this.LbE);
        this.QlQ = hashCode;
        return hashCode;
    }

    public String tU() {
        byte[] bArr = this.LbE;
        char[] cArr = new char[bArr.length * 2];
        int i10 = 0;
        for (byte b10 : bArr) {
            int i11 = i10 + 1;
            char[] cArr2 = Ry;
            cArr[i10] = cArr2[(b10 >> 4) & 15];
            i10 = i11 + 1;
            cArr[i11] = cArr2[b10 & 15];
        }
        return new String(cArr);
    }

    public String toString() {
        if (this.LbE.length == 0) {
            return "[size=0]";
        }
        String Ry2 = Ry();
        int Ry3 = Ry(Ry2, 64);
        if (Ry3 == -1) {
            if (this.LbE.length <= 64) {
                return "[hex=" + tU() + b9.i.f23668e;
            }
            return "[size=" + this.LbE.length + " hex=" + Ry(0, 64).tU() + "…]";
        }
        String replace = Ry2.substring(0, Ry3).replace("\\", "\\\\").replace("\n", "\\n").replace("\r", "\\r");
        if (Ry3 < Ry2.length()) {
            return "[size=" + this.LbE.length + " text=" + replace + "…]";
        }
        return "[text=" + replace + b9.i.f23668e;
    }

    public int zJ() {
        return this.LbE.length;
    }

    public String Ry() {
        String str = this.KN;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.LbE, tU);
        this.KN = str2;
        return str2;
    }

    public LbE Ry(int i10, int i11) {
        if (i10 >= 0) {
            byte[] bArr = this.LbE;
            if (i11 > bArr.length) {
                throw new IllegalArgumentException("endIndex > length(" + this.LbE.length + ")");
            }
            int i12 = i11 - i10;
            if (i12 >= 0) {
                if (i10 == 0 && i11 == bArr.length) {
                    return this;
                }
                byte[] bArr2 = new byte[i12];
                System.arraycopy(bArr, i10, bArr2, 0, i12);
                return new LbE(bArr2);
            }
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        throw new IllegalArgumentException("beginIndex < 0");
    }

    public byte Ry(int i10) {
        return this.LbE[i10];
    }

    public boolean Ry(int i10, LbE lbE, int i11, int i12) {
        return lbE.Ry(i11, this.LbE, i10, i12);
    }

    public boolean Ry(int i10, byte[] bArr, int i11, int i12) {
        if (i10 >= 0) {
            byte[] bArr2 = this.LbE;
            return i10 <= bArr2.length - i12 && i11 >= 0 && i11 <= bArr.length - i12 && QM.Ry(bArr2, i10, bArr, i11, i12);
        }
        return false;
    }

    @Override // java.lang.Comparable
    /* renamed from: Ry */
    public int compareTo(LbE lbE) {
        int zJ2 = zJ();
        int zJ3 = lbE.zJ();
        int min = Math.min(zJ2, zJ3);
        for (int i10 = 0; i10 < min; i10++) {
            int Ry2 = Ry(i10) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            int Ry3 = lbE.Ry(i10) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            if (Ry2 != Ry3) {
                return Ry2 < Ry3 ? -1 : 1;
            }
        }
        if (zJ2 == zJ3) {
            return 0;
        }
        return zJ2 < zJ3 ? -1 : 1;
    }

    static int Ry(String str, int i10) {
        int length = str.length();
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            if (i12 == i10) {
                return i11;
            }
            int codePointAt = str.codePointAt(i11);
            if ((Character.isISOControl(codePointAt) && codePointAt != 10 && codePointAt != 13) || codePointAt == 65533) {
                return -1;
            }
            i12++;
            i11 += Character.charCount(codePointAt);
        }
        return str.length();
    }
}
