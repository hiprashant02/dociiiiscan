package com.microsoft.identity.common.java.challengehandlers;

import java.security.cert.X509Certificate;
import java.util.List;
import lombok.NonNull;
/* loaded from: classes4.dex */
public interface IDeviceCertificate {
    String getThumbPrint();

    @NonNull
    X509Certificate getX509();

    boolean isValidIssuer(List<String> list);

    byte[] sign(@NonNull String str, byte[] bArr);
}
