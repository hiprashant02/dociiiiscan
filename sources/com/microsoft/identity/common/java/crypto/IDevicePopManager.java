package com.microsoft.identity.common.java.crypto;

import com.ironsource.hk;
import com.microsoft.identity.common.java.crypto.AsymmetricAlgorithm;
import com.microsoft.identity.common.java.crypto.key.KeyUtil;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.util.TaskCompletedCallbackWithError;
import java.net.URL;
import java.security.KeyStore;
import java.security.PublicKey;
import java.security.cert.Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.MGF1ParameterSpec;
import java.util.Date;
import javax.crypto.spec.OAEPParameterSpec;
import javax.crypto.spec.PSource;
import lombok.NonNull;
/* loaded from: classes4.dex */
public interface IDevicePopManager {
    public static final String MGF_1 = "MGF1";
    public static final String SHA_1 = "SHA-1";

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes4.dex */
    public static class Cipher implements AsymmetricAlgorithm {
        private static final /* synthetic */ Cipher[] $VALUES;
        public static final Cipher RSA_ECB_OAEPWithSHA_1AndMGF1Padding;
        public static final Cipher RSA_ECB_OAEPWithSHA_256AndMGF1Padding;
        public static final Cipher RSA_ECB_PKCS1_PADDING;
        public static final Cipher RSA_NONE_OAEPWithSHA_1AndMGF1Padding;
        private final String mValue;

        /* renamed from: com.microsoft.identity.common.java.crypto.IDevicePopManager$Cipher$1  reason: invalid class name */
        /* loaded from: classes4.dex */
        enum AnonymousClass1 extends Cipher {
            AnonymousClass1(String str, int i10, String str2) {
                super(str, i10, str2);
            }

            @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager.Cipher
            public AlgorithmParameterSpec getParameters() {
                return new OAEPParameterSpec(IDevicePopManager.SHA_1, IDevicePopManager.MGF_1, new MGF1ParameterSpec(IDevicePopManager.SHA_1), PSource.PSpecified.DEFAULT);
            }
        }

        /* renamed from: com.microsoft.identity.common.java.crypto.IDevicePopManager$Cipher$2  reason: invalid class name */
        /* loaded from: classes4.dex */
        enum AnonymousClass2 extends Cipher {
            AnonymousClass2(String str, int i10, String str2) {
                super(str, i10, str2);
            }

            @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager.Cipher
            public AlgorithmParameterSpec getParameters() {
                return new OAEPParameterSpec(IDevicePopManager.SHA_1, IDevicePopManager.MGF_1, new MGF1ParameterSpec(IDevicePopManager.SHA_1), PSource.PSpecified.DEFAULT);
            }
        }

        /* renamed from: com.microsoft.identity.common.java.crypto.IDevicePopManager$Cipher$3  reason: invalid class name */
        /* loaded from: classes4.dex */
        enum AnonymousClass3 extends Cipher {
            AnonymousClass3(String str, int i10, String str2) {
                super(str, i10, str2);
            }

            @Override // com.microsoft.identity.common.java.crypto.IDevicePopManager.Cipher
            public AlgorithmParameterSpec getParameters() {
                return new OAEPParameterSpec(KeyUtil.HMAC_KEY_HASH_ALGORITHM, IDevicePopManager.MGF_1, new MGF1ParameterSpec(IDevicePopManager.SHA_1), PSource.PSpecified.DEFAULT);
            }
        }

        static {
            Cipher cipher = new Cipher("RSA_ECB_PKCS1_PADDING", 0, hk.f24672b);
            RSA_ECB_PKCS1_PADDING = cipher;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1("RSA_NONE_OAEPWithSHA_1AndMGF1Padding", 1, "RSA/NONE/OAEPWithSHA-1AndMGF1Padding");
            RSA_NONE_OAEPWithSHA_1AndMGF1Padding = anonymousClass1;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2("RSA_ECB_OAEPWithSHA_1AndMGF1Padding", 2, "RSA/ECB/OAEPWithSHA-1AndMGF1Padding");
            RSA_ECB_OAEPWithSHA_1AndMGF1Padding = anonymousClass2;
            AnonymousClass3 anonymousClass3 = new AnonymousClass3("RSA_ECB_OAEPWithSHA_256AndMGF1Padding", 3, "RSA/ECB/OAEPWithSHA-256AndMGF1Padding");
            RSA_ECB_OAEPWithSHA_256AndMGF1Padding = anonymousClass3;
            $VALUES = new Cipher[]{cipher, anonymousClass1, anonymousClass2, anonymousClass3};
        }

        public static Cipher valueOf(String str) {
            return (Cipher) Enum.valueOf(Cipher.class, str);
        }

        public static Cipher[] values() {
            return (Cipher[]) $VALUES.clone();
        }

        public Algorithm cipherName() {
            return AsymmetricAlgorithm.Builder.of(this.mValue);
        }

        public AlgorithmParameterSpec getParameters() {
            return null;
        }

        public boolean supportsShr() {
            return true;
        }

        @Override // java.lang.Enum
        @NonNull
        public String toString() {
            return this.mValue;
        }

        private Cipher(@NonNull String str, int i10, String str2) {
            if (str2 != null) {
                this.mValue = str2;
                return;
            }
            throw new NullPointerException("value is marked non-null but is null");
        }
    }

    /* loaded from: classes4.dex */
    public enum PublicKeyFormat {
        X_509_SubjectPublicKeyInfo_ASN_1,
        JWK
    }

    boolean asymmetricKeyExists();

    boolean asymmetricKeyExists(String str);

    boolean clearAsymmetricKey();

    String decrypt(Cipher cipher, String str);

    byte[] decrypt(@NonNull Cipher cipher, byte[] bArr);

    String encrypt(Cipher cipher, String str);

    byte[] encrypt(@NonNull Cipher cipher, @NonNull byte[] bArr);

    String generateAsymmetricKey();

    void generateAsymmetricKey(TaskCompletedCallbackWithError<String, ClientException> taskCompletedCallbackWithError);

    Date getAsymmetricKeyCreationDate();

    String getAsymmetricKeyThumbprint();

    Certificate[] getCertificateChain();

    IKeyStoreKeyManager<KeyStore.PrivateKeyEntry> getKeyManager();

    String getPublicKey(PublicKeyFormat publicKeyFormat);

    PublicKey getPublicKey();

    String getRequestConfirmation();

    void getRequestConfirmation(TaskCompletedCallbackWithError<String, ClientException> taskCompletedCallbackWithError);

    SecureHardwareState getSecureHardwareState();

    String mintSignedAccessToken(String str, long j10, URL url, String str2, String str3);

    String mintSignedAccessToken(String str, long j10, URL url, String str2, String str3, String str4);

    String mintSignedHttpRequest(String str, long j10, URL url, String str2, String str3);

    String sign(SigningAlgorithm signingAlgorithm, String str);

    byte[] sign(@NonNull SigningAlgorithm signingAlgorithm, byte[] bArr);

    boolean verify(SigningAlgorithm signingAlgorithm, String str, String str2);

    boolean verify(@NonNull SigningAlgorithm signingAlgorithm, byte[] bArr, byte[] bArr2);
}
