package wi;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import org.opencv.android.LoaderCallbackInterface;
/* compiled from: NdefUtils.java */
/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final byte[] f54350a = {-47, 85, 4};

    /* renamed from: b  reason: collision with root package name */
    private static final byte[] f54351b = "my.yubico.com".getBytes(StandardCharsets.UTF_8);

    /* renamed from: c  reason: collision with root package name */
    private static final byte[] f54352c = "/neo/".getBytes(StandardCharsets.UTF_8);

    public static String a(byte[] bArr) {
        return new String(b(bArr), StandardCharsets.UTF_8);
    }

    public static byte[] b(byte[] bArr) {
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        byte b10 = wrap.get();
        byte b11 = wrap.get();
        int i10 = (wrap.get() - b11) & LoaderCallbackInterface.INIT_FAILED;
        byte b12 = wrap.get();
        byte b13 = wrap.get();
        if (b10 == -47 && b11 == 1 && b12 == 85 && b13 == 4) {
            byte[] bArr2 = f54351b;
            byte[] bArr3 = new byte[bArr2.length];
            wrap.get(bArr3);
            if (Arrays.equals(bArr2, bArr3)) {
                int length = i10 - bArr2.length;
                byte[] bArr4 = new byte[length];
                wrap.get(bArr4);
                byte[] bArr5 = f54352c;
                if (Arrays.equals(bArr5, Arrays.copyOf(bArr4, bArr5.length))) {
                    return Arrays.copyOfRange(bArr4, bArr5.length, length);
                }
                for (int i11 = 0; i11 < length; i11++) {
                    if (bArr4[i11] == 35) {
                        return Arrays.copyOfRange(bArr4, i11 + 1, length);
                    }
                }
                throw new IllegalArgumentException("Incorrect URL format");
            }
            throw new IllegalArgumentException("Incorrect URL domain");
        }
        throw new IllegalArgumentException("Not a HTTPS URL NDEF record");
    }
}
