package org.bouncycastle.util.encoders;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.IOException;
import java.io.OutputStream;
/* loaded from: classes5.dex */
public class c implements po.b {

    /* renamed from: a  reason: collision with root package name */
    protected final byte[] f49921a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};

    /* renamed from: b  reason: collision with root package name */
    protected final byte[] f49922b = new byte[128];

    public c() {
        f();
    }

    private static boolean e(char c10) {
        if (c10 != '\n' && c10 != '\r' && c10 != '\t' && c10 != ' ') {
            return false;
        }
        return true;
    }

    @Override // po.b
    public int a(String str, OutputStream outputStream) {
        byte[] bArr = new byte[36];
        int length = str.length();
        while (length > 0 && e(str.charAt(length - 1))) {
            length--;
        }
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        while (i10 < length) {
            while (i10 < length && e(str.charAt(i10))) {
                i10++;
            }
            int i13 = i10 + 1;
            byte b10 = this.f49922b[str.charAt(i10)];
            while (i13 < length && e(str.charAt(i13))) {
                i13++;
            }
            int i14 = i13 + 1;
            byte b11 = this.f49922b[str.charAt(i13)];
            if ((b10 | b11) >= 0) {
                int i15 = i11 + 1;
                bArr[i11] = (byte) ((b10 << 4) | b11);
                if (i15 == 36) {
                    outputStream.write(bArr);
                    i11 = 0;
                } else {
                    i11 = i15;
                }
                i12++;
                i10 = i14;
            } else {
                throw new IOException("invalid characters encountered in Hex string");
            }
        }
        if (i11 > 0) {
            outputStream.write(bArr, 0, i11);
        }
        return i12;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public byte[] b(String str, int i10, int i11) {
        if (str != null) {
            if (i10 >= 0 && i11 >= 0 && i10 <= str.length() - i11) {
                if ((i11 & 1) == 0) {
                    int i12 = i11 >>> 1;
                    byte[] bArr = new byte[i12];
                    int i13 = 0;
                    while (i13 < i12) {
                        int i14 = i10 + 1;
                        int i15 = i14 + 1;
                        int i16 = (this.f49922b[str.charAt(i10)] << 4) | this.f49922b[str.charAt(i14)];
                        if (i16 >= 0) {
                            bArr[i13] = (byte) i16;
                            i13++;
                            i10 = i15;
                        } else {
                            throw new IOException("invalid characters encountered in Hex string");
                        }
                    }
                    return bArr;
                }
                throw new IOException("a hexadecimal encoding must have an even number of characters");
            }
            throw new IndexOutOfBoundsException("invalid offset and/or length specified");
        }
        throw new NullPointerException("'str' cannot be null");
    }

    public int c(byte[] bArr, int i10, int i11, OutputStream outputStream) {
        if (i11 < 0) {
            return 0;
        }
        byte[] bArr2 = new byte[72];
        int i12 = i11;
        while (i12 > 0) {
            int min = Math.min(36, i12);
            outputStream.write(bArr2, 0, d(bArr, i10, min, bArr2, 0));
            i10 += min;
            i12 -= min;
        }
        return i11 * 2;
    }

    public int d(byte[] bArr, int i10, int i11, byte[] bArr2, int i12) {
        int i13 = i11 + i10;
        int i14 = i12;
        while (i10 < i13) {
            int i15 = i10 + 1;
            int i16 = bArr[i10] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            int i17 = i14 + 1;
            byte[] bArr3 = this.f49921a;
            bArr2[i14] = bArr3[i16 >>> 4];
            i14 = i17 + 1;
            bArr2[i17] = bArr3[i16 & 15];
            i10 = i15;
        }
        return i14 - i12;
    }

    protected void f() {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f49922b;
            if (i11 >= bArr.length) {
                break;
            }
            bArr[i11] = -1;
            i11++;
        }
        while (true) {
            byte[] bArr2 = this.f49921a;
            if (i10 < bArr2.length) {
                this.f49922b[bArr2[i10]] = (byte) i10;
                i10++;
            } else {
                byte[] bArr3 = this.f49922b;
                bArr3[65] = bArr3[97];
                bArr3[66] = bArr3[98];
                bArr3[67] = bArr3[99];
                bArr3[68] = bArr3[100];
                bArr3[69] = bArr3[101];
                bArr3[70] = bArr3[102];
                return;
            }
        }
    }
}
