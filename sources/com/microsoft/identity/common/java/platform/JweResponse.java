package com.microsoft.identity.common.java.platform;

import com.microsoft.identity.common.java.AuthenticationConstants;
import com.microsoft.identity.common.java.jwt.AbstractJwtRequest;
import com.microsoft.identity.common.java.opentelemetry.AttributeName;
import com.microsoft.identity.common.java.opentelemetry.SpanExtension;
import com.microsoft.identity.common.java.util.StringUtil;
import io.opentelemetry.api.trace.Span;
import lombok.NonNull;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class JweResponse {
    private static final int LENGTH_OF_VALID_JWE = 4;
    private static final String TAG = "JweResponse";
    private String mAAD;
    private String mAuthenticationTag;
    @NonNull
    private String mEncryptedKey;
    @NonNull
    private String mIv;
    @NonNull
    private JweHeader mJweHeader;
    @NonNull
    private String mPayload;

    /* loaded from: classes4.dex */
    public static class JweHeader {
        private final String mAlgorithm;
        private final String mContext;
        private final String mEncryptionAlgorithm;
        private final String mKeyID;
        private final String mKeyUse;
        private final String mType;
        private final String mX509Certificate;
        private final String mX509CertificateThumbprint;

        /* loaded from: classes4.dex */
        public static class JweHeaderBuilder {
            private String algorithm;
            private String context;
            private String encryptionAlgorithm;
            private String keyID;
            private String keyUse;
            private String type;
            private String x509Certificate;
            private String x509CertificateThumbprint;

            JweHeaderBuilder() {
            }

            public JweHeaderBuilder algorithm(String str) {
                this.algorithm = str;
                return this;
            }

            public JweHeader build() {
                return new JweHeader(this.algorithm, this.type, this.x509CertificateThumbprint, this.x509Certificate, this.keyID, this.keyUse, this.encryptionAlgorithm, this.context);
            }

            public JweHeaderBuilder context(String str) {
                this.context = str;
                return this;
            }

            public JweHeaderBuilder encryptionAlgorithm(String str) {
                this.encryptionAlgorithm = str;
                return this;
            }

            public JweHeaderBuilder keyID(String str) {
                this.keyID = str;
                return this;
            }

            public JweHeaderBuilder keyUse(String str) {
                this.keyUse = str;
                return this;
            }

            public String toString() {
                return "JweResponse.JweHeader.JweHeaderBuilder(algorithm=" + this.algorithm + ", type=" + this.type + ", x509CertificateThumbprint=" + this.x509CertificateThumbprint + ", x509Certificate=" + this.x509Certificate + ", keyID=" + this.keyID + ", keyUse=" + this.keyUse + ", encryptionAlgorithm=" + this.encryptionAlgorithm + ", context=" + this.context + ")";
            }

            public JweHeaderBuilder type(String str) {
                this.type = str;
                return this;
            }

            public JweHeaderBuilder x509Certificate(String str) {
                this.x509Certificate = str;
                return this;
            }

            public JweHeaderBuilder x509CertificateThumbprint(String str) {
                this.x509CertificateThumbprint = str;
                return this;
            }
        }

        JweHeader(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
            this.mAlgorithm = str;
            this.mType = str2;
            this.mX509CertificateThumbprint = str3;
            this.mX509Certificate = str4;
            this.mKeyID = str5;
            this.mKeyUse = str6;
            this.mEncryptionAlgorithm = str7;
            this.mContext = str8;
        }

        public static JweHeaderBuilder builder() {
            return new JweHeaderBuilder();
        }

        protected boolean canEqual(Object obj) {
            return obj instanceof JweHeader;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof JweHeader)) {
                return false;
            }
            JweHeader jweHeader = (JweHeader) obj;
            if (!jweHeader.canEqual(this)) {
                return false;
            }
            String algorithm = getAlgorithm();
            String algorithm2 = jweHeader.getAlgorithm();
            if (algorithm != null ? !algorithm.equals(algorithm2) : algorithm2 != null) {
                return false;
            }
            String type = getType();
            String type2 = jweHeader.getType();
            if (type != null ? !type.equals(type2) : type2 != null) {
                return false;
            }
            String x509CertificateThumbprint = getX509CertificateThumbprint();
            String x509CertificateThumbprint2 = jweHeader.getX509CertificateThumbprint();
            if (x509CertificateThumbprint != null ? !x509CertificateThumbprint.equals(x509CertificateThumbprint2) : x509CertificateThumbprint2 != null) {
                return false;
            }
            String x509Certificate = getX509Certificate();
            String x509Certificate2 = jweHeader.getX509Certificate();
            if (x509Certificate != null ? !x509Certificate.equals(x509Certificate2) : x509Certificate2 != null) {
                return false;
            }
            String keyID = getKeyID();
            String keyID2 = jweHeader.getKeyID();
            if (keyID != null ? !keyID.equals(keyID2) : keyID2 != null) {
                return false;
            }
            String keyUse = getKeyUse();
            String keyUse2 = jweHeader.getKeyUse();
            if (keyUse != null ? !keyUse.equals(keyUse2) : keyUse2 != null) {
                return false;
            }
            String encryptionAlgorithm = getEncryptionAlgorithm();
            String encryptionAlgorithm2 = jweHeader.getEncryptionAlgorithm();
            if (encryptionAlgorithm != null ? !encryptionAlgorithm.equals(encryptionAlgorithm2) : encryptionAlgorithm2 != null) {
                return false;
            }
            String context = getContext();
            String context2 = jweHeader.getContext();
            if (context != null ? context.equals(context2) : context2 == null) {
                return true;
            }
            return false;
        }

        public String getAlgorithm() {
            return this.mAlgorithm;
        }

        public String getContext() {
            return this.mContext;
        }

        public String getEncryptionAlgorithm() {
            return this.mEncryptionAlgorithm;
        }

        public String getKeyID() {
            return this.mKeyID;
        }

        public String getKeyUse() {
            return this.mKeyUse;
        }

        public String getType() {
            return this.mType;
        }

        public String getX509Certificate() {
            return this.mX509Certificate;
        }

        public String getX509CertificateThumbprint() {
            return this.mX509CertificateThumbprint;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3;
            int hashCode4;
            int hashCode5;
            int hashCode6;
            int hashCode7;
            String algorithm = getAlgorithm();
            int i10 = 43;
            if (algorithm == null) {
                hashCode = 43;
            } else {
                hashCode = algorithm.hashCode();
            }
            String type = getType();
            int i11 = (hashCode + 59) * 59;
            if (type == null) {
                hashCode2 = 43;
            } else {
                hashCode2 = type.hashCode();
            }
            int i12 = i11 + hashCode2;
            String x509CertificateThumbprint = getX509CertificateThumbprint();
            int i13 = i12 * 59;
            if (x509CertificateThumbprint == null) {
                hashCode3 = 43;
            } else {
                hashCode3 = x509CertificateThumbprint.hashCode();
            }
            int i14 = i13 + hashCode3;
            String x509Certificate = getX509Certificate();
            int i15 = i14 * 59;
            if (x509Certificate == null) {
                hashCode4 = 43;
            } else {
                hashCode4 = x509Certificate.hashCode();
            }
            int i16 = i15 + hashCode4;
            String keyID = getKeyID();
            int i17 = i16 * 59;
            if (keyID == null) {
                hashCode5 = 43;
            } else {
                hashCode5 = keyID.hashCode();
            }
            int i18 = i17 + hashCode5;
            String keyUse = getKeyUse();
            int i19 = i18 * 59;
            if (keyUse == null) {
                hashCode6 = 43;
            } else {
                hashCode6 = keyUse.hashCode();
            }
            int i20 = i19 + hashCode6;
            String encryptionAlgorithm = getEncryptionAlgorithm();
            int i21 = i20 * 59;
            if (encryptionAlgorithm == null) {
                hashCode7 = 43;
            } else {
                hashCode7 = encryptionAlgorithm.hashCode();
            }
            int i22 = i21 + hashCode7;
            String context = getContext();
            int i23 = i22 * 59;
            if (context != null) {
                i10 = context.hashCode();
            }
            return i23 + i10;
        }
    }

    public static JweResponse parseJwe(@NonNull String str) {
        boolean z10;
        if (str != null) {
            Span current = SpanExtension.current();
            JweResponse jweResponse = new JweResponse();
            String[] split = str.split("\\.");
            String name = AttributeName.jwt_valid.name();
            if (split.length >= 4) {
                z10 = true;
            } else {
                z10 = false;
            }
            current.setAttribute(name, z10);
            if (split.length >= 4) {
                String str2 = split[0];
                jweResponse.mEncryptedKey = split[1];
                jweResponse.mIv = split[2];
                jweResponse.mPayload = split[3];
                jweResponse.mAAD = str2;
                if (split.length > 4) {
                    jweResponse.mAuthenticationTag = split[4];
                }
                JSONObject jSONObject = new JSONObject(StringUtil.fromByteArray(StringUtil.base64Decode(str2, 8, "Header is not base url-encoded")));
                current.setAttribute(AttributeName.jwt_alg.name(), jSONObject.optString(AbstractJwtRequest.ClaimNames.ALG));
                jweResponse.mJweHeader = JweHeader.builder().algorithm(jSONObject.optString(AbstractJwtRequest.ClaimNames.ALG)).type(jSONObject.optString("typ")).x509CertificateThumbprint(jSONObject.optString("x5t")).x509Certificate(jSONObject.optString(AbstractJwtRequest.ClaimNames.X5C)).keyID(jSONObject.optString("kid")).keyUse(jSONObject.optString(AbstractJwtRequest.ClaimNames.USE)).encryptionAlgorithm(jSONObject.optString("enc")).context(jSONObject.optString(AbstractJwtRequest.ClaimNames.CTX)).build();
                return jweResponse;
            }
            throw new IllegalArgumentException("Invalid JWE");
        }
        throw new NullPointerException("jwe is marked non-null but is null");
    }

    public byte[] getAAD() {
        return this.mAAD.getBytes(AuthenticationConstants.CHARSET_ASCII);
    }

    public byte[] getAuthenticationTag() {
        String str = this.mAuthenticationTag;
        if (str != null) {
            return StringUtil.base64Decode(str, 8, "Tag is not base64 url-encoded");
        }
        return null;
    }

    public byte[] getEncryptedKey() {
        return StringUtil.base64Decode(this.mEncryptedKey, 8, "Encrypted key is not base64 url-encoded");
    }

    public byte[] getIv() {
        return StringUtil.base64Decode(this.mIv, 8, "IV not base64 url-encoded.");
    }

    public JweHeader getJweHeader() {
        return this.mJweHeader;
    }

    public byte[] getPayload() {
        return StringUtil.base64Decode(this.mPayload, 8, "Payload is not base64 url-encoded.");
    }
}
