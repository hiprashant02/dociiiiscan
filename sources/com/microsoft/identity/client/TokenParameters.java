package com.microsoft.identity.client;

import android.text.TextUtils;
import com.microsoft.identity.client.claims.ClaimsRequest;
import com.microsoft.identity.common.internal.util.StringUtil;
import com.microsoft.identity.common.java.dto.AccountRecord;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
/* loaded from: classes4.dex */
public abstract class TokenParameters {
    private IAccount mAccount;
    private AccountRecord mAccountRecord;
    private AuthenticationScheme mAuthenticationScheme;
    private String mAuthority;
    private ClaimsRequest mClaimsRequest;
    private String mCorrelationId;
    private List<String> mScopes;

    /* JADX INFO: Access modifiers changed from: protected */
    public TokenParameters(Builder builder) {
        this.mAccount = builder.mAccount;
        this.mAuthority = builder.mAuthority;
        this.mClaimsRequest = builder.mClaimsRequest;
        this.mScopes = builder.mScopes;
        this.mAuthenticationScheme = builder.mAuthenticationScheme;
        this.mCorrelationId = builder.mCorrelationId;
    }

    public IAccount getAccount() {
        return this.mAccount;
    }

    public AccountRecord getAccountRecord() {
        return this.mAccountRecord;
    }

    public AuthenticationScheme getAuthenticationScheme() {
        return this.mAuthenticationScheme;
    }

    public String getAuthority() {
        return this.mAuthority;
    }

    public ClaimsRequest getClaimsRequest() {
        return this.mClaimsRequest;
    }

    public String getCorrelationId() {
        return this.mCorrelationId;
    }

    public List<String> getScopes() {
        return this.mScopes;
    }

    void setAccount(IAccount iAccount) {
        this.mAccount = iAccount;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setAccountRecord(AccountRecord accountRecord) {
        this.mAccountRecord = accountRecord;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setAuthority(String str) {
        this.mAuthority = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setScopes(List<String> list) {
        this.mScopes = list;
    }

    /* loaded from: classes4.dex */
    public static abstract class Builder<B extends Builder<B>> {
        private IAccount mAccount;
        private AuthenticationScheme mAuthenticationScheme;
        private String mAuthority;
        private ClaimsRequest mClaimsRequest;
        private String mCorrelationId;
        private List<String> mScopes;

        /* renamed from: com.microsoft.identity.client.TokenParameters$Builder$1  reason: invalid class name */
        /* loaded from: classes4.dex */
        class AnonymousClass1 extends ArrayList<String> {
            final /* synthetic */ String val$resource;

            AnonymousClass1(String str) {
                this.val$resource = str;
                add(str.trim() + "/.default");
            }
        }

        public abstract TokenParameters build();

        public B forAccount(IAccount iAccount) {
            this.mAccount = iAccount;
            return self();
        }

        public B fromAuthority(String str) {
            this.mAuthority = str;
            return self();
        }

        public abstract B self();

        public B withAuthenticationScheme(AuthenticationScheme authenticationScheme) {
            this.mAuthenticationScheme = authenticationScheme;
            return self();
        }

        public B withClaims(ClaimsRequest claimsRequest) {
            this.mClaimsRequest = claimsRequest;
            return self();
        }

        public B withCorrelationId(UUID uuid) {
            this.mCorrelationId = uuid.toString();
            return self();
        }

        public B withResource(String str) {
            if (this.mScopes == null) {
                if (!StringUtil.isEmpty(str)) {
                    this.mScopes = new AnonymousClass1(str);
                    return self();
                }
                throw new IllegalArgumentException("Empty resource string.");
            }
            throw new IllegalArgumentException("Scopes is already set. Scopes and resources cannot be combined in a single request.");
        }

        public B withScopes(List<String> list) {
            if (this.mScopes == null) {
                if (list != null && !list.isEmpty()) {
                    this.mScopes = list;
                    return self();
                }
                throw new IllegalArgumentException("Empty scopes list.");
            }
            throw new IllegalArgumentException("Scopes is already set.");
        }

        public B fromAuthority(AzureCloudInstance azureCloudInstance, AadAuthorityAudience aadAuthorityAudience, String str) {
            if (!TextUtils.isEmpty(str)) {
                AadAuthorityAudience aadAuthorityAudience2 = AadAuthorityAudience.AzureAdMyOrg;
                if (aadAuthorityAudience == aadAuthorityAudience2) {
                    return fromAuthority(azureCloudInstance, str);
                }
                throw new IllegalArgumentException("Audience must be " + aadAuthorityAudience2 + " when tenant is specified");
            } else if (aadAuthorityAudience == AadAuthorityAudience.AzureAdMyOrg) {
                if (!TextUtils.isEmpty(str)) {
                    this.mAuthority = azureCloudInstance.getCloudInstanceUri() + "/" + str;
                    return self();
                }
                throw new IllegalArgumentException("Tenant must be specified when the audience is " + aadAuthorityAudience);
            } else {
                this.mAuthority = azureCloudInstance.getCloudInstanceUri() + "/" + aadAuthorityAudience.getAudienceValue();
                return self();
            }
        }

        public B fromAuthority(AzureCloudInstance azureCloudInstance, AadAuthorityAudience aadAuthorityAudience) {
            return fromAuthority(azureCloudInstance, aadAuthorityAudience, null);
        }

        public B fromAuthority(AzureCloudInstance azureCloudInstance, String str) {
            this.mAuthority = azureCloudInstance.getCloudInstanceUri() + "/" + str;
            return self();
        }
    }
}
