package po;

import java.io.IOException;
import java.io.OutputStream;
/* loaded from: classes5.dex */
public class a implements b {

    /* renamed from: a  reason: collision with root package name */
    protected final byte[] f50598a = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};

    /* renamed from: b  reason: collision with root package name */
    protected byte f50599b = 61;

    /* renamed from: c  reason: collision with root package name */
    protected final byte[] f50600c = new byte[128];

    public a() {
        d();
    }

    private int b(OutputStream outputStream, char c10, char c11, char c12, char c13) {
        byte b10 = this.f50599b;
        if (c12 == b10) {
            if (c13 == b10) {
                byte[] bArr = this.f50600c;
                byte b11 = bArr[c10];
                byte b12 = bArr[c11];
                if ((b11 | b12) >= 0) {
                    outputStream.write((b11 << 2) | (b12 >> 4));
                    return 1;
                }
                throw new IOException("invalid characters encountered at end of base64 data");
            }
            throw new IOException("invalid characters encountered at end of base64 data");
        } else if (c13 == b10) {
            byte[] bArr2 = this.f50600c;
            byte b13 = bArr2[c10];
            byte b14 = bArr2[c11];
            byte b15 = bArr2[c12];
            if ((b13 | b14 | b15) >= 0) {
                outputStream.write((b13 << 2) | (b14 >> 4));
                outputStream.write((b14 << 4) | (b15 >> 2));
                return 2;
            }
            throw new IOException("invalid characters encountered at end of base64 data");
        } else {
            byte[] bArr3 = this.f50600c;
            byte b16 = bArr3[c10];
            byte b17 = bArr3[c11];
            byte b18 = bArr3[c12];
            byte b19 = bArr3[c13];
            if ((b16 | b17 | b18 | b19) >= 0) {
                outputStream.write((b16 << 2) | (b17 >> 4));
                outputStream.write((b17 << 4) | (b18 >> 2));
                outputStream.write((b18 << 6) | b19);
                return 3;
            }
            throw new IOException("invalid characters encountered at end of base64 data");
        }
    }

    private boolean c(char c10) {
        if (c10 != '\n' && c10 != '\r' && c10 != '\t' && c10 != ' ') {
            return false;
        }
        return true;
    }

    private int e(String str, int i10, int i11) {
        while (i10 < i11 && c(str.charAt(i10))) {
            i10++;
        }
        return i10;
    }

    @Override // po.b
    public int a(String str, OutputStream outputStream) {
        byte[] bArr = new byte[54];
        int length = str.length();
        while (length > 0 && c(str.charAt(length - 1))) {
            length--;
        }
        if (length == 0) {
            return 0;
        }
        int i10 = length;
        int i11 = 0;
        while (i10 > 0 && i11 != 4) {
            if (!c(str.charAt(i10 - 1))) {
                i11++;
            }
            i10--;
        }
        int e10 = e(str, 0, i10);
        int i12 = 0;
        int i13 = 0;
        while (e10 < i10) {
            int i14 = e10 + 1;
            byte b10 = this.f50600c[str.charAt(e10)];
            int e11 = e(str, i14, i10);
            int i15 = e11 + 1;
            byte b11 = this.f50600c[str.charAt(e11)];
            int e12 = e(str, i15, i10);
            int i16 = e12 + 1;
            byte b12 = this.f50600c[str.charAt(e12)];
            int e13 = e(str, i16, i10);
            int i17 = e13 + 1;
            byte b13 = this.f50600c[str.charAt(e13)];
            if ((b10 | b11 | b12 | b13) >= 0) {
                int i18 = i12 + 1;
                bArr[i12] = (byte) ((b10 << 2) | (b11 >> 4));
                int i19 = i18 + 1;
                bArr[i18] = (byte) ((b11 << 4) | (b12 >> 2));
                i12 = i19 + 1;
                bArr[i19] = (byte) ((b12 << 6) | b13);
                i13 += 3;
                if (i12 == 54) {
                    outputStream.write(bArr);
                    i12 = 0;
                }
                e10 = e(str, i17, i10);
            } else {
                throw new IOException("invalid characters encountered in base64 data");
            }
        }
        if (i12 > 0) {
            outputStream.write(bArr, 0, i12);
        }
        int e14 = e(str, e10, length);
        int e15 = e(str, e14 + 1, length);
        int e16 = e(str, e15 + 1, length);
        return i13 + b(outputStream, str.charAt(e14), str.charAt(e15), str.charAt(e16), str.charAt(e(str, e16 + 1, length)));
    }

    protected void d() {
        int i10 = 0;
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f50600c;
            if (i11 >= bArr.length) {
                break;
            }
            bArr[i11] = -1;
            i11++;
        }
        while (true) {
            byte[] bArr2 = this.f50598a;
            if (i10 < bArr2.length) {
                this.f50600c[bArr2[i10]] = (byte) i10;
                i10++;
            } else {
                return;
            }
        }
    }
}
