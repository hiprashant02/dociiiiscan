package com.microsoft.identity.common.java.platform;

import com.google.gson.Gson;
import com.google.gson.reflect.a;
import com.microsoft.identity.common.java.AuthenticationConstants;
import com.microsoft.identity.common.java.authscheme.PopAuthenticationSchemeInternal;
import com.microsoft.identity.common.java.crypto.IDevicePopManager;
import com.microsoft.identity.common.java.crypto.IKeyStoreKeyManager;
import com.microsoft.identity.common.java.crypto.SecureHardwareState;
import com.microsoft.identity.common.java.crypto.SigningAlgorithm;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.marker.CodeMarkerManager;
import com.microsoft.identity.common.java.marker.PerfConstants;
import com.microsoft.identity.common.java.util.StringUtil;
import com.microsoft.identity.common.java.util.TaskCompletedCallbackWithError;
import com.nimbusds.jose.JOSEException;
import com.nimbusds.jose.JWSAlgorithm;
import com.nimbusds.jose.JWSHeader;
import com.nimbusds.jose.crypto.RSASSASigner;
import com.nimbusds.jose.jwk.RSAKey;
import com.nimbusds.jwt.JWTClaimsSet;
import com.nimbusds.jwt.SignedJWT;
import java.lang.reflect.Type;
import java.math.BigInteger;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.UnrecoverableEntryException;
import java.security.cert.Certificate;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import lombok.NonNull;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public abstract class AbstractDevicePopManager implements IDevicePopManager {
    private static final String ANDROID_KEYSTORE = "AndroidKeyStore";
    public static final String DEFAULT_KEYSTORE_ENTRY_ALIAS = "microsoft-device-pop";
    private static final String PRIVATE_KEY_NOT_FOUND = "Not an instance of a PrivateKeyEntry";
    private static final int RSA_KEY_SIZE = 2048;
    public static final String STRONG_BOX_UNAVAILABLE_EXCEPTION = "StrongBoxUnavailableException";
    private static final String TAG = "AbstractDevicePopManager";
    protected final IKeyStoreKeyManager<KeyStore.PrivateKeyEntry> mKeyManager;
    private static final Charset UTF8 = Charset.forName("UTF-8");
    public static final Type MAP_STRING_STRING_TYPE = a.getParameterized(Map.class, String.class, String.class).getType();
    public static final Gson GSON = new Gson();
    private static final ExecutorService sThreadExecutor = Executors.newFixedThreadPool(5);
    private static final CodeMarkerManager sCodeMarkerManager = CodeMarkerManager.getInstance();

    /* renamed from: com.microsoft.identity.common.java.platform.AbstractDevicePopManager$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass1 implements Runnable {
        final /* synthetic */ TaskCompletedCallbackWithError val$callback;

        AnonymousClass1(TaskCompletedCallbackWithError taskCompletedCallbackWithError) {
            this.val$callback = taskCompletedCallbackWithError;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.val$callback.onTaskCompleted(AbstractDevicePopManager.this.generateAsymmetricKey());
            } catch (ClientException e10) {
                this.val$callback.onError(e10);
            }
        }
    }

    /* renamed from: com.microsoft.identity.common.java.platform.AbstractDevicePopManager$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    class AnonymousClass2 implements TaskCompletedCallbackWithError<String, ClientException> {
        final /* synthetic */ ClientException[] val$errorResult;
        final /* synthetic */ CountDownLatch val$latch;
        final /* synthetic */ String[] val$result;

        AnonymousClass2(String[] strArr, CountDownLatch countDownLatch, ClientException[] clientExceptionArr) {
            this.val$result = strArr;
            this.val$latch = countDownLatch;
            this.val$errorResult = clientExceptionArr;
        }

        @Override // com.microsoft.identity.common.java.util.TaskCompletedCallbackWithError
        public void onError(@NonNull ClientException clientException) {
            if (clientException != null) {
                this.val$errorResult[0] = clientException;
                this.val$latch.countDown();
                return;
            }
            throw new NullPointerException("error is marked non-null but is null");
        }

        @Override // com.microsoft.identity.common.java.util.TaskCompletedCallback
        public void onTaskCompleted(@NonNull String str) {
            if (str != null) {
                this.val$result[0] = str;
                this.val$latch.countDown();
                return;
            }
            throw new NullPointerException("reqCnf is marked non-null but is null");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.microsoft.identity.common.java.platform.AbstractDevicePopManager$3  reason: invalid class name */
    /* loaded from: classes4.dex */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ TaskCompletedCallbackWithError val$callback;
        final /* synthetic */ String val$methodTag;

        AnonymousClass3(TaskCompletedCallbackWithError taskCompletedCallbackWithError, String str) {
            this.val$callback = taskCompletedCallbackWithError;
            this.val$methodTag = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            String str;
            try {
                this.val$callback.onTaskCompleted(AbstractDevicePopManager.getReqCnfForRsaKey(AbstractKeyStoreKeyManager.getRsaKeyForKeyPair(AbstractKeyStoreKeyManager.getKeyPairForEntry(AbstractDevicePopManager.this.mKeyManager.getEntry()))));
            } catch (JOSEException e10) {
                e = e10;
                str = ClientException.THUMBPRINT_COMPUTATION_FAILURE;
                ClientException clientException = new ClientException(str, e.getMessage(), e);
                Logger.error(this.val$methodTag, clientException.getMessage(), clientException);
                this.val$callback.onError(clientException);
            } catch (KeyStoreException e11) {
                e = e11;
                str = ClientException.KEYSTORE_NOT_INITIALIZED;
                ClientException clientException2 = new ClientException(str, e.getMessage(), e);
                Logger.error(this.val$methodTag, clientException2.getMessage(), clientException2);
                this.val$callback.onError(clientException2);
            } catch (NoSuchAlgorithmException e12) {
                e = e12;
                str = "no_such_algorithm";
                ClientException clientException22 = new ClientException(str, e.getMessage(), e);
                Logger.error(this.val$methodTag, clientException22.getMessage(), clientException22);
                this.val$callback.onError(clientException22);
            } catch (UnrecoverableEntryException e13) {
                e = e13;
                str = ClientException.INVALID_PROTECTION_PARAMS;
                ClientException clientException222 = new ClientException(str, e.getMessage(), e);
                Logger.error(this.val$methodTag, clientException222.getMessage(), clientException222);
                this.val$callback.onError(clientException222);
            } catch (JSONException e14) {
                e = e14;
                str = ClientException.JSON_CONSTRUCTION_FAILED;
                ClientException clientException2222 = new ClientException(str, e.getMessage(), e);
                Logger.error(this.val$methodTag, clientException2222.getMessage(), clientException2222);
                this.val$callback.onError(clientException2222);
            }
        }
    }

    /* renamed from: com.microsoft.identity.common.java.platform.AbstractDevicePopManager$4  reason: invalid class name */
    /* loaded from: classes4.dex */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$microsoft$identity$common$java$crypto$IDevicePopManager$PublicKeyFormat;

        static {
            int[] iArr = new int[IDevicePopManager.PublicKeyFormat.values().length];
            $SwitchMap$com$microsoft$identity$common$java$crypto$IDevicePopManager$PublicKeyFormat = iArr;
            try {
                iArr[IDevicePopManager.PublicKeyFormat.X_509_SubjectPublicKeyInfo_ASN_1.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$microsoft$identity$common$java$crypto$IDevicePopManager$PublicKeyFormat[IDevicePopManager.PublicKeyFormat.JWK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes4.dex */
    protected static final class CertificateProperties {
        public static final int CERTIFICATE_VALIDITY_YEARS = 99;
        public static final String COMMON_NAME = "CN=device-pop";
        public static final String COUNTRY = "US";
        public static final String ORGANIZATION_NAME = "Microsoft Corporation";
        public static final String ORGANIZATION_UNIT = "Identity";
        public static final BigInteger SERIAL_NUMBER = BigInteger.ONE;

        protected CertificateProperties() {
        }
    }

    /* loaded from: classes4.dex */
    protected static final class KeyPairGeneratorAlgorithms {
        public static final String RSA = "RSA";

        protected KeyPairGeneratorAlgorithms() {
        }
    }

    /* loaded from: classes4.dex */
    private static final class SignedHttpRequestJwtClaims {
        private static final String ACCESS_TOKEN = "at";
        private static final String CLIENT_CLAIMS = "client_claims";
        private static final String CNF = "cnf";
        private static final String HTTP_HOST = "u";
        private static final String HTTP_METHOD = "m";
        private static final String HTTP_PATH = "p";
        public static final String JWK = "jwk";
        private static final String NONCE = "nonce";
        private static final String TIMESTAMP = "ts";

        private SignedHttpRequestJwtClaims() {
        }
    }

    public AbstractDevicePopManager(@NonNull IKeyStoreKeyManager<KeyStore.PrivateKeyEntry> iKeyStoreKeyManager) {
        if (iKeyStoreKeyManager != null) {
            this.mKeyManager = iKeyStoreKeyManager;
            return;
        }
        throw new NullPointerException("keyManager is marked non-null but is null");
    }

    private static String base64UrlEncode(@NonNull String str) {
        if (str != null) {
            return gj.a.f(str.getBytes(UTF8), 11);
        }
        throw new NullPointerException("input is marked non-null but is null");
    }

    private Map<String, Object> getDevicePopJwkMinifiedJson() {
        Map<String, Object> jSONObject = AbstractKeyStoreKeyManager.getRsaKeyForKeyPair(AbstractKeyStoreKeyManager.getKeyPairForEntry(this.mKeyManager.getEntry())).toPublicJWK().toJSONObject();
        HashMap hashMap = new HashMap();
        hashMap.put(SignedHttpRequestJwtClaims.JWK, jSONObject);
        return hashMap;
    }

    @NonNull
    private String getJwkPublicKey() {
        String str;
        String str2 = TAG + ":getJwkPublicKey";
        try {
            return GSON.y(getDevicePopJwkMinifiedJson().get(SignedHttpRequestJwtClaims.JWK), MAP_STRING_STRING_TYPE);
        } catch (KeyStoreException e10) {
            e = e10;
            str = ClientException.KEYSTORE_NOT_INITIALIZED;
            ClientException clientException = new ClientException(str, e.getMessage(), e);
            Logger.error(str2, clientException.getMessage(), clientException);
            throw clientException;
        } catch (NoSuchAlgorithmException e11) {
            e = e11;
            str = "no_such_algorithm";
            ClientException clientException2 = new ClientException(str, e.getMessage(), e);
            Logger.error(str2, clientException2.getMessage(), clientException2);
            throw clientException2;
        } catch (UnrecoverableEntryException e12) {
            e = e12;
            str = ClientException.INVALID_PROTECTION_PARAMS;
            ClientException clientException22 = new ClientException(str, e.getMessage(), e);
            Logger.error(str2, clientException22.getMessage(), clientException22);
            throw clientException22;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static Date getNow(@NonNull Calendar calendar) {
        if (calendar != null) {
            return calendar.getTime();
        }
        throw new NullPointerException("calendar is marked non-null but is null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getReqCnfForRsaKey(@NonNull RSAKey rSAKey) {
        if (rSAKey != null) {
            return base64UrlEncode(new JSONObject().put("kid", AbstractKeyStoreKeyManager.getThumbprintForRsaKey(rSAKey)).toString());
        }
        throw new NullPointerException("rsaKey is marked non-null but is null");
    }

    private String getX509SubjectPublicKeyInfo() {
        String str;
        String str2 = TAG + ":getX509SubjectPublicKeyInfo";
        try {
            return new String(gj.a.d(AbstractKeyStoreKeyManager.getKeyPairForEntry(this.mKeyManager.getEntry()).getPublic().getEncoded(), 0), AuthenticationConstants.CHARSET_UTF8);
        } catch (KeyStoreException e10) {
            e = e10;
            str = ClientException.KEYSTORE_NOT_INITIALIZED;
            ClientException clientException = new ClientException(str, e.getMessage(), e);
            Logger.error(str2, clientException.getMessage(), clientException);
            throw clientException;
        } catch (NoSuchAlgorithmException e11) {
            e = e11;
            str = "no_such_algorithm";
            ClientException clientException2 = new ClientException(str, e.getMessage(), e);
            Logger.error(str2, clientException2.getMessage(), clientException2);
            throw clientException2;
        } catch (UnrecoverableEntryException e12) {
            e = e12;
            str = ClientException.INVALID_PROTECTION_PARAMS;
            ClientException clientException22 = new ClientException(str, e.getMessage(), e);
            Logger.error(str2, clientException22.getMessage(), clientException22);
            throw clientException22;
        }
    }

    private String mintSignedHttpRequestInternal(String str, long j10, @NonNull URL url, String str2, String str3, String str4) {
        String str5;
        if (url != null) {
            String str6 = TAG + ":mintSignedHttpRequestInternal";
            try {
                JWTClaimsSet.Builder builder = new JWTClaimsSet.Builder();
                if (!StringUtil.isNullOrEmpty(str2)) {
                    builder.claim("at", str2);
                }
                builder.claim("ts", Long.valueOf(j10));
                builder.claim("u", url.getAuthority());
                builder.claim("cnf", getDevicePopJwkMinifiedJson());
                if (!StringUtil.isNullOrEmpty(url.getPath())) {
                    builder.claim("p", url.getPath());
                }
                if (!StringUtil.isNullOrEmpty(str)) {
                    builder.claim("m", str);
                }
                if (!StringUtil.isNullOrEmpty(str3)) {
                    builder.claim("nonce", str3);
                }
                if (!StringUtil.isNullOrEmpty(str4)) {
                    builder.claim(PopAuthenticationSchemeInternal.SerializedNames.CLIENT_CLAIMS, str4);
                }
                JWTClaimsSet build = builder.build();
                RSASSASigner rSASSASigner = new RSASSASigner(this.mKeyManager.getEntry().getPrivateKey());
                SignedJWT signedJWT = new SignedJWT(new JWSHeader.Builder(JWSAlgorithm.RS256).keyID(getAsymmetricKeyThumbprint()).build(), build);
                signedJWT.sign(rSASSASigner);
                return signedJWT.serialize();
            } catch (JOSEException e10) {
                e = e10;
                str5 = ClientException.JWT_SIGNING_FAILURE;
                performCleanupIfMintShrFails(e);
                ClientException clientException = new ClientException(str5, e.getMessage(), e);
                Logger.error(str6, clientException.getMessage(), clientException);
                throw clientException;
            } catch (KeyStoreException e11) {
                e = e11;
                str5 = ClientException.KEYSTORE_NOT_INITIALIZED;
                performCleanupIfMintShrFails(e);
                ClientException clientException2 = new ClientException(str5, e.getMessage(), e);
                Logger.error(str6, clientException2.getMessage(), clientException2);
                throw clientException2;
            } catch (NoSuchAlgorithmException e12) {
                e = e12;
                str5 = "no_such_algorithm";
                performCleanupIfMintShrFails(e);
                ClientException clientException22 = new ClientException(str5, e.getMessage(), e);
                Logger.error(str6, clientException22.getMessage(), clientException22);
                throw clientException22;
            } catch (UnrecoverableEntryException e13) {
                e = e13;
                str5 = ClientException.INVALID_PROTECTION_PARAMS;
                performCleanupIfMintShrFails(e);
                ClientException clientException222 = new ClientException(str5, e.getMessage(), e);
                Logger.error(str6, clientException222.getMessage(), clientException222);
                throw clientException222;
            }
        }
        throw new NullPointerException("requestUrl is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager
    public boolean asymmetricKeyExists() {
        return this.mKeyManager.exists();
    }

    @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager
    public boolean clearAsymmetricKey() {
        return this.mKeyManager.clear();
    }

    @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager
    public String decrypt(@NonNull IDevicePopManager.Cipher cipher, @NonNull String str) {
        if (cipher != null) {
            if (str != null) {
                return new String(decrypt(cipher, gj.a.a(str, 3)), UTF8);
            }
            throw new NullPointerException("ciphertext is marked non-null but is null");
        }
        throw new NullPointerException("cipher is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager
    public String encrypt(@NonNull IDevicePopManager.Cipher cipher, @NonNull String str) {
        if (cipher != null) {
            if (str != null) {
                return gj.a.f(encrypt(cipher, str.getBytes(UTF8)), 3);
            }
            throw new NullPointerException("plaintext is marked non-null but is null");
        }
        throw new NullPointerException("cipher is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager
    public void generateAsymmetricKey(@NonNull TaskCompletedCallbackWithError<String, ClientException> taskCompletedCallbackWithError) {
        if (taskCompletedCallbackWithError != null) {
            sThreadExecutor.submit(new AnonymousClass1(taskCompletedCallbackWithError));
            return;
        }
        throw new NullPointerException("callback is marked non-null but is null");
    }

    public abstract KeyPair generateNewRsaKeyPair(int i10);

    @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager
    public Date getAsymmetricKeyCreationDate() {
        return this.mKeyManager.getCreationDate();
    }

    @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager
    public String getAsymmetricKeyThumbprint() {
        return new String(this.mKeyManager.getThumbprint(), UTF8);
    }

    @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager
    public Certificate[] getCertificateChain() {
        return this.mKeyManager.getCertificateChain();
    }

    @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager
    public IKeyStoreKeyManager<KeyStore.PrivateKeyEntry> getKeyManager() {
        return this.mKeyManager;
    }

    @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager
    @NonNull
    public String getPublicKey(@NonNull IDevicePopManager.PublicKeyFormat publicKeyFormat) {
        if (publicKeyFormat != null) {
            String str = TAG + ":getPublicKey";
            int i10 = AnonymousClass4.$SwitchMap$com$microsoft$identity$common$java$crypto$IDevicePopManager$PublicKeyFormat[publicKeyFormat.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    return getJwkPublicKey();
                }
                String str2 = "Unrecognized or unsupported key format: " + publicKeyFormat;
                ClientException clientException = new ClientException(ClientException.UNKNOWN_EXPORT_FORMAT, str2);
                Logger.error(str, str2, clientException);
                throw clientException;
            }
            return getX509SubjectPublicKeyInfo();
        }
        throw new NullPointerException("format is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager
    public String getRequestConfirmation() {
        String str = TAG + ":getRequestConfirmation";
        CountDownLatch countDownLatch = new CountDownLatch(1);
        String[] strArr = new String[1];
        ClientException[] clientExceptionArr = new ClientException[1];
        getRequestConfirmation(new AnonymousClass2(strArr, countDownLatch, clientExceptionArr));
        try {
            countDownLatch.await();
            String str2 = strArr[0];
            if (str2 != null) {
                return str2;
            }
            throw clientExceptionArr[0];
        } catch (InterruptedException e10) {
            Logger.error(str, "Interrupted while waiting on callback.", e10);
            throw new ClientException(ClientException.INTERRUPTED_OPERATION, e10.getMessage(), e10);
        }
    }

    @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager
    public SecureHardwareState getSecureHardwareState() {
        String str;
        String str2 = TAG + ":getSecureHardwareState";
        try {
            return getSecureHardwareState(AbstractKeyStoreKeyManager.getKeyPairForEntry(this.mKeyManager.getEntry()));
        } catch (KeyStoreException e10) {
            e = e10;
            str = ClientException.KEYSTORE_NOT_INITIALIZED;
            ClientException clientException = new ClientException(str, e.getMessage(), e);
            Logger.error(str2, str, e);
            throw clientException;
        } catch (NoSuchAlgorithmException e11) {
            e = e11;
            str = "no_such_algorithm";
            ClientException clientException2 = new ClientException(str, e.getMessage(), e);
            Logger.error(str2, str, e);
            throw clientException2;
        } catch (UnrecoverableEntryException e12) {
            e = e12;
            str = ClientException.INVALID_PROTECTION_PARAMS;
            ClientException clientException22 = new ClientException(str, e.getMessage(), e);
            Logger.error(str2, str, e);
            throw clientException22;
        }
    }

    protected abstract SecureHardwareState getSecureHardwareState(@NonNull KeyPair keyPair);

    @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager
    public String mintSignedAccessToken(String str, long j10, @NonNull URL url, @NonNull String str2, String str3) {
        if (url != null) {
            if (str2 != null) {
                return mintSignedAccessToken(str, j10, url, str2, str3, null);
            }
            throw new NullPointerException("accessToken is marked non-null but is null");
        }
        throw new NullPointerException("requestUrl is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager
    public String mintSignedHttpRequest(String str, long j10, @NonNull URL url, String str2, String str3) {
        if (url != null) {
            return mintSignedHttpRequestInternal(str, j10, url, null, str2, str3);
        }
        throw new NullPointerException("requestUrl is marked non-null but is null");
    }

    protected abstract void performCleanupIfMintShrFails(@NonNull Exception exc);

    @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager
    @NonNull
    public String sign(@NonNull SigningAlgorithm signingAlgorithm, @NonNull String str) {
        if (signingAlgorithm != null) {
            if (str != null) {
                return gj.a.f(sign(signingAlgorithm, str.getBytes(UTF8)), 2);
            }
            throw new NullPointerException("input is marked non-null but is null");
        }
        throw new NullPointerException("alg is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager
    public boolean verify(@NonNull SigningAlgorithm signingAlgorithm, @NonNull String str, @NonNull String str2) {
        if (signingAlgorithm != null) {
            if (str != null) {
                if (str2 != null) {
                    return verify(signingAlgorithm, str.getBytes(UTF8), gj.a.a(str2, 2));
                }
                throw new NullPointerException("signatureStr is marked non-null but is null");
            }
            throw new NullPointerException("plainText is marked non-null but is null");
        }
        throw new NullPointerException("alg is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager
    public boolean asymmetricKeyExists(@NonNull String str) {
        if (str != null) {
            return this.mKeyManager.hasThumbprint(str.getBytes(UTF8));
        }
        throw new NullPointerException("thumbprint is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager
    public String generateAsymmetricKey() {
        String str;
        String str2 = TAG + ":generateAsymmetricKey";
        try {
            CodeMarkerManager codeMarkerManager = sCodeMarkerManager;
            codeMarkerManager.markCode(PerfConstants.CodeMarkerConstants.GENERATE_AT_POP_ASYMMETRIC_KEYPAIR_START);
            String thumbprintForRsaKey = AbstractKeyStoreKeyManager.getThumbprintForRsaKey(AbstractKeyStoreKeyManager.getRsaKeyForKeyPair(generateNewRsaKeyPair(2048)));
            codeMarkerManager.markCode(PerfConstants.CodeMarkerConstants.GENERATE_AT_POP_ASYMMETRIC_KEYPAIR_END);
            return thumbprintForRsaKey;
        } catch (JOSEException e10) {
            e = e10;
            str = ClientException.THUMBPRINT_COMPUTATION_FAILURE;
            sCodeMarkerManager.markCode(PerfConstants.CodeMarkerConstants.GENERATE_AT_POP_ASYMMETRIC_KEYPAIR_END);
            ClientException clientException = new ClientException(str, e.getMessage(), e);
            Logger.error(str2, clientException.getMessage(), clientException);
            throw clientException;
        } catch (UnsupportedOperationException e11) {
            e = e11;
            str = ClientException.BAD_KEY_SIZE;
            sCodeMarkerManager.markCode(PerfConstants.CodeMarkerConstants.GENERATE_AT_POP_ASYMMETRIC_KEYPAIR_END);
            ClientException clientException2 = new ClientException(str, e.getMessage(), e);
            Logger.error(str2, clientException2.getMessage(), clientException2);
            throw clientException2;
        } catch (InvalidAlgorithmParameterException e12) {
            e = e12;
            str = ClientException.INVALID_ALG;
            sCodeMarkerManager.markCode(PerfConstants.CodeMarkerConstants.GENERATE_AT_POP_ASYMMETRIC_KEYPAIR_END);
            ClientException clientException22 = new ClientException(str, e.getMessage(), e);
            Logger.error(str2, clientException22.getMessage(), clientException22);
            throw clientException22;
        } catch (KeyStoreException e13) {
            e = e13;
            str = ClientException.KEYSTORE_NOT_INITIALIZED;
            sCodeMarkerManager.markCode(PerfConstants.CodeMarkerConstants.GENERATE_AT_POP_ASYMMETRIC_KEYPAIR_END);
            ClientException clientException222 = new ClientException(str, e.getMessage(), e);
            Logger.error(str2, clientException222.getMessage(), clientException222);
            throw clientException222;
        } catch (NoSuchAlgorithmException e14) {
            e = e14;
            str = "no_such_algorithm";
            sCodeMarkerManager.markCode(PerfConstants.CodeMarkerConstants.GENERATE_AT_POP_ASYMMETRIC_KEYPAIR_END);
            ClientException clientException2222 = new ClientException(str, e.getMessage(), e);
            Logger.error(str2, clientException2222.getMessage(), clientException2222);
            throw clientException2222;
        } catch (NoSuchProviderException e15) {
            e = e15;
            str = ClientException.ANDROID_KEYSTORE_UNAVAILABLE;
            sCodeMarkerManager.markCode(PerfConstants.CodeMarkerConstants.GENERATE_AT_POP_ASYMMETRIC_KEYPAIR_END);
            ClientException clientException22222 = new ClientException(str, e.getMessage(), e);
            Logger.error(str2, clientException22222.getMessage(), clientException22222);
            throw clientException22222;
        } catch (Throwable th2) {
            sCodeMarkerManager.markCode(PerfConstants.CodeMarkerConstants.GENERATE_AT_POP_ASYMMETRIC_KEYPAIR_END);
            throw th2;
        }
    }

    @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager
    public byte[] decrypt(@NonNull IDevicePopManager.Cipher cipher, byte[] bArr) {
        String str = "no_such_algorithm";
        if (cipher != null) {
            String str2 = TAG + ":decrypt";
            try {
                PrivateKey privateKey = this.mKeyManager.getEntry().getPrivateKey();
                Cipher cipher2 = Cipher.getInstance(cipher.toString());
                if (cipher.getParameters() != null) {
                    cipher2.init(2, privateKey, cipher.getParameters());
                } else {
                    cipher2.init(2, privateKey);
                }
                return cipher2.doFinal(bArr);
            } catch (InvalidAlgorithmParameterException e10) {
                e = e10;
                str = ClientException.INVALID_ALG_PARAMETER;
                ClientException clientException = new ClientException(str, e.getMessage(), e);
                Logger.error(str2, str, e);
                throw clientException;
            } catch (InvalidKeyException e11) {
                e = e11;
                str = ClientException.INVALID_KEY;
                ClientException clientException2 = new ClientException(str, e.getMessage(), e);
                Logger.error(str2, str, e);
                throw clientException2;
            } catch (KeyStoreException e12) {
                e = e12;
                str = ClientException.KEYSTORE_NOT_INITIALIZED;
                ClientException clientException22 = new ClientException(str, e.getMessage(), e);
                Logger.error(str2, str, e);
                throw clientException22;
            } catch (NoSuchAlgorithmException e13) {
                e = e13;
                ClientException clientException222 = new ClientException(str, e.getMessage(), e);
                Logger.error(str2, str, e);
                throw clientException222;
            } catch (UnrecoverableEntryException e14) {
                e = e14;
                str = ClientException.INVALID_PROTECTION_PARAMS;
                ClientException clientException2222 = new ClientException(str, e.getMessage(), e);
                Logger.error(str2, str, e);
                throw clientException2222;
            } catch (BadPaddingException e15) {
                e = e15;
                str = ClientException.BAD_PADDING;
                ClientException clientException22222 = new ClientException(str, e.getMessage(), e);
                Logger.error(str2, str, e);
                throw clientException22222;
            } catch (IllegalBlockSizeException e16) {
                e = e16;
                str = ClientException.INVALID_BLOCK_SIZE;
                ClientException clientException222222 = new ClientException(str, e.getMessage(), e);
                Logger.error(str2, str, e);
                throw clientException222222;
            } catch (NoSuchPaddingException e17) {
                e = e17;
                ClientException clientException2222222 = new ClientException(str, e.getMessage(), e);
                Logger.error(str2, str, e);
                throw clientException2222222;
            }
        }
        throw new NullPointerException("cipher is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager
    public byte[] encrypt(@NonNull IDevicePopManager.Cipher cipher, @NonNull byte[] bArr) {
        String str;
        if (cipher != null) {
            if (bArr != null) {
                String str2 = TAG + ":encrypt";
                try {
                    PublicKey publicKey = this.mKeyManager.getEntry().getCertificate().getPublicKey();
                    Cipher cipher2 = Cipher.getInstance(cipher.toString());
                    if (cipher.getParameters() != null) {
                        cipher2.init(1, publicKey, cipher.getParameters());
                    } else {
                        cipher2.init(1, publicKey);
                    }
                    return cipher2.doFinal(bArr);
                } catch (InvalidAlgorithmParameterException e10) {
                    e = e10;
                    str = ClientException.INVALID_ALG_PARAMETER;
                    ClientException clientException = new ClientException(str, e.getMessage(), e);
                    Logger.error(str2, str, e);
                    throw clientException;
                } catch (InvalidKeyException e11) {
                    e = e11;
                    str = ClientException.INVALID_KEY;
                    ClientException clientException2 = new ClientException(str, e.getMessage(), e);
                    Logger.error(str2, str, e);
                    throw clientException2;
                } catch (KeyStoreException e12) {
                    e = e12;
                    str = ClientException.KEYSTORE_NOT_INITIALIZED;
                    ClientException clientException22 = new ClientException(str, e.getMessage(), e);
                    Logger.error(str2, str, e);
                    throw clientException22;
                } catch (NoSuchAlgorithmException e13) {
                    e = e13;
                    str = "no_such_algorithm";
                    ClientException clientException222 = new ClientException(str, e.getMessage(), e);
                    Logger.error(str2, str, e);
                    throw clientException222;
                } catch (UnrecoverableEntryException e14) {
                    e = e14;
                    str = ClientException.INVALID_PROTECTION_PARAMS;
                    ClientException clientException2222 = new ClientException(str, e.getMessage(), e);
                    Logger.error(str2, str, e);
                    throw clientException2222;
                } catch (BadPaddingException e15) {
                    e = e15;
                    str = ClientException.BAD_PADDING;
                    ClientException clientException22222 = new ClientException(str, e.getMessage(), e);
                    Logger.error(str2, str, e);
                    throw clientException22222;
                } catch (IllegalBlockSizeException e16) {
                    e = e16;
                    str = ClientException.INVALID_BLOCK_SIZE;
                    ClientException clientException222222 = new ClientException(str, e.getMessage(), e);
                    Logger.error(str2, str, e);
                    throw clientException222222;
                } catch (NoSuchPaddingException e17) {
                    e = e17;
                    str = ClientException.NO_SUCH_PADDING;
                    ClientException clientException2222222 = new ClientException(str, e.getMessage(), e);
                    Logger.error(str2, str, e);
                    throw clientException2222222;
                }
            }
            throw new NullPointerException("plaintext is marked non-null but is null");
        }
        throw new NullPointerException("cipher is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager
    public String mintSignedAccessToken(String str, long j10, @NonNull URL url, @NonNull String str2, String str3, String str4) {
        if (url != null) {
            if (str2 != null) {
                return mintSignedHttpRequestInternal(str, j10, url, str2, str3, str4);
            }
            throw new NullPointerException("accessToken is marked non-null but is null");
        }
        throw new NullPointerException("requestUrl is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager
    public byte[] sign(@NonNull SigningAlgorithm signingAlgorithm, @NonNull byte[] bArr) {
        String str;
        if (signingAlgorithm != null) {
            if (bArr != null) {
                String str2 = TAG + ":sign";
                try {
                    KeyStore.PrivateKeyEntry entry = this.mKeyManager.getEntry();
                    if (entry instanceof KeyStore.PrivateKeyEntry) {
                        Signature signature = Signature.getInstance(signingAlgorithm.toString());
                        signature.initSign(entry.getPrivateKey());
                        signature.update(bArr);
                        return signature.sign();
                    }
                    Logger.warn(str2, PRIVATE_KEY_NOT_FOUND);
                    throw new ClientException(ClientException.INVALID_KEY_MISSING);
                } catch (InvalidKeyException e10) {
                    e = e10;
                    str = ClientException.INVALID_KEY;
                    ClientException clientException = new ClientException(str, e.getMessage(), e);
                    Logger.error(str2, clientException.getMessage(), clientException);
                    throw clientException;
                } catch (KeyStoreException e11) {
                    e = e11;
                    str = ClientException.KEYSTORE_NOT_INITIALIZED;
                    ClientException clientException2 = new ClientException(str, e.getMessage(), e);
                    Logger.error(str2, clientException2.getMessage(), clientException2);
                    throw clientException2;
                } catch (NoSuchAlgorithmException e12) {
                    e = e12;
                    str = "no_such_algorithm";
                    ClientException clientException22 = new ClientException(str, e.getMessage(), e);
                    Logger.error(str2, clientException22.getMessage(), clientException22);
                    throw clientException22;
                } catch (SignatureException e13) {
                    e = e13;
                    str = ClientException.SIGNING_FAILURE;
                    ClientException clientException222 = new ClientException(str, e.getMessage(), e);
                    Logger.error(str2, clientException222.getMessage(), clientException222);
                    throw clientException222;
                } catch (UnrecoverableEntryException e14) {
                    e = e14;
                    str = ClientException.INVALID_PROTECTION_PARAMS;
                    ClientException clientException2222 = new ClientException(str, e.getMessage(), e);
                    Logger.error(str2, clientException2222.getMessage(), clientException2222);
                    throw clientException2222;
                }
            }
            throw new NullPointerException("inputBytesToSign is marked non-null but is null");
        }
        throw new NullPointerException("alg is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager
    public boolean verify(@NonNull SigningAlgorithm signingAlgorithm, @NonNull byte[] bArr, @NonNull byte[] bArr2) {
        String str;
        if (signingAlgorithm != null) {
            if (bArr != null) {
                if (bArr2 != null) {
                    String str2 = TAG + ":verify";
                    try {
                        KeyStore.PrivateKeyEntry entry = this.mKeyManager.getEntry();
                        if (entry == null) {
                            Logger.warn(str2, PRIVATE_KEY_NOT_FOUND);
                            return false;
                        }
                        Signature signature = Signature.getInstance(signingAlgorithm.toString());
                        signature.initVerify(entry.getCertificate());
                        signature.update(bArr);
                        return signature.verify(bArr2);
                    } catch (InvalidKeyException e10) {
                        e = e10;
                        str = ClientException.INVALID_KEY;
                        Logger.error(str2, str, e);
                        return false;
                    } catch (KeyStoreException e11) {
                        e = e11;
                        str = ClientException.KEYSTORE_NOT_INITIALIZED;
                        Logger.error(str2, str, e);
                        return false;
                    } catch (NoSuchAlgorithmException e12) {
                        e = e12;
                        str = "no_such_algorithm";
                        Logger.error(str2, str, e);
                        return false;
                    } catch (SignatureException e13) {
                        e = e13;
                        str = ClientException.SIGNING_FAILURE;
                        Logger.error(str2, str, e);
                        return false;
                    } catch (UnrecoverableEntryException e14) {
                        e = e14;
                        str = ClientException.INVALID_PROTECTION_PARAMS;
                        Logger.error(str2, str, e);
                        return false;
                    }
                }
                throw new NullPointerException("signatureBytes is marked non-null but is null");
            }
            throw new NullPointerException("inputBytesToVerify is marked non-null but is null");
        }
        throw new NullPointerException("alg is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager
    public void getRequestConfirmation(@NonNull TaskCompletedCallbackWithError<String, ClientException> taskCompletedCallbackWithError) {
        if (taskCompletedCallbackWithError != null) {
            sThreadExecutor.submit(new AnonymousClass3(taskCompletedCallbackWithError, TAG + ":getRequestConfirmation"));
            return;
        }
        throw new NullPointerException("callback is marked non-null but is null");
    }

    @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager
    public PublicKey getPublicKey() {
        return this.mKeyManager.getEntry().getCertificate().getPublicKey();
    }
}
