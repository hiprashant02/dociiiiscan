package com.microsoft.identity.common.java.providers.microsoft.azureactivedirectory;

import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.providers.microsoft.MicrosoftAccount;
import com.microsoft.identity.common.java.providers.oauth2.IDToken;
import com.microsoft.identity.common.java.util.StringUtil;
import java.util.HashMap;
import java.util.Map;
import lombok.NonNull;
/* loaded from: classes4.dex */
public class AzureActiveDirectoryAccount extends MicrosoftAccount {
    private static final String TAG = "AzureActiveDirectoryAccount";
    private String mIdentityProvider;

    public AzureActiveDirectoryAccount() {
    }

    @Override // com.microsoft.identity.common.java.providers.microsoft.MicrosoftAccount
    protected boolean canEqual(Object obj) {
        return obj instanceof AzureActiveDirectoryAccount;
    }

    @Override // com.microsoft.identity.common.java.providers.microsoft.MicrosoftAccount
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AzureActiveDirectoryAccount)) {
            return false;
        }
        AzureActiveDirectoryAccount azureActiveDirectoryAccount = (AzureActiveDirectoryAccount) obj;
        if (!azureActiveDirectoryAccount.canEqual(this) || !super.equals(obj)) {
            return false;
        }
        String str = this.mIdentityProvider;
        String str2 = azureActiveDirectoryAccount.mIdentityProvider;
        if (str != null ? str.equals(str2) : str2 == null) {
            return true;
        }
        return false;
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getAuthorityType() {
        return MicrosoftAccount.AUTHORITY_TYPE_MS_STS;
    }

    @Override // com.microsoft.identity.common.java.providers.microsoft.MicrosoftAccount
    protected String getDisplayableIdFromClaims(Map<String, ?> map) {
        if (!StringUtil.isNullOrEmpty((String) map.get("upn"))) {
            Logger.info(TAG + ":getDisplayableId", "Returning upn as displayableId");
            return (String) map.get("upn");
        } else if (!StringUtil.isNullOrEmpty((String) map.get("email"))) {
            Logger.info(TAG + ":getDisplayableId", "Returning email as displayableId");
            return (String) map.get("email");
        } else {
            return null;
        }
    }

    public synchronized String getIdentityProvider() {
        return this.mIdentityProvider;
    }

    @Override // com.microsoft.identity.common.java.providers.microsoft.MicrosoftAccount
    public int hashCode() {
        int hashCode;
        int hashCode2 = super.hashCode();
        String str = this.mIdentityProvider;
        int i10 = hashCode2 * 59;
        if (str == null) {
            hashCode = 43;
        } else {
            hashCode = str.hashCode();
        }
        return i10 + hashCode;
    }

    public synchronized void setIdentityProvider(String str) {
        this.mIdentityProvider = str;
    }

    @Override // com.microsoft.identity.common.java.providers.microsoft.MicrosoftAccount
    public String toString() {
        return "AzureActiveDirectoryAccount{} " + super.toString() + ", mIdentityProvider='" + this.mIdentityProvider + '\'';
    }

    public AzureActiveDirectoryAccount(@NonNull IDToken iDToken, @NonNull ClientInfo clientInfo) {
        super(iDToken, clientInfo);
        if (iDToken == null) {
            throw new NullPointerException("idToken is marked non-null but is null");
        }
        if (clientInfo != null) {
            this.mIdentityProvider = (String) new HashMap(iDToken.getTokenClaims()).get("idp");
            String str = TAG;
            Logger.verbose(str, "Init: " + str);
            return;
        }
        throw new NullPointerException("clientInfo is marked non-null but is null");
    }
}
