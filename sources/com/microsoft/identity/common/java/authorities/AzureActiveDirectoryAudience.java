package com.microsoft.identity.common.java.authorities;

import com.microsoft.identity.common.java.exception.ClientException;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.providers.microsoft.azureactivedirectory.AzureActiveDirectory;
import com.microsoft.identity.common.java.providers.oauth2.OpenIdProviderConfiguration;
import com.microsoft.identity.common.java.providers.oauth2.OpenIdProviderConfigurationClient;
import com.microsoft.identity.common.java.util.CommonURIBuilder;
import com.microsoft.identity.common.java.util.StringUtil;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Locale;
import lombok.NonNull;
import md.c;
/* loaded from: classes4.dex */
public abstract class AzureActiveDirectoryAudience {
    public static final String ALL = "common";
    public static final String CONSUMERS = "consumers";
    public static final String MSA_MEGA_TENANT_ID = "9188040d-6c67-4c5b-b112-36a304b66dad";
    public static final String ORGANIZATIONS = "organizations";
    private static final String TAG = "AzureActiveDirectoryAudience";
    private String mCloudUrl;
    @c("tenant_id")
    private String mTenantId;

    public static AzureActiveDirectoryAudience getAzureActiveDirectoryAudience(String str, String str2) {
        String lowerCase = str2.toLowerCase(Locale.ROOT);
        lowerCase.hashCode();
        char c10 = 65535;
        switch (lowerCase.hashCode()) {
            case -2108114528:
                if (lowerCase.equals(ORGANIZATIONS)) {
                    c10 = 0;
                    break;
                }
                break;
            case -1354814997:
                if (lowerCase.equals("common")) {
                    c10 = 1;
                    break;
                }
                break;
            case -421004483:
                if (lowerCase.equals("consumers")) {
                    c10 = 2;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                Logger.verbose(TAG + ":getAzureActiveDirectoryAudience", "Audience: AnyOrganizationalAccount");
                return new AnyOrganizationalAccount(str);
            case 1:
                Logger.verbose(TAG + ":getAzureActiveDirectoryAudience", "Audience: AllAccounts");
                return new AllAccounts(str);
            case 2:
                Logger.verbose(TAG + ":getAzureActiveDirectoryAudience", "Audience: AnyPersonalAccount");
                return new AnyPersonalAccount(str);
            default:
                Logger.verbose(TAG + ":getAzureActiveDirectoryAudience", "Audience: AccountsInOneOrganization");
                return new AccountsInOneOrganization(str, str2);
        }
    }

    public static boolean isHomeTenantAlias(@NonNull String str) {
        if (str != null) {
            if (!str.equalsIgnoreCase("common") && !str.equalsIgnoreCase("consumers") && !str.equalsIgnoreCase(ORGANIZATIONS)) {
                return false;
            }
            return true;
        }
        throw new NullPointerException("tenantId is marked non-null but is null");
    }

    private static OpenIdProviderConfiguration loadOpenIdProviderConfigurationMetadata(@NonNull String str) {
        if (str != null) {
            Logger.info(TAG + ":loadOpenIdProviderConfigurationMetadata", "Loading OpenId Provider Metadata...");
            return new OpenIdProviderConfigurationClient().loadOpenIdProviderConfigurationFromAuthority(str);
        }
        throw new NullPointerException("requestAuthority is marked non-null but is null");
    }

    public String getCloudUrl() {
        String str = this.mCloudUrl;
        if (str == null) {
            return AzureActiveDirectory.getDefaultCloudUrl();
        }
        return str;
    }

    public String getTenantId() {
        return this.mTenantId;
    }

    public String getTenantUuidForAlias(@NonNull String str) {
        if (str != null) {
            if (StringUtil.isUuid(this.mTenantId)) {
                return this.mTenantId;
            }
            try {
                List<String> pathSegments = new CommonURIBuilder(loadOpenIdProviderConfigurationMetadata(str).getIssuer()).getPathSegments();
                if (!pathSegments.isEmpty()) {
                    String str2 = pathSegments.get(0);
                    if (StringUtil.isUuid(str2)) {
                        return str2;
                    }
                    Logger.error(TAG, "OpenId Metadata did not contain UUID in the path ", null);
                    throw new ClientException("OpenId Metadata did not contain UUID in the path ");
                }
                Logger.error(TAG, "OpenId Metadata did not contain a path to the tenant", null);
                throw new ClientException("OpenId Metadata did not contain a path to the tenant");
            } catch (URISyntaxException e10) {
                throw new ClientException("malformed_url", "Failed to construct issuerUri", e10);
            }
        }
        throw new NullPointerException("authority is marked non-null but is null");
    }

    public void setCloudUrl(String str) {
        this.mCloudUrl = str;
    }

    public void setTenantId(String str) {
        this.mTenantId = str;
    }
}
