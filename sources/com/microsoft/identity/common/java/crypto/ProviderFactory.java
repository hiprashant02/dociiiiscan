package com.microsoft.identity.common.java.crypto;

import com.microsoft.identity.common.java.exception.ClientException;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.Provider;
import java.security.Signature;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class ProviderFactory {
    @NonNull
    public static Cipher getCipher(@NonNull String str, Provider provider) {
        if (str != null) {
            try {
                if (provider != null) {
                    return Cipher.getInstance(str, provider);
                }
                return Cipher.getInstance(str);
            } catch (NoSuchAlgorithmException e10) {
                throw new ClientException("no_such_algorithm", e10.getMessage(), e10);
            } catch (NoSuchPaddingException e11) {
                throw new ClientException(ClientException.NO_SUCH_PADDING, e11.getMessage(), e11);
            }
        }
        throw new NullPointerException("algorithm is marked non-null but is null");
    }

    @NonNull
    public static KeyFactory getKeyFactory(@NonNull String str, Provider provider) {
        if (str != null) {
            try {
                if (provider != null) {
                    return KeyFactory.getInstance(str, provider);
                }
                return KeyFactory.getInstance(str);
            } catch (NoSuchAlgorithmException e10) {
                throw new ClientException("no_such_algorithm", e10.getMessage(), e10);
            }
        }
        throw new NullPointerException("algorithm is marked non-null but is null");
    }

    @NonNull
    public static KeyPairGenerator getKeyPairGenerator(@NonNull String str, Provider provider) {
        if (str != null) {
            try {
                if (provider != null) {
                    return KeyPairGenerator.getInstance(str, provider);
                }
                return KeyPairGenerator.getInstance(str);
            } catch (NoSuchAlgorithmException e10) {
                throw new ClientException("no_such_algorithm", e10.getMessage(), e10);
            }
        }
        throw new NullPointerException("algorithm is marked non-null but is null");
    }

    @NonNull
    public static Mac getMac(@NonNull String str, Provider provider) {
        if (str != null) {
            try {
                if (provider != null) {
                    return Mac.getInstance(str, provider);
                }
                return Mac.getInstance(str);
            } catch (NoSuchAlgorithmException e10) {
                throw new ClientException("no_such_algorithm", e10.getMessage(), e10);
            }
        }
        throw new NullPointerException("algorithm is marked non-null but is null");
    }

    @NonNull
    public static Signature getSignature(@NonNull String str, Provider provider) {
        if (str != null) {
            try {
                if (provider != null) {
                    return Signature.getInstance(str, provider);
                }
                return Signature.getInstance(str);
            } catch (NoSuchAlgorithmException e10) {
                throw new ClientException("no_such_algorithm", e10.getMessage(), e10);
            }
        }
        throw new NullPointerException("algorithm is marked non-null but is null");
    }
}
