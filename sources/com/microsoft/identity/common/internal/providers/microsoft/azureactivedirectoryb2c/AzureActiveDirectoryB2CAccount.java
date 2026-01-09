package com.microsoft.identity.common.internal.providers.microsoft.azureactivedirectoryb2c;

import com.microsoft.identity.common.java.BaseAccount;
import java.util.List;
/* loaded from: classes4.dex */
public class AzureActiveDirectoryB2CAccount extends BaseAccount {
    protected boolean canEqual(Object obj) {
        return obj instanceof AzureActiveDirectoryB2CAccount;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AzureActiveDirectoryB2CAccount) && ((AzureActiveDirectoryB2CAccount) obj).canEqual(this) && super.equals(obj)) {
            return true;
        }
        return false;
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getAlternativeAccountId() {
        throw new UnsupportedOperationException("Method stub!");
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getAuthorityType() {
        throw new UnsupportedOperationException("Method stub!");
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getAvatarUrl() {
        throw new UnsupportedOperationException("Method stub!");
    }

    @Override // com.microsoft.identity.common.java.BaseAccount
    public List<String> getCacheIdentifiers() {
        throw new UnsupportedOperationException("Method stub!");
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getClientInfo() {
        throw new UnsupportedOperationException("Method stub!");
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getEnvironment() {
        throw new UnsupportedOperationException("Method stub!");
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getFamilyName() {
        throw new UnsupportedOperationException("Method stub!");
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getFirstName() {
        throw new UnsupportedOperationException("Method stub!");
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getHomeAccountId() {
        throw new UnsupportedOperationException("Method stub!");
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getLocalAccountId() {
        throw new UnsupportedOperationException("Method stub!");
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getMiddleName() {
        throw new UnsupportedOperationException("Method stub!");
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getName() {
        throw new UnsupportedOperationException("Method stub!");
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getRealm() {
        throw new UnsupportedOperationException("Method stub!");
    }

    @Override // com.microsoft.identity.common.java.BaseAccount
    public String getUniqueIdentifier() {
        throw new UnsupportedOperationException("Method stub!");
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public String getUsername() {
        throw new UnsupportedOperationException("Method stub!");
    }

    public int hashCode() {
        return super.hashCode();
    }
}
