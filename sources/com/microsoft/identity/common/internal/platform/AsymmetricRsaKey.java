package com.microsoft.identity.common.internal.platform;
/* loaded from: classes4.dex */
public interface AsymmetricRsaKey extends AsymmetricKey {
    @Override // com.microsoft.identity.common.internal.platform.AsymmetricKey
    String decrypt(String str);

    @Override // com.microsoft.identity.common.internal.platform.AsymmetricKey
    String encrypt(String str);

    @Override // com.microsoft.identity.common.internal.platform.AsymmetricKey
    String getPublicKey();

    @Override // com.microsoft.identity.common.internal.platform.AsymmetricKey
    String getThumbprint();

    @Override // com.microsoft.identity.common.internal.platform.AsymmetricKey
    String sign(String str);

    @Override // com.microsoft.identity.common.internal.platform.AsymmetricKey
    boolean verify(String str, String str2);
}
