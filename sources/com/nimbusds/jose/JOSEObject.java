package com.nimbusds.jose;

import com.nimbusds.jose.util.Base64URL;
import com.nimbusds.jose.util.JSONObjectUtils;
import java.io.Serializable;
import java.text.ParseException;
/* loaded from: classes2.dex */
public abstract class JOSEObject implements Serializable {
    public static final String MIME_TYPE_COMPACT = "application/jose; charset=UTF-8";
    public static final String MIME_TYPE_JS = "application/jose+json; charset=UTF-8";
    private static final long serialVersionUID = 1;
    private Base64URL[] parsedParts;
    private Payload payload;

    /* JADX INFO: Access modifiers changed from: protected */
    public JOSEObject() {
        this.payload = null;
        this.parsedParts = null;
    }

    public static JOSEObject parse(String str) {
        try {
            Algorithm parseAlgorithm = Header.parseAlgorithm(JSONObjectUtils.parse(split(str)[0].decodeToString()));
            if (parseAlgorithm.equals(Algorithm.NONE)) {
                return PlainObject.parse(str);
            }
            if (parseAlgorithm instanceof JWSAlgorithm) {
                return JWSObject.parse(str);
            }
            if (parseAlgorithm instanceof JWEAlgorithm) {
                return JWEObject.parse(str);
            }
            throw new AssertionError("Unexpected algorithm type: " + parseAlgorithm);
        } catch (ParseException e10) {
            throw new ParseException("Invalid unsecured/JWS/JWE header: " + e10.getMessage(), 0);
        }
    }

    public static Base64URL[] split(String str) {
        String trim = str.trim();
        int indexOf = trim.indexOf(".");
        if (indexOf != -1) {
            int i10 = indexOf + 1;
            int indexOf2 = trim.indexOf(".", i10);
            if (indexOf2 != -1) {
                int i11 = indexOf2 + 1;
                int indexOf3 = trim.indexOf(".", i11);
                if (indexOf3 == -1) {
                    return new Base64URL[]{new Base64URL(trim.substring(0, indexOf)), new Base64URL(trim.substring(i10, indexOf2)), new Base64URL(trim.substring(i11))};
                }
                int i12 = indexOf3 + 1;
                int indexOf4 = trim.indexOf(".", i12);
                if (indexOf4 != -1) {
                    if (indexOf4 == -1 || trim.indexOf(".", indexOf4 + 1) == -1) {
                        return new Base64URL[]{new Base64URL(trim.substring(0, indexOf)), new Base64URL(trim.substring(i10, indexOf2)), new Base64URL(trim.substring(i11, indexOf3)), new Base64URL(trim.substring(i12, indexOf4)), new Base64URL(trim.substring(indexOf4 + 1))};
                    }
                    throw new ParseException("Invalid serialized unsecured/JWS/JWE object: Too many part delimiters", 0);
                }
                throw new ParseException("Invalid serialized JWE object: Missing fourth delimiter", 0);
            }
            throw new ParseException("Invalid serialized unsecured/JWS/JWE object: Missing second delimiter", 0);
        }
        throw new ParseException("Invalid serialized unsecured/JWS/JWE object: Missing part delimiters", 0);
    }

    public abstract Header getHeader();

    public Base64URL[] getParsedParts() {
        return this.parsedParts;
    }

    public String getParsedString() {
        Base64URL[] base64URLArr;
        if (this.parsedParts == null) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        for (Base64URL base64URL : this.parsedParts) {
            if (sb2.length() > 0) {
                sb2.append('.');
            }
            if (base64URL != null) {
                sb2.append(base64URL.toString());
            }
        }
        return sb2.toString();
    }

    public Payload getPayload() {
        return this.payload;
    }

    public abstract String serialize();

    /* JADX INFO: Access modifiers changed from: protected */
    public void setParsedParts(Base64URL... base64URLArr) {
        this.parsedParts = base64URLArr;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setPayload(Payload payload) {
        this.payload = payload;
    }

    protected JOSEObject(Payload payload) {
        this.payload = payload;
    }
}
