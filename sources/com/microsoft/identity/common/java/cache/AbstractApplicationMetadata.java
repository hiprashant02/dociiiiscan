package com.microsoft.identity.common.java.cache;

import md.c;
/* loaded from: classes4.dex */
public abstract class AbstractApplicationMetadata {
    @c("client_id")
    private String mClientId;
    @c("environment")
    private String mEnvironment;
    @c("application_uid")
    private int mUid;

    /* loaded from: classes4.dex */
    protected static class SerializedNames {
        static final String APPLICATION_UID = "application_uid";
        public static final String CLIENT_ID = "client_id";
        static final String ENVIRONMENT = "environment";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AbstractApplicationMetadata abstractApplicationMetadata = (AbstractApplicationMetadata) obj;
        if (this.mUid != abstractApplicationMetadata.mUid) {
            return false;
        }
        String str = this.mClientId;
        if (str == null ? abstractApplicationMetadata.mClientId != null : !str.equals(abstractApplicationMetadata.mClientId)) {
            return false;
        }
        String str2 = this.mEnvironment;
        String str3 = abstractApplicationMetadata.mEnvironment;
        if (str2 != null) {
            return str2.equals(str3);
        }
        if (str3 == null) {
            return true;
        }
        return false;
    }

    public String getClientId() {
        return this.mClientId;
    }

    public String getEnvironment() {
        return this.mEnvironment;
    }

    public int getUid() {
        return this.mUid;
    }

    public int hashCode() {
        int i10;
        String str = this.mClientId;
        int i11 = 0;
        if (str != null) {
            i10 = str.hashCode();
        } else {
            i10 = 0;
        }
        int i12 = i10 * 31;
        String str2 = this.mEnvironment;
        if (str2 != null) {
            i11 = str2.hashCode();
        }
        return ((i12 + i11) * 31) + this.mUid;
    }

    public void setClientId(String str) {
        this.mClientId = str;
    }

    public void setEnvironment(String str) {
        this.mEnvironment = str;
    }

    public void setUid(int i10) {
        this.mUid = i10;
    }
}
