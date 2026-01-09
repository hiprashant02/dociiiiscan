package com.microsoft.identity.common.java.crypto.key;

import com.microsoft.identity.common.java.AuthenticationConstants;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.util.StringUtil;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class KeyUtil {
    public static final String HMAC_ALGORITHM = "HmacSHA256";
    private static final String HMAC_KEYSPEC_ALGORITHM = "AES";
    public static final String HMAC_KEY_HASH_ALGORITHM = "SHA-256";
    private static final String TAG = "KeyUtil";
    public static final String UNKNOWN_THUMBPRINT = "UNKNOWN_THUMBPRINT";

    public static SecretKey getHMacKey(@NonNull SecretKey secretKey) {
        if (secretKey != null) {
            byte[] encoded = secretKey.getEncoded();
            if (encoded != null) {
                return new SecretKeySpec(MessageDigest.getInstance(HMAC_KEY_HASH_ALGORITHM).digest(encoded), "AES");
            }
            return secretKey;
        }
        throw new NullPointerException("key is marked non-null but is null");
    }

    public static String getKeyThumbPrint(@NonNull AbstractSecretKeyLoader abstractSecretKeyLoader) {
        if (abstractSecretKeyLoader != null) {
            try {
                return getKeyThumbPrint(abstractSecretKeyLoader.getKey());
            } catch (ClientException e10) {
                Logger.warn(TAG + ":getKeyThumbPrint", "failed to load key:" + e10.getMessage());
                return UNKNOWN_THUMBPRINT;
            }
        }
        throw new NullPointerException("keyLoader is marked non-null but is null");
    }

    public static String getKeyThumbPrintFromHmacKey(@NonNull SecretKey secretKey) {
        if (secretKey != null) {
            try {
                byte[] bytes = "012345678910111213141516".getBytes(AuthenticationConstants.ENCODING_UTF8);
                Mac mac = Mac.getInstance(HMAC_ALGORITHM);
                mac.init(secretKey);
                return StringUtil.encodeUrlSafeString(mac.doFinal(bytes));
            } catch (InvalidKeyException | NoSuchAlgorithmException e10) {
                Logger.warn(TAG + ":getKeyThumbPrintFromHmacKey", "failed to calculate thumbprint:" + e10.getMessage());
                return UNKNOWN_THUMBPRINT;
            }
        }
        throw new NullPointerException("hmacKey is marked non-null but is null");
    }

    public static String getKeyThumbPrint(@NonNull SecretKey secretKey) {
        if (secretKey != null) {
            try {
                return getKeyThumbPrintFromHmacKey(getHMacKey(secretKey));
            } catch (NoSuchAlgorithmException e10) {
                Logger.warn(TAG + ":getKeyThumbPrint", "failed to calculate thumbprint:" + e10.getMessage());
                return UNKNOWN_THUMBPRINT;
            }
        }
        throw new NullPointerException("key is marked non-null but is null");
    }
}
