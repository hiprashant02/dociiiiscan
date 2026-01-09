package k9;

import com.facebook.spectrum.image.ImageSize;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.b9;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.io.CharConversionException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
/* compiled from: UTF32Reader.java */
/* loaded from: classes2.dex */
public class h extends Reader {

    /* renamed from: a  reason: collision with root package name */
    protected final b f47550a;

    /* renamed from: b  reason: collision with root package name */
    protected InputStream f47551b;

    /* renamed from: c  reason: collision with root package name */
    protected byte[] f47552c;

    /* renamed from: d  reason: collision with root package name */
    protected int f47553d;

    /* renamed from: e  reason: collision with root package name */
    protected int f47554e;

    /* renamed from: f  reason: collision with root package name */
    protected final boolean f47555f;

    /* renamed from: g  reason: collision with root package name */
    protected char f47556g = 0;

    /* renamed from: h  reason: collision with root package name */
    protected int f47557h;

    /* renamed from: i  reason: collision with root package name */
    protected int f47558i;

    /* renamed from: j  reason: collision with root package name */
    protected final boolean f47559j;

    /* renamed from: k  reason: collision with root package name */
    protected char[] f47560k;

    public h(b bVar, InputStream inputStream, byte[] bArr, int i10, int i11, boolean z10) {
        this.f47550a = bVar;
        this.f47551b = inputStream;
        this.f47552c = bArr;
        this.f47553d = i10;
        this.f47554e = i11;
        this.f47555f = z10;
        this.f47559j = inputStream != null;
    }

    private void b() {
        byte[] bArr = this.f47552c;
        if (bArr != null) {
            this.f47552c = null;
            this.f47550a.o(bArr);
        }
    }

    private boolean c(int i10) {
        int read;
        int read2;
        this.f47558i += this.f47554e - i10;
        if (i10 > 0) {
            int i11 = this.f47553d;
            if (i11 > 0) {
                byte[] bArr = this.f47552c;
                System.arraycopy(bArr, i11, bArr, 0, i10);
                this.f47553d = 0;
            }
            this.f47554e = i10;
        } else {
            this.f47553d = 0;
            InputStream inputStream = this.f47551b;
            if (inputStream == null) {
                read = -1;
            } else {
                read = inputStream.read(this.f47552c);
            }
            if (read < 1) {
                this.f47554e = 0;
                if (read < 0) {
                    if (this.f47559j) {
                        b();
                    }
                    return false;
                }
                k();
            }
            this.f47554e = read;
        }
        while (true) {
            int i12 = this.f47554e;
            if (i12 >= 4) {
                return true;
            }
            InputStream inputStream2 = this.f47551b;
            if (inputStream2 == null) {
                read2 = -1;
            } else {
                byte[] bArr2 = this.f47552c;
                read2 = inputStream2.read(bArr2, i12, bArr2.length - i12);
            }
            if (read2 < 1) {
                if (read2 < 0) {
                    if (this.f47559j) {
                        b();
                    }
                    n(this.f47554e, 4);
                }
                k();
            }
            this.f47554e += read2;
        }
    }

    private void d(char[] cArr, int i10, int i11) {
        throw new ArrayIndexOutOfBoundsException("read(buf," + i10 + SchemaConstants.SEPARATOR_COMMA + i11 + "), cbuf[" + cArr.length + b9.i.f23668e);
    }

    private void f(int i10, int i11, String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Invalid UTF-32 character 0x");
        sb2.append(Integer.toHexString(i10));
        sb2.append(str);
        sb2.append(" at char #");
        sb2.append(this.f47557h + i11);
        sb2.append(", byte #");
        sb2.append((this.f47558i + this.f47553d) - 1);
        sb2.append(")");
        throw new CharConversionException(sb2.toString());
    }

    private void k() {
        throw new IOException("Strange I/O stream, returned 0 bytes on read");
    }

    private void n(int i10, int i11) {
        int i12 = this.f47557h;
        throw new CharConversionException("Unexpected EOF in the middle of a 4-byte UTF-32 char: got " + i10 + ", needed " + i11 + ", at char #" + i12 + ", byte #" + (this.f47558i + i10) + ")");
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        InputStream inputStream = this.f47551b;
        if (inputStream != null) {
            this.f47551b = null;
            b();
            inputStream.close();
        }
    }

    @Override // java.io.Reader
    public int read() {
        if (this.f47560k == null) {
            this.f47560k = new char[1];
        }
        if (read(this.f47560k, 0, 1) < 1) {
            return -1;
        }
        return this.f47560k[0];
    }

    @Override // java.io.Reader
    public int read(char[] cArr, int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        if (this.f47552c == null) {
            return -1;
        }
        if (i11 < 1) {
            return i11;
        }
        if (i10 < 0 || i10 + i11 > cArr.length) {
            d(cArr, i10, i11);
        }
        int i16 = i11 + i10;
        char c10 = this.f47556g;
        if (c10 != 0) {
            i12 = i10 + 1;
            cArr[i10] = c10;
            this.f47556g = (char) 0;
        } else {
            int i17 = this.f47554e - this.f47553d;
            if (i17 < 4 && !c(i17)) {
                return -1;
            }
            i12 = i10;
        }
        while (i12 < i16) {
            int i18 = this.f47553d;
            if (this.f47555f) {
                byte[] bArr = this.f47552c;
                i13 = (bArr[i18] << 24) | ((bArr[i18 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16) | ((bArr[i18 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8);
                i14 = bArr[i18 + 3] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
            } else {
                byte[] bArr2 = this.f47552c;
                i13 = (bArr2[i18] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr2[i18 + 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8) | ((bArr2[i18 + 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 16);
                i14 = bArr2[i18 + 3] << 24;
            }
            int i19 = i14 | i13;
            this.f47553d = i18 + 4;
            if (i19 > 65535) {
                if (i19 > 1114111) {
                    f(i19, i12 - i10, "(above " + Integer.toHexString(1114111) + ") ");
                }
                int i20 = i19 - ImageSize.MAX_IMAGE_SIDE_DIMENSION;
                i15 = i12 + 1;
                cArr[i12] = (char) ((i20 >> 10) + 55296);
                i19 = 56320 | (i20 & 1023);
                if (i15 >= i16) {
                    this.f47556g = (char) i19;
                    i12 = i15;
                    break;
                }
                i12 = i15;
            }
            i15 = i12 + 1;
            cArr[i12] = (char) i19;
            if (this.f47553d >= this.f47554e) {
                i12 = i15;
                break;
            }
            i12 = i15;
        }
        int i21 = i12 - i10;
        this.f47557h += i21;
        return i21;
    }
}
