package com.microsoft.identity.common.java.util;

import com.google.gson.Gson;
import com.microsoft.identity.common.java.challengehandlers.IDeviceCertificate;
import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.exception.ErrorStrings;
import com.microsoft.identity.common.java.jwt.AbstractJwtRequest;
import com.microsoft.identity.common.java.logging.Logger;
import java.security.cert.CertificateEncodingException;
import lombok.NonNull;
import md.c;
/* loaded from: classes4.dex */
public class JWSBuilder {
    protected static final String JWS_HEADER_ALG = "RS256";
    protected static final long SECONDS_MS = 1000;
    private static final String SIGNING_ALGORITHM = "SHA256withRSA";
    private static final String TAG = "JWSBuilder";

    /* loaded from: classes4.dex */
    static final class Claims {
        @c("aud")
        private String mAudience;
        @c("iat")
        private long mIssueAt;
        @c("nonce")
        private String mNonce;

        private Claims() {
        }
    }

    /* loaded from: classes4.dex */
    static final class JwsHeader {
        @c(AbstractJwtRequest.ClaimNames.ALG)
        private String mAlgorithm;
        @c(AbstractJwtRequest.ClaimNames.X5C)
        private String[] mCert;
        @c("typ")
        private String mType;

        private JwsHeader() {
        }
    }

    protected String encodeUrlSafeString(byte[] bArr) {
        return StringUtil.encodeUrlSafeString(bArr);
    }

    public String generateSignedJWT(@NonNull String str, @NonNull String str2, @NonNull IDeviceCertificate iDeviceCertificate) {
        if (str != null) {
            if (str2 != null) {
                if (iDeviceCertificate != null) {
                    if (!str.isEmpty()) {
                        if (!str2.isEmpty()) {
                            Gson gson = new Gson();
                            Claims claims = new Claims();
                            claims.mNonce = str;
                            claims.mAudience = str2;
                            claims.mIssueAt = getCurrentTimeInSeconds();
                            JwsHeader jwsHeader = new JwsHeader();
                            jwsHeader.mAlgorithm = "RS256";
                            jwsHeader.mType = "JWT";
                            try {
                                jwsHeader.mCert = new String[1];
                                jwsHeader.mCert[0] = StringUtil.base64Encode(iDeviceCertificate.getX509().getEncoded());
                                String x10 = gson.x(jwsHeader);
                                String x11 = gson.x(claims);
                                Logger.verbose("JWSBuilder:generateSignedJWT", "Generate client certificate challenge response JWS Header. ");
                                String str3 = encodeUrlSafeString(StringUtil.toByteArray(x10)) + "." + encodeUrlSafeString(StringUtil.toByteArray(x11));
                                return str3 + "." + encodeUrlSafeString(iDeviceCertificate.sign(SIGNING_ALGORITHM, StringUtil.toByteArray(str3)));
                            } catch (CertificateEncodingException e10) {
                                throw new ClientException(ErrorStrings.CERTIFICATE_ENCODING_ERROR, "Certificate encoding error", e10);
                            }
                        }
                        throw new IllegalArgumentException("audience is an empty string.");
                    }
                    throw new IllegalArgumentException("nonce is an empty string.");
                }
                throw new NullPointerException("deviceCert is marked non-null but is null");
            }
            throw new NullPointerException("audience is marked non-null but is null");
        }
        throw new NullPointerException("nonce is marked non-null but is null");
    }

    protected long getCurrentTimeInSeconds() {
        return System.currentTimeMillis() / 1000;
    }
}
