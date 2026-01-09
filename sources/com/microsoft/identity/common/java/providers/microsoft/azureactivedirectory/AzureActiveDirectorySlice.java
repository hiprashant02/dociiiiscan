package com.microsoft.identity.common.java.providers.microsoft.azureactivedirectory;

import md.c;
/* loaded from: classes4.dex */
public class AzureActiveDirectorySlice {
    public static final String DC_PARAMETER = "dc";
    public static final String SLICE_PARAMETER = "slice";
    @c(DC_PARAMETER)
    private String mDataCenter;
    @c(SLICE_PARAMETER)
    private String mSlice;

    public AzureActiveDirectorySlice() {
    }

    public AzureActiveDirectorySlice(String str, String str2) {
        this.mSlice = str;
        this.mDataCenter = str2;
    }

    protected boolean canEqual(Object obj) {
        return obj instanceof AzureActiveDirectorySlice;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AzureActiveDirectorySlice)) {
            return false;
        }
        AzureActiveDirectorySlice azureActiveDirectorySlice = (AzureActiveDirectorySlice) obj;
        if (!azureActiveDirectorySlice.canEqual(this)) {
            return false;
        }
        String slice = getSlice();
        String slice2 = azureActiveDirectorySlice.getSlice();
        if (slice != null ? !slice.equals(slice2) : slice2 != null) {
            return false;
        }
        String dataCenter = getDataCenter();
        String dataCenter2 = azureActiveDirectorySlice.getDataCenter();
        if (dataCenter != null ? dataCenter.equals(dataCenter2) : dataCenter2 == null) {
            return true;
        }
        return false;
    }

    public String getDataCenter() {
        return this.mDataCenter;
    }

    public String getSlice() {
        return this.mSlice;
    }

    public int hashCode() {
        int hashCode;
        String slice = getSlice();
        int i10 = 43;
        if (slice == null) {
            hashCode = 43;
        } else {
            hashCode = slice.hashCode();
        }
        String dataCenter = getDataCenter();
        int i11 = (hashCode + 59) * 59;
        if (dataCenter != null) {
            i10 = dataCenter.hashCode();
        }
        return i11 + i10;
    }

    public void setDataCenter(String str) {
        this.mDataCenter = str;
    }

    public void setSlice(String str) {
        this.mSlice = str;
    }
}
