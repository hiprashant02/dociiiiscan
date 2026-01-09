package lo;

import com.microsoft.identity.common.java.crypto.key.KeyUtil;
import org.bouncycastle.asn1.q;
/* loaded from: classes5.dex */
class e {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static q a(String str) {
        if (str.equals(KeyUtil.HMAC_KEY_HASH_ALGORITHM)) {
            return bm.a.f7733c;
        }
        if (str.equals("SHA-512")) {
            return bm.a.f7737e;
        }
        if (str.equals("SHAKE128")) {
            return bm.a.f7753m;
        }
        if (str.equals("SHAKE256")) {
            return bm.a.f7755n;
        }
        throw new IllegalArgumentException("unrecognized digest: " + str);
    }
}
