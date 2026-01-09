package com.microsoft.identity.common.java.exception;

import com.microsoft.identity.common.java.authorities.Authority;
import com.microsoft.identity.common.java.authorities.AzureActiveDirectoryAuthority;
import com.microsoft.identity.common.java.commands.parameters.BrokerInteractiveTokenCommandParameters;
import com.microsoft.identity.common.java.commands.parameters.BrokerSilentTokenCommandParameters;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.util.StringUtil;
import java.util.regex.Pattern;
/* loaded from: classes4.dex */
public class IntuneAppProtectionPolicyRequiredException extends ServiceException {
    private static final String TAG = "IntuneAppProtectionPolicyRequiredException";
    public static final String sName = "com.microsoft.identity.common.exception.IntuneAppProtectionPolicyRequiredException";
    private static final long serialVersionUID = -620109887467926354L;
    private String mAccountUpn;
    private String mAccountUserId;
    private String mAuthorityUrl;
    private String mTenantId;

    public IntuneAppProtectionPolicyRequiredException(String str, String str2) {
        super(str, str2, null);
    }

    private String getUIdFromHomeAccountId(String str) {
        if (!StringUtil.isNullOrEmpty(str)) {
            String[] split = str.split(Pattern.quote("."));
            if (split.length == 2) {
                Logger.info(TAG + ":getUIdFromHomeAccountId", "Home account id is tenanted, returning uid ");
                return split[0];
            } else if (split.length == 1) {
                Logger.info(TAG + ":getUIdFromHomeAccountId", "Home account id not tenanted, it's the uid added by v1 broker ");
                return split[0];
            }
        }
        Logger.warn(TAG + ":getUIdFromHomeAccountId", "Home Account id doesn't have uid or tenant id information, returning null ");
        return null;
    }

    public String getAccountUpn() {
        return this.mAccountUpn;
    }

    public String getAccountUserId() {
        return this.mAccountUserId;
    }

    public String getAuthorityUrl() {
        return this.mAuthorityUrl;
    }

    @Override // com.microsoft.identity.common.java.exception.ServiceException, com.microsoft.identity.common.java.exception.BaseException
    public String getExceptionName() {
        return sName;
    }

    public String getTenantId() {
        return this.mTenantId;
    }

    @Override // com.microsoft.identity.common.java.exception.BaseException
    public boolean isCacheable() {
        return false;
    }

    public void setAccountUpn(String str) {
        this.mAccountUpn = str;
    }

    public void setAccountUserId(String str) {
        this.mAccountUserId = str;
    }

    public void setAuthorityUrl(String str) {
        this.mAuthorityUrl = str;
    }

    public void setTenantId(String str) {
        this.mTenantId = str;
    }

    public IntuneAppProtectionPolicyRequiredException(String str, String str2, Throwable th2) {
        super(str, str2, th2);
    }

    public IntuneAppProtectionPolicyRequiredException(String str, String str2, BrokerInteractiveTokenCommandParameters brokerInteractiveTokenCommandParameters) {
        super(str, str2, null);
        String loginHint;
        if (brokerInteractiveTokenCommandParameters.getBrokerAccount() != null) {
            loginHint = brokerInteractiveTokenCommandParameters.getBrokerAccount().getUsername();
        } else {
            loginHint = brokerInteractiveTokenCommandParameters.getLoginHint();
        }
        String localAccountId = brokerInteractiveTokenCommandParameters.getLocalAccountId();
        if (StringUtil.isNullOrEmpty(localAccountId)) {
            Logger.info(TAG, "Local account id is empty, attempting get user id from home account id");
            localAccountId = getUIdFromHomeAccountId(brokerInteractiveTokenCommandParameters.getHomeAccountId());
        }
        Authority authority = brokerInteractiveTokenCommandParameters.getAuthority();
        setAuthorityUrl(authority.getAuthorityURL().toString());
        String homeAccountId = brokerInteractiveTokenCommandParameters.getHomeAccountId();
        String value = homeAccountId != null ? StringUtil.getTenantInfo(homeAccountId).getValue() : null;
        if (StringUtil.isNullOrEmpty(value) && (authority instanceof AzureActiveDirectoryAuthority)) {
            value = ((AzureActiveDirectoryAuthority) authority).mAudience.getTenantId();
        }
        if (StringUtil.isNullOrEmpty(localAccountId)) {
            Logger.verbose(TAG, "IntuneAppProtectionPolicyException property user id was null or empty.");
        }
        if (StringUtil.isNullOrEmpty(loginHint)) {
            Logger.verbose(TAG, "IntuneAppProtectionPolicyException property upn was null or empty.");
        }
        if (StringUtil.isNullOrEmpty(value)) {
            Logger.verbose(TAG, "IntuneAppProtectionPolicyException property tenant id was null or empty.");
        }
        String str3 = TAG;
        Logger.verbose(str3, "Setting IntuneAppProtectionPolicyException properties");
        Logger.verbosePII(str3, String.format("Setting IntuneAppProtectionPolicyException properties.  AccountId: %s, UPN: %s, TenantId: %s", localAccountId, loginHint, value));
        setAccountUserId(localAccountId);
        setAccountUpn(loginHint);
        setTenantId(value);
    }

    public IntuneAppProtectionPolicyRequiredException(String str, String str2, BrokerSilentTokenCommandParameters brokerSilentTokenCommandParameters) {
        super(str, str2, null);
        String loginHint;
        if (brokerSilentTokenCommandParameters.getBrokerAccount() != null) {
            loginHint = brokerSilentTokenCommandParameters.getBrokerAccount().getUsername();
        } else {
            loginHint = brokerSilentTokenCommandParameters.getLoginHint();
        }
        setAccountUpn(loginHint);
        String localAccountId = brokerSilentTokenCommandParameters.getLocalAccountId();
        if (StringUtil.isNullOrEmpty(localAccountId)) {
            Logger.info(TAG, "Local account id is empty, attempting get user id from home account id");
            localAccountId = getUIdFromHomeAccountId(brokerSilentTokenCommandParameters.getHomeAccountId());
        }
        setAccountUserId(localAccountId);
        Authority authority = brokerSilentTokenCommandParameters.getAuthority();
        setAuthorityUrl(authority.getAuthorityURL().toString());
        String homeAccountId = brokerSilentTokenCommandParameters.getHomeAccountId();
        String value = homeAccountId != null ? StringUtil.getTenantInfo(homeAccountId).getValue() : null;
        if (StringUtil.isNullOrEmpty(value) && (authority instanceof AzureActiveDirectoryAuthority)) {
            value = ((AzureActiveDirectoryAuthority) authority).mAudience.getTenantId();
        }
        setTenantId(value);
    }
}
