package com.microsoft.identity.common.java.providers.oauth2;

import com.microsoft.identity.common.java.authscheme.AbstractAuthenticationScheme;
import com.microsoft.identity.common.java.cache.AccountDeletionRecord;
import com.microsoft.identity.common.java.cache.ICacheRecord;
import com.microsoft.identity.common.java.dto.AccountRecord;
import com.microsoft.identity.common.java.dto.Credential;
import com.microsoft.identity.common.java.dto.CredentialType;
import com.microsoft.identity.common.java.dto.IdTokenRecord;
import com.microsoft.identity.common.java.interfaces.IPlatformComponents;
import com.microsoft.identity.common.java.providers.oauth2.AuthorizationRequest;
import com.microsoft.identity.common.java.providers.oauth2.OAuth2Strategy;
import com.microsoft.identity.common.java.providers.oauth2.TokenResponse;
import java.util.List;
import java.util.Set;
import lombok.NonNull;
/* loaded from: classes4.dex */
public abstract class OAuth2TokenCache<T extends OAuth2Strategy, U extends AuthorizationRequest, V extends TokenResponse> {
    public static final String ERR_UNSUPPORTED_OPERATION = "This method is unsupported.";
    @NonNull
    private final IPlatformComponents mPlatformComponents;

    public OAuth2TokenCache(@NonNull IPlatformComponents iPlatformComponents) {
        if (iPlatformComponents != null) {
            this.mPlatformComponents = iPlatformComponents;
            return;
        }
        throw new NullPointerException("mPlatformComponents is marked non-null but is null");
    }

    public abstract void clearAll();

    public abstract AccountRecord getAccount(String str, String str2, String str3, String str4);

    public abstract AccountRecord getAccountByHomeAccountId(String str, @NonNull String str2, @NonNull String str3);

    public abstract AccountRecord getAccountByLocalAccountId(String str, String str2, String str3);

    public abstract ICacheRecord getAccountWithAggregatedAccountDataByLocalAccountId(String str, String str2, String str3);

    public abstract List<AccountRecord> getAccounts(String str, String str2);

    public abstract List<ICacheRecord> getAccountsWithAggregatedAccountData(String str, String str2);

    public abstract List<ICacheRecord> getAccountsWithAggregatedAccountData(String str, String str2, String str3);

    protected abstract Set<String> getAllClientIds();

    public abstract List<AccountRecord> getAllTenantAccountsForAccountByClientId(String str, AccountRecord accountRecord);

    /* JADX INFO: Access modifiers changed from: protected */
    public final IPlatformComponents getComponents() {
        return this.mPlatformComponents;
    }

    public abstract List<IdTokenRecord> getIdTokensForAccountRecord(String str, AccountRecord accountRecord);

    public abstract ICacheRecord load(String str, String str2, String str3, String str4, AccountRecord accountRecord, AbstractAuthenticationScheme abstractAuthenticationScheme);

    public abstract List<ICacheRecord> loadWithAggregatedAccountData(String str, String str2, String str3, String str4, AccountRecord accountRecord, AbstractAuthenticationScheme abstractAuthenticationScheme);

    public abstract AccountDeletionRecord removeAccount(String str, String str2, String str3, String str4);

    public abstract AccountDeletionRecord removeAccount(String str, String str2, String str3, String str4, CredentialType... credentialTypeArr);

    public abstract boolean removeCredential(Credential credential);

    public abstract ICacheRecord save(AccountRecord accountRecord, IdTokenRecord idTokenRecord);

    public abstract ICacheRecord save(T t10, U u10, V v10);

    public abstract List<ICacheRecord> saveAndLoadAggregatedAccountData(T t10, U u10, V v10);
}
