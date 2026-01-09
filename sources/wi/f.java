package wi;

import com.inmobi.commons.core.configs.AdConfig;
import java.io.ByteArrayOutputStream;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
/* compiled from: Tlv.java */
/* loaded from: classes5.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    private final int f54357a;

    /* renamed from: b  reason: collision with root package name */
    private final int f54358b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f54359c;

    /* renamed from: d  reason: collision with root package name */
    private final int f54360d;

    public f(int i10, byte[] bArr) {
        int i11;
        int length;
        this.f54357a = i10;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] byteArray = BigInteger.valueOf(i10).toByteArray();
        if (byteArray[0] == 0) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        byteArrayOutputStream.write(byteArray, i11, byteArray.length - i11);
        if (bArr == null) {
            length = 0;
        } else {
            length = bArr.length;
        }
        this.f54358b = length;
        if (length < 128) {
            byteArrayOutputStream.write(length);
        } else {
            byte[] byteArray2 = BigInteger.valueOf(length).toByteArray();
            int i12 = byteArray2[0] != 0 ? 0 : 1;
            byteArrayOutputStream.write(128 | (byteArray2.length - i12));
            byteArrayOutputStream.write(byteArray2, i12, byteArray2.length - i12);
        }
        this.f54360d = byteArrayOutputStream.size();
        if (bArr != null) {
            byteArrayOutputStream.write(bArr, 0, length);
        }
        this.f54359c = byteArrayOutputStream.toByteArray();
    }

    public static f d(byte[] bArr, int i10, int i11) {
        ByteBuffer wrap = ByteBuffer.wrap(bArr, i10, i11);
        f e10 = e(wrap);
        if (!wrap.hasRemaining()) {
            return e10;
        }
        throw new IllegalArgumentException("Extra data remaining");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static f e(ByteBuffer byteBuffer) {
        int i10 = byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if ((i10 & 31) == 31) {
            int i11 = i10 << 8;
            byte b10 = byteBuffer.get();
            while (true) {
                i10 = i11 | (b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                if ((i10 & 128) != 128) {
                    break;
                }
                i11 = i10 << 8;
                b10 = byteBuffer.get();
            }
        }
        int i12 = byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (i12 != 128) {
            if (i12 > 128) {
                int i13 = i12 - 128;
                int i14 = 0;
                for (int i15 = 0; i15 < i13; i15++) {
                    i14 = (i14 << 8) | (byteBuffer.get() & AdConfig.NETWORK_LOAD_LIMIT_DISABLED);
                }
                i12 = i14;
            }
            byte[] bArr = new byte[i12];
            byteBuffer.get(bArr);
            return new f(i10, bArr);
        }
        throw new IllegalArgumentException("Indefinite length not supported");
    }

    public byte[] a() {
        byte[] bArr = this.f54359c;
        return Arrays.copyOf(bArr, bArr.length);
    }

    public int b() {
        return this.f54357a;
    }

    public byte[] c() {
        byte[] bArr = this.f54359c;
        int i10 = this.f54360d;
        return Arrays.copyOfRange(bArr, i10, this.f54358b + i10);
    }

    public String toString() {
        return String.format(Locale.ROOT, "Tlv(0x%x, %d, %s)", Integer.valueOf(this.f54357a), Integer.valueOf(this.f54358b), e.a(c()));
    }
}
