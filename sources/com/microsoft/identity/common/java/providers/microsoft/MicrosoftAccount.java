package com.microsoft.identity.common.java.providers.microsoft;

import com.microsoft.identity.common.java.BaseAccount;
import com.microsoft.identity.common.java.logging.Logger;
import com.microsoft.identity.common.java.providers.microsoft.azureactivedirectory.ClientInfo;
import com.microsoft.identity.common.java.providers.oauth2.IDToken;
import com.microsoft.identity.common.java.util.CopyUtil;
import com.microsoft.identity.common.java.util.SchemaUtil;
import com.microsoft.identity.common.java.util.StringUtil;
import gj.a;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Map;
import lombok.NonNull;
/* loaded from: classes4.dex */
public abstract class MicrosoftAccount extends BaseAccount {
    public static final String AUTHORITY_TYPE_MS_STS = "MSSTS";
    private static final String TAG = "MicrosoftAccount";
    private String mDisplayableId;
    private String mEnvironment;
    private String mFamilyName;
    private String mGivenName;
    private IDToken mIDToken;
    private String mMiddleName;
    private String mName;
    private URL mPasswordChangeUrl;
    private Date mPasswordExpiresOn;
    private String mRawClientInfo;
    private String mTenantId;
    private String mUid;
    private String mUserId;
    private String mUtid;

    public MicrosoftAccount() {
        String str = TAG;
        Logger.verbose(str, "Init: " + str);
    }

    private String getUserId(Map<String, ?> map) {
        if (!StringUtil.isNullOrEmpty((String) map.get("oid"))) {
            Logger.info(TAG + ":getUniqueId", "Using ObjectId as uniqueId");
            return (String) map.get("oid");
        } else if (StringUtil.isNullOrEmpty((String) map.get("sub"))) {
            return null;
        } else {
            Logger.info(TAG + ":getUniqueId", "Using Subject as uniqueId");
            return (String) map.get("sub");
        }
    }

    protected boolean canEqual(Object obj) {
        return obj instanceof MicrosoftAccount;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MicrosoftAccount)) {
            return false;
        }
        MicrosoftAccount microsoftAccount = (MicrosoftAccount) obj;
        if (!microsoftAccount.canEqual(this) || !super.equals(obj)) {
            return false;
        }
        String displayableId = getDisplayableId();
        String displayableId2 = microsoftAccount.getDisplayableId();
        if (displayableId != null ? !displayableId.equals(displayableId2) : displayableId2 != null) {
            return false;
        }
        String userId = getUserId();
        String userId2 = microsoftAccount.getUserId();
        if (userId != null ? !userId.equals(userId2) : userId2 != null) {
            return false;
        }
        String name = getName();
        String name2 = microsoftAccount.getName();
        if (name != null ? !name.equals(name2) : name2 != null) {
            return false;
        }
        String uid = getUid();
        String uid2 = microsoftAccount.getUid();
        if (uid != null ? !uid.equals(uid2) : uid2 != null) {
            return false;
        }
        String utid = getUtid();
        String utid2 = microsoftAccount.getUtid();
        if (utid != null ? !utid.equals(utid2) : utid2 != null) {
            return false;
        }
        IDToken iDToken = getIDToken();
        IDToken iDToken2 = microsoftAccount.getIDToken();
        if (iDToken != null ? !iDToken.equals(iDToken2) : iDToken2 != null) {
            return false;
        }
        URL passwordChangeUrl = getPasswordChangeUrl();
        URL passwordChangeUrl2 = microsoftAccount.getPasswordChangeUrl();
        if (passwordChangeUrl != null ? !passwordChangeUrl.equals(passwordChangeUrl2) : passwordChangeUrl2 != null) {
            return false;
        }
        Date passwordExpiresOn = getPasswordExpiresOn();
        Date passwordExpiresOn2 = microsoftAccount.getPasswordExpiresOn();
        if (passwordExpiresOn != null ? !passwordExpiresOn.equals(passwordExpiresOn2) : passwordExpiresOn2 != null) {
            return false;
        }
        String str = this.mTenantId;
        String str2 = microsoftAccount.mTenantId;
        if (str != null ? !str.equals(str2) : str2 != null) {
            return false;
        }
        String str3 = this.mGivenName;
        String str4 = microsoftAccount.mGivenName;
        if (str3 != null ? !str3.equals(str4) : str4 != null) {
            return false;
        }
        String familyName = getFamilyName();
        String familyName2 = microsoftAccount.getFamilyName();
        if (familyName != null ? !familyName.equals(familyName2) : familyName2 != null) {
            return false;
        }
        String middleName = getMiddleName();
        String middleName2 = microsoftAccount.getMiddleName();
        if (middleName != null ? !middleName.equals(middleName2) : middleName2 != null) {
            return false;
        }
        String environment = getEnvironment();
        String environment2 = microsoftAccount.getEnvironment();
        if (environment != null ? !environment.equals(environment2) : environment2 != null) {
            return false;
        }
        String str5 = this.mRawClientInfo;
        String str6 = microsoftAccount.mRawClientInfo;
        if (str5 != null ? str5.equals(str6) : str6 == null) {
            return true;
        }
        return false;
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public synchronized String getAlternativeAccountId() {
        return SchemaUtil.getAlternativeAccountId(this.mIDToken);
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public synchronized String getAvatarUrl() {
        return SchemaUtil.getAvatarUrl(this.mIDToken);
    }

    @Override // com.microsoft.identity.common.java.BaseAccount
    public synchronized List<String> getCacheIdentifiers() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        String str = this.mDisplayableId;
        if (str != null) {
            arrayList.add(str);
        }
        String str2 = this.mUserId;
        if (str2 != null) {
            arrayList.add(str2);
        }
        if (getUniqueIdentifier() != null) {
            arrayList.add(getUniqueIdentifier());
        }
        return arrayList;
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public synchronized String getClientInfo() {
        return this.mRawClientInfo;
    }

    public synchronized String getDisplayableId() {
        return this.mDisplayableId;
    }

    protected abstract String getDisplayableIdFromClaims(Map<String, ?> map);

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public synchronized String getEnvironment() {
        return this.mEnvironment;
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public synchronized String getFamilyName() {
        return this.mFamilyName;
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public synchronized String getFirstName() {
        return this.mGivenName;
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public synchronized String getHomeAccountId() {
        return getUid() + "." + getUtid();
    }

    public synchronized IDToken getIDToken() {
        return this.mIDToken;
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public synchronized String getLocalAccountId() {
        return getUserId();
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public synchronized String getMiddleName() {
        return this.mMiddleName;
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public synchronized String getName() {
        return this.mName;
    }

    public synchronized URL getPasswordChangeUrl() {
        return this.mPasswordChangeUrl;
    }

    public synchronized Date getPasswordExpiresOn() {
        return CopyUtil.copyIfNotNull(this.mPasswordExpiresOn);
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public synchronized String getRealm() {
        return this.mTenantId;
    }

    public synchronized String getUid() {
        return this.mUid;
    }

    @Override // com.microsoft.identity.common.java.BaseAccount
    public synchronized String getUniqueIdentifier() {
        return a.f(StringUtil.toByteArray(this.mUid), 10) + "." + a.f(StringUtil.toByteArray(this.mUtid), 10);
    }

    @Override // com.microsoft.identity.common.java.dto.IAccountRecord
    public synchronized String getUsername() {
        return getDisplayableId();
    }

    public synchronized String getUtid() {
        return this.mUtid;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int hashCode10;
        int hashCode11;
        int hashCode12;
        int hashCode13;
        int hashCode14 = super.hashCode();
        String displayableId = getDisplayableId();
        int i10 = hashCode14 * 59;
        int i11 = 43;
        if (displayableId == null) {
            hashCode = 43;
        } else {
            hashCode = displayableId.hashCode();
        }
        int i12 = i10 + hashCode;
        String userId = getUserId();
        int i13 = i12 * 59;
        if (userId == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = userId.hashCode();
        }
        int i14 = i13 + hashCode2;
        String name = getName();
        int i15 = i14 * 59;
        if (name == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = name.hashCode();
        }
        int i16 = i15 + hashCode3;
        String uid = getUid();
        int i17 = i16 * 59;
        if (uid == null) {
            hashCode4 = 43;
        } else {
            hashCode4 = uid.hashCode();
        }
        int i18 = i17 + hashCode4;
        String utid = getUtid();
        int i19 = i18 * 59;
        if (utid == null) {
            hashCode5 = 43;
        } else {
            hashCode5 = utid.hashCode();
        }
        int i20 = i19 + hashCode5;
        IDToken iDToken = getIDToken();
        int i21 = i20 * 59;
        if (iDToken == null) {
            hashCode6 = 43;
        } else {
            hashCode6 = iDToken.hashCode();
        }
        int i22 = i21 + hashCode6;
        URL passwordChangeUrl = getPasswordChangeUrl();
        int i23 = i22 * 59;
        if (passwordChangeUrl == null) {
            hashCode7 = 43;
        } else {
            hashCode7 = passwordChangeUrl.hashCode();
        }
        int i24 = i23 + hashCode7;
        Date passwordExpiresOn = getPasswordExpiresOn();
        int i25 = i24 * 59;
        if (passwordExpiresOn == null) {
            hashCode8 = 43;
        } else {
            hashCode8 = passwordExpiresOn.hashCode();
        }
        int i26 = i25 + hashCode8;
        String str = this.mTenantId;
        int i27 = i26 * 59;
        if (str == null) {
            hashCode9 = 43;
        } else {
            hashCode9 = str.hashCode();
        }
        int i28 = i27 + hashCode9;
        String str2 = this.mGivenName;
        int i29 = i28 * 59;
        if (str2 == null) {
            hashCode10 = 43;
        } else {
            hashCode10 = str2.hashCode();
        }
        int i30 = i29 + hashCode10;
        String familyName = getFamilyName();
        int i31 = i30 * 59;
        if (familyName == null) {
            hashCode11 = 43;
        } else {
            hashCode11 = familyName.hashCode();
        }
        int i32 = i31 + hashCode11;
        String middleName = getMiddleName();
        int i33 = i32 * 59;
        if (middleName == null) {
            hashCode12 = 43;
        } else {
            hashCode12 = middleName.hashCode();
        }
        int i34 = i33 + hashCode12;
        String environment = getEnvironment();
        int i35 = i34 * 59;
        if (environment == null) {
            hashCode13 = 43;
        } else {
            hashCode13 = environment.hashCode();
        }
        int i36 = i35 + hashCode13;
        String str3 = this.mRawClientInfo;
        int i37 = i36 * 59;
        if (str3 != null) {
            i11 = str3.hashCode();
        }
        return i37 + i11;
    }

    public synchronized void setDisplayableId(String str) {
        this.mDisplayableId = str;
    }

    public synchronized void setEnvironment(String str) {
        this.mEnvironment = str;
    }

    public synchronized void setFamilyName(String str) {
        this.mFamilyName = str;
    }

    public synchronized void setFirstName(String str) {
        this.mGivenName = str;
    }

    public synchronized void setName(String str) {
        this.mName = str;
    }

    public synchronized void setUid(String str) {
        this.mUid = str;
    }

    synchronized void setUserId(String str) {
        this.mUserId = str;
    }

    public synchronized void setUtid(String str) {
        this.mUtid = str;
    }

    public synchronized String toString() {
        return "MicrosoftAccount{mDisplayableId='" + this.mDisplayableId + "', mUserId='" + this.mUserId + "', mName='" + this.mName + "', mUid='" + this.mUid + "', mUtid='" + this.mUtid + "', mIDToken=" + this.mIDToken + ", mPasswordChangeUrl=" + this.mPasswordChangeUrl + ", mPasswordExpiresOn=" + this.mPasswordExpiresOn + ", mTenantId='" + this.mTenantId + "', mGivenName='" + this.mGivenName + "', mFamilyName='" + this.mFamilyName + "'} " + super.toString();
    }

    public MicrosoftAccount(@NonNull IDToken iDToken, @NonNull ClientInfo clientInfo) {
        if (iDToken == null) {
            throw new NullPointerException("idToken is marked non-null but is null");
        }
        if (clientInfo != null) {
            String str = TAG;
            Logger.verbose(str, "Init: " + str);
            this.mIDToken = iDToken;
            this.mRawClientInfo = clientInfo.getRawClientInfo();
            Map<String, ?> tokenClaims = iDToken.getTokenClaims();
            this.mUserId = getUserId(tokenClaims);
            this.mDisplayableId = getDisplayableIdFromClaims(tokenClaims);
            this.mName = (String) tokenClaims.get("name");
            this.mGivenName = (String) tokenClaims.get("given_name");
            this.mFamilyName = (String) tokenClaims.get("family_name");
            this.mMiddleName = (String) tokenClaims.get("middle_name");
            if (!StringUtil.isNullOrEmpty((String) tokenClaims.get("tid"))) {
                this.mTenantId = (String) tokenClaims.get("tid");
            } else if (!StringUtil.isNullOrEmpty(clientInfo.getUtid())) {
                Logger.warnPII(str, "realm is not returned from server. Use utid as realm.");
                this.mTenantId = clientInfo.getUtid();
            } else {
                Logger.warnPII(str, "realm and utid is not returned from server. Use empty string as default tid.");
                this.mTenantId = "";
            }
            this.mUid = clientInfo.getUid();
            this.mUtid = clientInfo.getUtid();
            Object obj = tokenClaims.get("pwd_exp");
            long parseLong = obj != null ? Long.parseLong(obj.toString()) : 0L;
            if (parseLong > 0) {
                GregorianCalendar gregorianCalendar = new GregorianCalendar();
                gregorianCalendar.add(13, (int) parseLong);
                this.mPasswordExpiresOn = gregorianCalendar.getTime();
            }
            this.mPasswordChangeUrl = null;
            String str2 = (String) tokenClaims.get("pwd_url");
            if (StringUtil.isNullOrEmpty(str2)) {
                return;
            }
            try {
                this.mPasswordChangeUrl = new URL(str2);
                return;
            } catch (MalformedURLException e10) {
                Logger.error(TAG, "Failed to parse passwordChangeUrl.", e10);
                return;
            }
        }
        throw new NullPointerException("clientInfo is marked non-null but is null");
    }

    public synchronized String getUserId() {
        return this.mUserId;
    }
}
