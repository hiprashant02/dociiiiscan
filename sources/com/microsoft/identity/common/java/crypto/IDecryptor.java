package com.microsoft.identity.common.java.crypto;

import java.security.Key;
import lombok.NonNull;
/* loaded from: classes4.dex */
public interface IDecryptor {
    byte[] decryptWithGcm(@NonNull Key key, @NonNull String str, byte[] bArr, byte[] bArr2, int i10, byte[] bArr3);

    byte[] decryptWithIv(@NonNull Key key, @NonNull String str, byte[] bArr, byte[] bArr2);
}
