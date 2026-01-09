package com.microsoft.identity.common.internal.platform;

import com.ironsource.hk;
import com.microsoft.identity.common.java.crypto.AsymmetricAlgorithm;
import com.microsoft.identity.common.java.crypto.CryptoSuite;
import com.microsoft.identity.common.java.crypto.IDevicePopManager;
import com.microsoft.identity.common.java.crypto.SigningAlgorithm;
import com.microsoft.identity.common.java.crypto.key.KeyUtil;
import java.security.KeyStore;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public abstract class AsymmetricCipher implements CryptoSuite {
    private static final /* synthetic */ AsymmetricCipher[] $VALUES;
    public static final AsymmetricCipher RSA_ECB_PKCS1_PADDING_HMACSHA256;
    public static final AsymmetricCipher RSA_NONE_OAEPWithSHA_1AndMGF1PaddingAndHmacSha256;

    /* renamed from: com.microsoft.identity.common.internal.platform.AsymmetricCipher$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    enum AnonymousClass1 extends AsymmetricCipher {
        AnonymousClass1(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.microsoft.identity.common.java.crypto.CryptoSuite
        public boolean isAsymmetric() {
            return true;
        }

        @Override // com.microsoft.identity.common.java.crypto.CryptoSuite
        public Class<? extends KeyStore.Entry> keyClass() {
            return KeyStore.PrivateKeyEntry.class;
        }

        @Override // com.microsoft.identity.common.java.crypto.CryptoSuite
        public int keySize() {
            return 2048;
        }

        @Override // com.microsoft.identity.common.java.crypto.CryptoSuite
        public String macName() {
            return KeyUtil.HMAC_ALGORITHM;
        }

        @Override // com.microsoft.identity.common.java.crypto.CryptoSuite
        public SigningAlgorithm signingAlgorithm() {
            return SigningAlgorithm.SHA_256_WITH_RSA;
        }

        @Override // com.microsoft.identity.common.java.crypto.CryptoSuite
        public AsymmetricAlgorithm cipher() {
            return IDevicePopManager.Cipher.RSA_NONE_OAEPWithSHA_1AndMGF1Padding;
        }
    }

    /* renamed from: com.microsoft.identity.common.internal.platform.AsymmetricCipher$2  reason: invalid class name */
    /* loaded from: classes4.dex */
    enum AnonymousClass2 extends AsymmetricCipher {
        AnonymousClass2(String str, int i10) {
            super(str, i10, null);
        }

        @Override // com.microsoft.identity.common.java.crypto.CryptoSuite
        public boolean isAsymmetric() {
            return true;
        }

        @Override // com.microsoft.identity.common.java.crypto.CryptoSuite
        public Class<? extends KeyStore.Entry> keyClass() {
            return KeyStore.PrivateKeyEntry.class;
        }

        @Override // com.microsoft.identity.common.java.crypto.CryptoSuite
        public int keySize() {
            return 2048;
        }

        @Override // com.microsoft.identity.common.java.crypto.CryptoSuite
        public String macName() {
            return KeyUtil.HMAC_ALGORITHM;
        }

        @Override // com.microsoft.identity.common.java.crypto.CryptoSuite
        public SigningAlgorithm signingAlgorithm() {
            return SigningAlgorithm.SHA_256_WITH_RSA;
        }

        @Override // com.microsoft.identity.common.java.crypto.CryptoSuite
        public AsymmetricAlgorithm cipher() {
            return AsymmetricAlgorithm.Builder.of(hk.f24672b);
        }
    }

    static {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1("RSA_NONE_OAEPWithSHA_1AndMGF1PaddingAndHmacSha256", 0);
        RSA_NONE_OAEPWithSHA_1AndMGF1PaddingAndHmacSha256 = anonymousClass1;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2("RSA_ECB_PKCS1_PADDING_HMACSHA256", 1);
        RSA_ECB_PKCS1_PADDING_HMACSHA256 = anonymousClass2;
        $VALUES = new AsymmetricCipher[]{anonymousClass1, anonymousClass2};
    }

    private AsymmetricCipher(String str, int i10) {
    }

    public static AsymmetricCipher valueOf(String str) {
        return (AsymmetricCipher) Enum.valueOf(AsymmetricCipher.class, str);
    }

    public static AsymmetricCipher[] values() {
        return (AsymmetricCipher[]) $VALUES.clone();
    }

    /* synthetic */ AsymmetricCipher(String str, int i10, AnonymousClass1 anonymousClass1) {
        this(str, i10);
    }
}
