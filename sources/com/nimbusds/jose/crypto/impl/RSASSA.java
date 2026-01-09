package com.nimbusds.jose.crypto.impl;

import java.security.Provider;
import java.security.Signature;
/* loaded from: classes2.dex */
public class RSASSA {
    private RSASSA() {
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:1|(1:3)(2:27|(1:29)(2:30|(1:32)(7:33|(1:35)(2:37|(1:39)(2:40|(1:42)(2:43|44)))|36|5|6|(2:10|11)|8)))|4|5|6|(0)|8|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007d, code lost:
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007e, code lost:
        if (r1 != null) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0080, code lost:
        r9 = getSignerAndVerifier(r1, r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00a7, code lost:
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c2, code lost:
        throw new com.nimbusds.jose.JOSEException("Unsupported RSASSA algorithm (after retry with alternative): " + r9.getMessage(), r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00dd, code lost:
        throw new com.nimbusds.jose.JOSEException("Unsupported RSASSA algorithm: " + r9.getMessage(), r9);
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0086 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.security.Signature getSignerAndVerifier(com.nimbusds.jose.JWSAlgorithm r9, java.security.Provider r10) {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.nimbusds.jose.crypto.impl.RSASSA.getSignerAndVerifier(com.nimbusds.jose.JWSAlgorithm, java.security.Provider):java.security.Signature");
    }

    private static Signature getSignerAndVerifier(String str, Provider provider) {
        if (provider != null) {
            return Signature.getInstance(str, provider);
        }
        return Signature.getInstance(str);
    }
}
