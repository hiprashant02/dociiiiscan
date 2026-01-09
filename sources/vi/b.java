package vi;

import com.inmobi.commons.core.configs.AdConfig;
import java.util.Arrays;
/* compiled from: ApduResponse.java */
/* loaded from: classes5.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f53920a;

    public b(byte[] bArr) {
        if (bArr.length >= 2) {
            this.f53920a = Arrays.copyOf(bArr, bArr.length);
            return;
        }
        throw new IllegalArgumentException("Invalid APDU response data");
    }

    public byte[] a() {
        byte[] bArr = this.f53920a;
        return Arrays.copyOfRange(bArr, 0, bArr.length - 2);
    }

    public short b() {
        byte[] bArr = this.f53920a;
        return (short) ((bArr[bArr.length - 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | ((bArr[bArr.length - 2] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) << 8));
    }
}
