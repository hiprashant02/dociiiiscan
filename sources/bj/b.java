package bj;

import com.inmobi.commons.core.configs.AdConfig;
import com.microsoft.identity.common.java.crypto.IDevicePopManager;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;
/* compiled from: DigestUtils.java */
/* loaded from: classes5.dex */
public class b {
    private static byte[] a(String str, String str2) {
        if (g.b(str) && g.b(str2)) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(str);
                messageDigest.update(str2.getBytes());
                return messageDigest.digest();
            } catch (NoSuchAlgorithmException unused) {
                return new byte[0];
            }
        }
        return new byte[0];
    }

    private static String b(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder(bArr.length * 2);
        for (byte b10 : bArr) {
            sb2.append(String.format(Locale.US, "%02x", Integer.valueOf(b10 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED)));
        }
        return sb2.toString();
    }

    public static String c(String str) {
        if (g.b(str)) {
            return b(a(IDevicePopManager.SHA_1, str));
        }
        return "";
    }
}
