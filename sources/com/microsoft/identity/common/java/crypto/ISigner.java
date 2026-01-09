package com.microsoft.identity.common.java.crypto;

import java.security.PrivateKey;
import lombok.NonNull;
/* loaded from: classes4.dex */
public interface ISigner {
    byte[] sign(@NonNull PrivateKey privateKey, @NonNull String str, byte[] bArr);
}
