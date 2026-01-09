package vm;

import com.inmobi.commons.core.configs.AdConfig;
import java.security.SecureRandom;
import org.bouncycastle.crypto.InvalidCipherTextException;
/* loaded from: classes5.dex */
public class b implements a {
    @Override // vm.a
    public int a(byte[] bArr) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i10 = bArr[bArr.length - 1] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        byte b10 = (byte) i10;
        if (i10 > bArr.length) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (i10 == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        boolean z14 = z10 | z11;
        for (int i11 = 0; i11 < bArr.length; i11++) {
            if (bArr.length - i11 <= i10) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (bArr[i11] != b10) {
                z13 = true;
            } else {
                z13 = false;
            }
            z14 |= z12 & z13;
        }
        if (!z14) {
            return i10;
        }
        throw new InvalidCipherTextException("pad block corrupted");
    }

    @Override // vm.a
    public int c(byte[] bArr, int i10) {
        byte length = (byte) (bArr.length - i10);
        while (i10 < bArr.length) {
            bArr[i10] = length;
            i10++;
        }
        return length;
    }

    @Override // vm.a
    public void b(SecureRandom secureRandom) {
    }
}
