package com.microsoft.identity.common.java.providers.microsoft.azureactivedirectory;

import java.util.ArrayList;
import java.util.List;
import md.c;
/* loaded from: classes4.dex */
public class AzureActiveDirectoryCloud {
    @c("aliases")
    private List<String> mCloudHostAliases;
    private boolean mIsValidated;
    @c("preferred_cache")
    private final String mPreferredCacheHostName;
    @c("preferred_network")
    private final String mPreferredNetworkHostName;

    public AzureActiveDirectoryCloud(boolean z10) {
        this.mIsValidated = z10;
        this.mPreferredNetworkHostName = null;
        this.mPreferredCacheHostName = null;
    }

    protected boolean canEqual(Object obj) {
        return obj instanceof AzureActiveDirectoryCloud;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AzureActiveDirectoryCloud)) {
            return false;
        }
        AzureActiveDirectoryCloud azureActiveDirectoryCloud = (AzureActiveDirectoryCloud) obj;
        if (!azureActiveDirectoryCloud.canEqual(this)) {
            return false;
        }
        String str = this.mPreferredNetworkHostName;
        String str2 = azureActiveDirectoryCloud.mPreferredNetworkHostName;
        if (str != null ? !str.equals(str2) : str2 != null) {
            return false;
        }
        String str3 = this.mPreferredCacheHostName;
        String str4 = azureActiveDirectoryCloud.mPreferredCacheHostName;
        if (str3 != null ? str3.equals(str4) : str4 == null) {
            return true;
        }
        return false;
    }

    public List<String> getHostAliases() {
        return this.mCloudHostAliases;
    }

    public String getPreferredCacheHostName() {
        return this.mPreferredCacheHostName;
    }

    public String getPreferredNetworkHostName() {
        return this.mPreferredNetworkHostName;
    }

    public int hashCode() {
        int hashCode;
        String str = this.mPreferredNetworkHostName;
        int i10 = 43;
        if (str == null) {
            hashCode = 43;
        } else {
            hashCode = str.hashCode();
        }
        String str2 = this.mPreferredCacheHostName;
        int i11 = (hashCode + 59) * 59;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return i11 + i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean isValidated() {
        return this.mIsValidated;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setIsValidated(boolean z10) {
        this.mIsValidated = z10;
    }

    public AzureActiveDirectoryCloud(String str, String str2, List<String> list) {
        this.mPreferredNetworkHostName = str;
        this.mPreferredCacheHostName = str2;
        ArrayList arrayList = new ArrayList();
        this.mCloudHostAliases = arrayList;
        arrayList.addAll(list);
        this.mIsValidated = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public AzureActiveDirectoryCloud(String str, String str2) {
        this.mPreferredNetworkHostName = str;
        this.mPreferredCacheHostName = str2;
        this.mIsValidated = true;
    }
}
