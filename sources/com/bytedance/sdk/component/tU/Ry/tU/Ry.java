package com.bytedance.sdk.component.tU.Ry.tU;

import com.facebook.spectrum.image.ImageSize;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
/* loaded from: classes.dex */
public final class Ry implements tU, zJ, Cloneable, ByteChannel {
    private static final byte[] zJ = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
    QlQ Ry;
    long tU;

    /* renamed from: LbE */
    public Ry clone() {
        Ry ry = new Ry();
        if (this.tU == 0) {
            return ry;
        }
        QlQ Ry = this.Ry.Ry();
        ry.Ry = Ry;
        Ry.ISU = Ry;
        Ry.KN = Ry;
        QlQ qlQ = this.Ry;
        while (true) {
            qlQ = qlQ.KN;
            if (qlQ != this.Ry) {
                ry.Ry.ISU.Ry(qlQ.Ry());
            } else {
                ry.tU = this.tU;
                return ry;
            }
        }
    }

    public final LbE QlQ() {
        long j10 = this.tU;
        if (j10 <= 2147483647L) {
            return LbE((int) j10);
        }
        throw new IllegalArgumentException("size > Integer.MAX_VALUE: " + this.tU);
    }

    public boolean Ry() {
        return this.tU == 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Ry)) {
            return false;
        }
        Ry ry = (Ry) obj;
        long j10 = this.tU;
        if (j10 != ry.tU) {
            return false;
        }
        long j11 = 0;
        if (j10 == 0) {
            return true;
        }
        QlQ qlQ = this.Ry;
        QlQ qlQ2 = ry.Ry;
        int i10 = qlQ.tU;
        int i11 = qlQ2.tU;
        while (j11 < this.tU) {
            long min = Math.min(qlQ.zJ - i10, qlQ2.zJ - i11);
            int i12 = 0;
            while (i12 < min) {
                int i13 = i10 + 1;
                int i14 = i11 + 1;
                if (qlQ.Ry[i10] != qlQ2.Ry[i11]) {
                    return false;
                }
                i12++;
                i10 = i13;
                i11 = i14;
            }
            if (i10 == qlQ.zJ) {
                qlQ = qlQ.KN;
                i10 = qlQ.tU;
            }
            if (i11 == qlQ2.zJ) {
                qlQ2 = qlQ2.KN;
                i11 = qlQ2.tU;
            }
            j11 += min;
        }
        return true;
    }

    public int hashCode() {
        QlQ qlQ = this.Ry;
        if (qlQ == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = qlQ.zJ;
            for (int i12 = qlQ.tU; i12 < i11; i12++) {
                i10 = (i10 * 31) + qlQ.Ry[i12];
            }
            qlQ = qlQ.KN;
        } while (qlQ != this.Ry);
        return i10;
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        QlQ qlQ = this.Ry;
        if (qlQ == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), qlQ.zJ - qlQ.tU);
        byteBuffer.put(qlQ.Ry, qlQ.tU, min);
        int i10 = qlQ.tU + min;
        qlQ.tU = i10;
        this.tU -= min;
        if (i10 == qlQ.zJ) {
            this.Ry = qlQ.tU();
            KN.Ry(qlQ);
        }
        return min;
    }

    public byte tU() {
        long j10 = this.tU;
        if (j10 != 0) {
            QlQ qlQ = this.Ry;
            int i10 = qlQ.tU;
            int i11 = qlQ.zJ;
            int i12 = i10 + 1;
            byte b10 = qlQ.Ry[i10];
            this.tU = j10 - 1;
            if (i12 == i11) {
                this.Ry = qlQ.tU();
                KN.Ry(qlQ);
            } else {
                qlQ.tU = i12;
            }
            return b10;
        }
        throw new IllegalStateException("size == 0");
    }

    public String toString() {
        return QlQ().toString();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            int remaining = byteBuffer.remaining();
            int i10 = remaining;
            while (i10 > 0) {
                QlQ zJ2 = zJ(1);
                int min = Math.min(i10, 8192 - zJ2.zJ);
                byteBuffer.get(zJ2.Ry, zJ2.zJ, min);
                i10 -= min;
                zJ2.zJ += min;
            }
            this.tU += remaining;
            return remaining;
        }
        throw new IllegalArgumentException("source == null");
    }

    public String zJ() {
        try {
            return Ry(this.tU, QM.Ry);
        } catch (EOFException e10) {
            throw new AssertionError(e10);
        }
    }

    public String Ry(long j10, Charset charset) {
        QM.Ry(this.tU, 0L, j10);
        if (charset != null) {
            if (j10 <= 2147483647L) {
                if (j10 == 0) {
                    return "";
                }
                QlQ qlQ = this.Ry;
                int i10 = qlQ.tU;
                if (i10 + j10 > qlQ.zJ) {
                    return new String(Ry(j10), charset);
                }
                String str = new String(qlQ.Ry, i10, (int) j10, charset);
                int i11 = (int) (qlQ.tU + j10);
                qlQ.tU = i11;
                this.tU -= j10;
                if (i11 == qlQ.zJ) {
                    this.Ry = qlQ.tU();
                    KN.Ry(qlQ);
                }
                return str;
            }
            throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j10)));
        }
        throw new IllegalArgumentException("charset == null");
    }

    QlQ zJ(int i10) {
        if (i10 > 0 && i10 <= 8192) {
            QlQ qlQ = this.Ry;
            if (qlQ == null) {
                QlQ Ry = KN.Ry();
                this.Ry = Ry;
                Ry.ISU = Ry;
                Ry.KN = Ry;
                return Ry;
            }
            QlQ qlQ2 = qlQ.ISU;
            return (qlQ2.zJ + i10 > 8192 || !qlQ2.QlQ) ? qlQ2.Ry(KN.Ry()) : qlQ2;
        }
        throw new IllegalArgumentException();
    }

    public final LbE LbE(int i10) {
        if (i10 == 0) {
            return LbE.zJ;
        }
        return new ISU(this, i10);
    }

    public Ry tU(byte[] bArr, int i10, int i11) {
        if (bArr != null) {
            long j10 = i11;
            QM.Ry(bArr.length, i10, j10);
            int i12 = i11 + i10;
            while (i10 < i12) {
                QlQ zJ2 = zJ(1);
                int min = Math.min(i12 - i10, 8192 - zJ2.zJ);
                System.arraycopy(bArr, i10, zJ2.Ry, zJ2.zJ, min);
                i10 += min;
                zJ2.zJ += min;
            }
            this.tU += j10;
            return this;
        }
        throw new IllegalArgumentException("source == null");
    }

    public byte[] Ry(long j10) {
        QM.Ry(this.tU, 0L, j10);
        if (j10 <= 2147483647L) {
            byte[] bArr = new byte[(int) j10];
            Ry(bArr);
            return bArr;
        }
        throw new IllegalArgumentException("byteCount > Integer.MAX_VALUE: ".concat(String.valueOf(j10)));
    }

    public void Ry(byte[] bArr) {
        int i10 = 0;
        while (i10 < bArr.length) {
            int Ry = Ry(bArr, i10, bArr.length - i10);
            if (Ry == -1) {
                throw new EOFException();
            }
            i10 += Ry;
        }
    }

    public Ry tU(int i10) {
        QlQ zJ2 = zJ(1);
        byte[] bArr = zJ2.Ry;
        int i11 = zJ2.zJ;
        zJ2.zJ = i11 + 1;
        bArr[i11] = (byte) i10;
        this.tU++;
        return this;
    }

    public int Ry(byte[] bArr, int i10, int i11) {
        QM.Ry(bArr.length, i10, i11);
        QlQ qlQ = this.Ry;
        if (qlQ == null) {
            return -1;
        }
        int min = Math.min(i11, qlQ.zJ - qlQ.tU);
        System.arraycopy(qlQ.Ry, qlQ.tU, bArr, i10, min);
        int i12 = qlQ.tU + min;
        qlQ.tU = i12;
        this.tU -= min;
        if (i12 == qlQ.zJ) {
            this.Ry = qlQ.tU();
            KN.Ry(qlQ);
        }
        return min;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
    }

    @Override // java.io.Flushable
    public void flush() {
    }

    public Ry tU(long j10) {
        if (j10 == 0) {
            return tU(48);
        }
        int numberOfTrailingZeros = (Long.numberOfTrailingZeros(Long.highestOneBit(j10)) / 4) + 1;
        QlQ zJ2 = zJ(numberOfTrailingZeros);
        byte[] bArr = zJ2.Ry;
        int i10 = zJ2.zJ;
        for (int i11 = (i10 + numberOfTrailingZeros) - 1; i11 >= i10; i11--) {
            bArr[i11] = zJ[(int) (15 & j10)];
            j10 >>>= 4;
        }
        zJ2.zJ += numberOfTrailingZeros;
        this.tU += numberOfTrailingZeros;
        return this;
    }

    public Ry Ry(String str) {
        return Ry(str, 0, str.length());
    }

    public Ry Ry(String str, int i10, int i11) {
        char charAt;
        if (str != null) {
            if (i10 >= 0) {
                if (i11 >= i10) {
                    if (i11 > str.length()) {
                        throw new IllegalArgumentException("endIndex > string.length: " + i11 + " > " + str.length());
                    }
                    while (i10 < i11) {
                        char charAt2 = str.charAt(i10);
                        if (charAt2 < 128) {
                            QlQ zJ2 = zJ(1);
                            byte[] bArr = zJ2.Ry;
                            int i12 = zJ2.zJ - i10;
                            int min = Math.min(i11, 8192 - i12);
                            int i13 = i10 + 1;
                            bArr[i10 + i12] = (byte) charAt2;
                            while (true) {
                                i10 = i13;
                                if (i10 >= min || (charAt = str.charAt(i10)) >= 128) {
                                    break;
                                }
                                i13 = i10 + 1;
                                bArr[i10 + i12] = (byte) charAt;
                            }
                            int i14 = zJ2.zJ;
                            int i15 = (i12 + i10) - i14;
                            zJ2.zJ = i14 + i15;
                            this.tU += i15;
                        } else {
                            if (charAt2 < 2048) {
                                tU((charAt2 >> 6) | 192);
                                tU((charAt2 & '?') | 128);
                            } else if (charAt2 >= 55296 && charAt2 <= 57343) {
                                int i16 = i10 + 1;
                                char charAt3 = i16 < i11 ? str.charAt(i16) : (char) 0;
                                if (charAt2 <= 56319 && charAt3 >= 56320 && charAt3 <= 57343) {
                                    int i17 = (((charAt2 & 10239) << 10) | (9215 & charAt3)) + ImageSize.MAX_IMAGE_SIDE_DIMENSION;
                                    tU((i17 >> 18) | 240);
                                    tU(((i17 >> 12) & 63) | 128);
                                    tU(((i17 >> 6) & 63) | 128);
                                    tU((i17 & 63) | 128);
                                    i10 += 2;
                                } else {
                                    tU(63);
                                    i10 = i16;
                                }
                            } else {
                                tU((charAt2 >> '\f') | 224);
                                tU(((charAt2 >> 6) & 63) | 128);
                                tU((charAt2 & '?') | 128);
                            }
                            i10++;
                        }
                    }
                    return this;
                }
                throw new IllegalArgumentException("endIndex < beginIndex: " + i11 + " < " + i10);
            }
            throw new IllegalArgumentException("beginIndex < 0: ".concat(String.valueOf(i10)));
        }
        throw new IllegalArgumentException("string == null");
    }

    public Ry Ry(int i10) {
        if (i10 < 128) {
            tU(i10);
        } else if (i10 < 2048) {
            tU((i10 >> 6) | 192);
            tU((i10 & 63) | 128);
        } else if (i10 < 65536) {
            if (i10 >= 55296 && i10 <= 57343) {
                tU(63);
            } else {
                tU((i10 >> 12) | 224);
                tU(((i10 >> 6) & 63) | 128);
                tU((i10 & 63) | 128);
            }
        } else if (i10 <= 1114111) {
            tU((i10 >> 18) | 240);
            tU(((i10 >> 12) & 63) | 128);
            tU(((i10 >> 6) & 63) | 128);
            tU((i10 & 63) | 128);
        } else {
            throw new IllegalArgumentException("Unexpected code point: " + Integer.toHexString(i10));
        }
        return this;
    }

    public Ry Ry(String str, int i10, int i11, Charset charset) {
        if (str != null) {
            if (i10 >= 0) {
                if (i11 >= i10) {
                    if (i11 > str.length()) {
                        throw new IllegalArgumentException("endIndex > string.length: " + i11 + " > " + str.length());
                    } else if (charset != null) {
                        if (charset.equals(QM.Ry)) {
                            return Ry(str, i10, i11);
                        }
                        byte[] bytes = str.substring(i10, i11).getBytes(charset);
                        return tU(bytes, 0, bytes.length);
                    } else {
                        throw new IllegalArgumentException("charset == null");
                    }
                }
                throw new IllegalArgumentException("endIndex < beginIndex: " + i11 + " < " + i10);
            }
            throw new IllegalAccessError("beginIndex < 0: ".concat(String.valueOf(i10)));
        }
        throw new IllegalArgumentException("string == null");
    }
}
