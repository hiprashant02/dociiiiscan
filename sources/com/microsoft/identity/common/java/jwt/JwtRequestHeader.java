package com.microsoft.identity.common.java.jwt;

import com.microsoft.identity.common.java.jwt.AbstractJwtRequest;
import md.c;
/* loaded from: classes4.dex */
public final class JwtRequestHeader extends AbstractJwtRequest {
    public static final String ALG_VALUE_HS256 = "HS256";
    public static final String ALG_VALUE_RS256 = "RS256";
    private static final String JWT_VALUE = "JWT";
    @c(AbstractJwtRequest.ClaimNames.ALG)
    private String mAlg;
    @c(AbstractJwtRequest.ClaimNames.CTX)
    private String mCtx;
    @c("kid")
    private String mKId;
    @c("typ")
    private String mType;

    public String getAlg() {
        return this.mAlg;
    }

    public String getCtx() {
        return this.mCtx;
    }

    public String getKId() {
        return this.mKId;
    }

    public String getType() {
        return this.mType;
    }

    public void setAlg(String str) {
        this.mAlg = str;
    }

    public void setCtx(String str) {
        this.mCtx = str;
    }

    public void setKId(String str) {
        this.mKId = str;
    }

    public void setType() {
        this.mType = JWT_VALUE;
    }
}
