package com.microsoft.identity.common.internal.platform;

import android.security.keystore.KeyGenParameterSpec;
import com.google.android.gms.stats.CodePackage;
import com.microsoft.identity.common.java.crypto.Algorithm;
import com.microsoft.identity.common.java.crypto.CryptoSuite;
import com.microsoft.identity.common.java.crypto.SigningAlgorithm;
import com.microsoft.identity.common.java.crypto.SymmetricAlgorithm;
import com.microsoft.identity.common.java.crypto.key.KeyUtil;
import java.security.KeyStore;
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public abstract class SymmetricCipher implements CryptoSuite {
    private static final /* synthetic */ SymmetricCipher[] $VALUES;
    public static final SymmetricCipher AES_GCM_NONE_HMACSHA256;
    int mKeySize;
    String mMacString;
    SymmetricAlgorithm mValue;

    /* renamed from: com.microsoft.identity.common.internal.platform.SymmetricCipher$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    enum AnonymousClass1 extends SymmetricCipher {
        AnonymousClass1(String str, int i10, SymmetricAlgorithm symmetricAlgorithm, String str2, int i11) {
            super(str, i10, symmetricAlgorithm, str2, i11, null);
        }

        @Override // com.microsoft.identity.common.internal.platform.SymmetricCipher
        public KeyGenParameterSpec.Builder decorateKeyGenerator(KeyGenParameterSpec.Builder builder) {
            return builder.setBlockModes(CodePackage.GCM).setEncryptionPaddings("NoPadding").setKeySize(keySize());
        }
    }

    static {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1("AES_GCM_NONE_HMACSHA256", 0, SymmetricAlgorithm.Builder.of("AES/GCM/NoPadding"), KeyUtil.HMAC_ALGORITHM, 256);
        AES_GCM_NONE_HMACSHA256 = anonymousClass1;
        $VALUES = new SymmetricCipher[]{anonymousClass1};
    }

    /* synthetic */ SymmetricCipher(String str, int i10, SymmetricAlgorithm symmetricAlgorithm, String str2, int i11, AnonymousClass1 anonymousClass1) {
        this(str, i10, symmetricAlgorithm, str2, i11);
    }

    public static SymmetricCipher valueOf(String str) {
        return (SymmetricCipher) Enum.valueOf(SymmetricCipher.class, str);
    }

    public static SymmetricCipher[] values() {
        return (SymmetricCipher[]) $VALUES.clone();
    }

    @Override // com.microsoft.identity.common.java.crypto.CryptoSuite
    public Algorithm cipher() {
        return this.mValue;
    }

    public abstract KeyGenParameterSpec.Builder decorateKeyGenerator(KeyGenParameterSpec.Builder builder);

    @Override // com.microsoft.identity.common.java.crypto.CryptoSuite
    public boolean isAsymmetric() {
        return false;
    }

    @Override // com.microsoft.identity.common.java.crypto.CryptoSuite
    public Class<? extends KeyStore.Entry> keyClass() {
        return KeyStore.SecretKeyEntry.class;
    }

    @Override // com.microsoft.identity.common.java.crypto.CryptoSuite
    public int keySize() {
        return this.mKeySize;
    }

    @Override // com.microsoft.identity.common.java.crypto.CryptoSuite
    public String macName() {
        return this.mMacString;
    }

    @Override // com.microsoft.identity.common.java.crypto.CryptoSuite
    public SigningAlgorithm signingAlgorithm() {
        return null;
    }

    private SymmetricCipher(String str, int i10, SymmetricAlgorithm symmetricAlgorithm, String str2, int i11) {
        this.mValue = symmetricAlgorithm;
        this.mMacString = str2;
        this.mKeySize = i11;
    }
}
