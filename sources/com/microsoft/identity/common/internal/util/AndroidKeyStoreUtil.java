package com.microsoft.identity.common.internal.util;

import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.util.ported.DateUtilities;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.UnrecoverableKeyException;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class AndroidKeyStoreUtil {
    private static final String ANDROID_KEY_STORE_TYPE = "AndroidKeyStore";
    private static final String TAG = "AndroidKeyStoreUtil";
    private static KeyStore mKeyStore;

    private AndroidKeyStoreUtil() {
    }

    private static synchronized void applyKeyStoreLocaleWorkarounds(@NonNull Locale locale) {
        synchronized (AndroidKeyStoreUtil.class) {
            if (locale == null) {
                throw new NullPointerException("currentLocale is marked non-null but is null");
            }
        }
    }

    public static synchronized boolean canLoadKey(@NonNull String str) {
        synchronized (AndroidKeyStoreUtil.class) {
            if (str != null) {
                String str2 = TAG + ":hasKey";
                try {
                    return getKeyStore().containsAlias(str);
                } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e10) {
                    Logger.error(str2, "Failed to check keystore key", e10);
                    return false;
                }
            }
            throw new NullPointerException("keyAlias is marked non-null but is null");
        }
    }

    public static synchronized void deleteKey(@NonNull String str) {
        String str2;
        synchronized (AndroidKeyStoreUtil.class) {
            try {
                if (str != null) {
                    String str3 = TAG + ":deleteKeyFromKeyStore";
                    try {
                        KeyStore keyStore = KeyStore.getInstance(ANDROID_KEY_STORE_TYPE);
                        keyStore.load(null);
                        keyStore.deleteEntry(str);
                    } catch (IOException e10) {
                        e = e10;
                        str2 = "io_error";
                        ClientException clientException = new ClientException(str2, e.getMessage(), e);
                        Logger.error(str3, str2, e);
                        throw clientException;
                    } catch (KeyStoreException e11) {
                        e = e11;
                        str2 = ClientException.ANDROID_KEYSTORE_UNAVAILABLE;
                        ClientException clientException2 = new ClientException(str2, e.getMessage(), e);
                        Logger.error(str3, str2, e);
                        throw clientException2;
                    } catch (NoSuchAlgorithmException e12) {
                        e = e12;
                        str2 = "no_such_algorithm";
                        ClientException clientException22 = new ClientException(str2, e.getMessage(), e);
                        Logger.error(str3, str2, e);
                        throw clientException22;
                    } catch (CertificateException e13) {
                        e = e13;
                        str2 = ClientException.CERTIFICATE_LOAD_FAILURE;
                        ClientException clientException222 = new ClientException(str2, e.getMessage(), e);
                        Logger.error(str3, str2, e);
                        throw clientException222;
                    }
                } else {
                    throw new NullPointerException("aliasOfKeyToDelete is marked non-null but is null");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @NonNull
    public static synchronized KeyPair generateKeyPair(@NonNull String str, @NonNull AlgorithmParameterSpec algorithmParameterSpec) {
        Object obj;
        String str2;
        KeyPair generateKeyPair;
        synchronized (AndroidKeyStoreUtil.class) {
            if (str != null) {
                if (algorithmParameterSpec != null) {
                    String str3 = TAG + ":generateKeyPair";
                    if (DateUtilities.isLocaleCalendarNonGregorian(Locale.getDefault())) {
                        obj = DateUtilities.LOCALE_CHANGE_LOCK;
                    } else {
                        obj = new Object();
                    }
                    synchronized (obj) {
                        Locale locale = Locale.getDefault();
                        applyKeyStoreLocaleWorkarounds(locale);
                        try {
                            Logger.info(str3, "Generating KeyPair from KeyStore");
                            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance(str, ANDROID_KEY_STORE_TYPE);
                            keyPairGenerator.initialize(algorithmParameterSpec);
                            generateKeyPair = keyPairGenerator.generateKeyPair();
                            if (generateKeyPair != null) {
                                Locale.setDefault(locale);
                            } else {
                                Logger.error(str3, "Failed to generate a keypair. The way we're generating it might be incorrect.", null);
                                throw new ClientException(ClientException.INVALID_KEY, "Failed to generate a keypair");
                            }
                        } catch (IllegalStateException e10) {
                            e = e10;
                            str2 = ClientException.ANDROID_KEYSTORE_UNAVAILABLE;
                            Locale.setDefault(locale);
                            ClientException clientException = new ClientException(str2, e.getMessage(), e);
                            Logger.error(str3, str2, e);
                            throw clientException;
                        } catch (InvalidAlgorithmParameterException e11) {
                            e = e11;
                            str2 = ClientException.INVALID_ALG_PARAMETER;
                            Locale.setDefault(locale);
                            ClientException clientException2 = new ClientException(str2, e.getMessage(), e);
                            Logger.error(str3, str2, e);
                            throw clientException2;
                        } catch (NoSuchAlgorithmException e12) {
                            e = e12;
                            str2 = "no_such_algorithm";
                            Locale.setDefault(locale);
                            ClientException clientException22 = new ClientException(str2, e.getMessage(), e);
                            Logger.error(str3, str2, e);
                            throw clientException22;
                        } catch (NoSuchProviderException e13) {
                            e = e13;
                            str2 = ClientException.NO_SUCH_PROVIDER;
                            Locale.setDefault(locale);
                            ClientException clientException222 = new ClientException(str2, e.getMessage(), e);
                            Logger.error(str3, str2, e);
                            throw clientException222;
                        }
                    }
                } else {
                    throw new NullPointerException("algorithmSpec is marked non-null but is null");
                }
            } else {
                throw new NullPointerException("algorithm is marked non-null but is null");
            }
        }
        return generateKeyPair;
    }

    private static synchronized KeyStore getKeyStore() {
        KeyStore keyStore;
        synchronized (AndroidKeyStoreUtil.class) {
            if (mKeyStore == null) {
                KeyStore keyStore2 = KeyStore.getInstance(ANDROID_KEY_STORE_TYPE);
                mKeyStore = keyStore2;
                keyStore2.load(null);
            }
            keyStore = mKeyStore;
        }
        return keyStore;
    }

    public static synchronized KeyPair readKey(@NonNull String str) {
        String str2;
        synchronized (AndroidKeyStoreUtil.class) {
            try {
                if (str != null) {
                    String str3 = TAG + ":readKeyPair";
                    Logger.verbose(str3, "Reading Key from KeyStore");
                    try {
                        KeyStore keyStore = getKeyStore();
                        Certificate certificate = keyStore.getCertificate(str);
                        Key key = keyStore.getKey(str, null);
                        if (certificate != null && key != null) {
                            Logger.verbose(str3, "Key read from KeyStore");
                            return new KeyPair(certificate.getPublicKey(), (PrivateKey) key);
                        }
                        Logger.verbose(str3, "Key entry doesn't exist.");
                        return null;
                    } catch (IOException e10) {
                        e = e10;
                        str2 = "io_error";
                        ClientException clientException = new ClientException(str2, e.getMessage(), e);
                        Logger.error(str3, str2, e);
                        throw clientException;
                    } catch (RuntimeException e11) {
                        e = e11;
                        str2 = ClientException.ANDROID_KEYSTORE_UNAVAILABLE;
                        ClientException clientException2 = new ClientException(str2, e.getMessage(), e);
                        Logger.error(str3, str2, e);
                        throw clientException2;
                    } catch (KeyStoreException e12) {
                        e = e12;
                        str2 = ClientException.ANDROID_KEYSTORE_UNAVAILABLE;
                        ClientException clientException22 = new ClientException(str2, e.getMessage(), e);
                        Logger.error(str3, str2, e);
                        throw clientException22;
                    } catch (NoSuchAlgorithmException e13) {
                        e = e13;
                        str2 = "no_such_algorithm";
                        ClientException clientException222 = new ClientException(str2, e.getMessage(), e);
                        Logger.error(str3, str2, e);
                        throw clientException222;
                    } catch (UnrecoverableKeyException e14) {
                        e = e14;
                        str2 = ClientException.INVALID_KEY_MISSING;
                        ClientException clientException2222 = new ClientException(str2, e.getMessage(), e);
                        Logger.error(str3, str2, e);
                        throw clientException2222;
                    } catch (CertificateException e15) {
                        e = e15;
                        str2 = ClientException.CERTIFICATE_LOAD_FAILURE;
                        ClientException clientException22222 = new ClientException(str2, e.getMessage(), e);
                        Logger.error(str3, str2, e);
                        throw clientException22222;
                    }
                }
                throw new NullPointerException("keyAlias is marked non-null but is null");
            } finally {
            }
        }
    }

    public static SecretKey unwrap(@NonNull byte[] bArr, @NonNull String str, @NonNull KeyPair keyPair, @NonNull String str2) {
        String str3;
        if (bArr != null) {
            if (str != null) {
                if (keyPair != null) {
                    if (str2 != null) {
                        String str4 = TAG + ":unwrap";
                        try {
                            Cipher cipher = Cipher.getInstance(str2);
                            cipher.init(4, keyPair.getPrivate());
                            return (SecretKey) cipher.unwrap(bArr, str, 3);
                        } catch (IllegalArgumentException e10) {
                            e = e10;
                            str3 = ClientException.ANDROID_KEYSTORE_UNAVAILABLE;
                            ClientException clientException = new ClientException(str3, e.getMessage(), e);
                            Logger.error(str4, str3, e);
                            throw clientException;
                        } catch (InvalidKeyException e11) {
                            e = e11;
                            str3 = ClientException.INVALID_KEY;
                            ClientException clientException2 = new ClientException(str3, e.getMessage(), e);
                            Logger.error(str4, str3, e);
                            throw clientException2;
                        } catch (NoSuchAlgorithmException e12) {
                            e = e12;
                            str3 = "no_such_algorithm";
                            ClientException clientException22 = new ClientException(str3, e.getMessage(), e);
                            Logger.error(str4, str3, e);
                            throw clientException22;
                        } catch (NoSuchPaddingException e13) {
                            e = e13;
                            str3 = ClientException.NO_SUCH_PADDING;
                            ClientException clientException222 = new ClientException(str3, e.getMessage(), e);
                            Logger.error(str4, str3, e);
                            throw clientException222;
                        }
                    }
                    throw new NullPointerException("wrapAlgorithm is marked non-null but is null");
                }
                throw new NullPointerException("keyPairForUnwrapping is marked non-null but is null");
            }
            throw new NullPointerException("wrappedKeyAlgorithm is marked non-null but is null");
        }
        throw new NullPointerException("wrappedKeyBlob is marked non-null but is null");
    }

    public static byte[] wrap(@NonNull SecretKey secretKey, @NonNull KeyPair keyPair, @NonNull String str) {
        String str2;
        if (secretKey != null) {
            if (keyPair != null) {
                if (str != null) {
                    String str3 = TAG + ":wrap";
                    try {
                        Logger.verbose(str3, "Wrap secret key with a KeyPair.");
                        Cipher cipher = Cipher.getInstance(str);
                        cipher.init(3, keyPair.getPublic());
                        return cipher.wrap(secretKey);
                    } catch (InvalidKeyException e10) {
                        e = e10;
                        str2 = ClientException.INVALID_KEY;
                        ClientException clientException = new ClientException(str2, e.getMessage(), e);
                        Logger.error(str3, str2, e);
                        throw clientException;
                    } catch (NoSuchAlgorithmException e11) {
                        e = e11;
                        str2 = "no_such_algorithm";
                        ClientException clientException2 = new ClientException(str2, e.getMessage(), e);
                        Logger.error(str3, str2, e);
                        throw clientException2;
                    } catch (IllegalBlockSizeException e12) {
                        e = e12;
                        str2 = ClientException.INVALID_BLOCK_SIZE;
                        ClientException clientException22 = new ClientException(str2, e.getMessage(), e);
                        Logger.error(str3, str2, e);
                        throw clientException22;
                    } catch (NoSuchPaddingException e13) {
                        e = e13;
                        str2 = ClientException.NO_SUCH_PADDING;
                        ClientException clientException222 = new ClientException(str2, e.getMessage(), e);
                        Logger.error(str3, str2, e);
                        throw clientException222;
                    }
                }
                throw new NullPointerException("wrapAlgorithm is marked non-null but is null");
            }
            throw new NullPointerException("keyToWrap is marked non-null but is null");
        }
        throw new NullPointerException("key is marked non-null but is null");
    }
}
