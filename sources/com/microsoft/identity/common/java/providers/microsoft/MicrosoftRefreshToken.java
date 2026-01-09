package com.microsoft.identity.common.java.providers.microsoft;

import com.microsoft.identity.common.java.exception.ServiceException;
import com.microsoft.identity.common.java.providers.microsoft.azureactivedirectory.ClientInfo;
import com.microsoft.identity.common.java.providers.oauth2.RefreshToken;
import com.microsoft.identity.common.java.util.SchemaUtil;
import com.microsoft.identity.common.java.util.StringUtil;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class MicrosoftRefreshToken extends RefreshToken {
    private String mClientId;
    private ClientInfo mClientInfo;
    private String mEnvironment;
    private String mFamilyId;
    private String mScope;

    public MicrosoftRefreshToken(String str, ClientInfo clientInfo, String str2, String str3, String str4, String str5) {
        super(str);
        this.mClientInfo = clientInfo;
        this.mScope = str2;
        this.mClientId = str3;
        this.mEnvironment = str4;
        this.mFamilyId = str5;
    }

    @Override // com.microsoft.identity.common.java.dto.IRefreshTokenRecord
    public String getClientId() {
        return this.mClientId;
    }

    public ClientInfo getClientInfo() {
        return this.mClientInfo;
    }

    @Override // com.microsoft.identity.common.java.dto.IRefreshTokenRecord
    public String getEnvironment() {
        return this.mEnvironment;
    }

    @Override // com.microsoft.identity.common.java.dto.IRefreshTokenRecord
    public String getFamilyId() {
        return this.mFamilyId;
    }

    @Override // com.microsoft.identity.common.java.dto.IRefreshTokenRecord
    public String getHomeAccountId() {
        return SchemaUtil.getHomeAccountId(this.mClientInfo);
    }

    public boolean getIsFamilyRefreshToken() {
        return !StringUtil.isNullOrEmpty(this.mFamilyId);
    }

    @Override // com.microsoft.identity.common.java.dto.IRefreshTokenRecord
    public String getSecret() {
        return getRefreshToken();
    }

    @Override // com.microsoft.identity.common.java.dto.IRefreshTokenRecord
    public String getTarget() {
        return this.mScope;
    }

    public void setEnvironment(String str) {
        this.mEnvironment = str;
    }

    public MicrosoftRefreshToken(@NonNull MicrosoftTokenResponse microsoftTokenResponse) {
        super(microsoftTokenResponse);
        if (microsoftTokenResponse != null) {
            try {
                this.mClientInfo = new ClientInfo(microsoftTokenResponse.getClientInfo());
                this.mFamilyId = microsoftTokenResponse.getFamilyId();
                this.mScope = microsoftTokenResponse.getScope();
                this.mClientId = microsoftTokenResponse.getClientId();
                return;
            } catch (ServiceException e10) {
                throw new RuntimeException(e10);
            }
        }
        throw new NullPointerException("tokenResponse is marked non-null but is null");
    }
}
