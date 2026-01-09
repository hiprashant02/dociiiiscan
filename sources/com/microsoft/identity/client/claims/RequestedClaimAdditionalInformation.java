package com.microsoft.identity.client.claims;

import java.util.ArrayList;
import java.util.List;
import md.c;
/* loaded from: classes4.dex */
public class RequestedClaimAdditionalInformation {
    @c("essential")
    private Boolean mEssential = Boolean.FALSE;
    @c("values")
    private List<Object> mValues = new ArrayList();
    @c("value")
    private Object mValue = null;

    /* loaded from: classes4.dex */
    public static final class SerializedNames {
        static final String ESSENTIAL = "essential";
        static final String VALUE = "value";
        static final String VALUES = "values";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RequestedClaimAdditionalInformation)) {
            return false;
        }
        RequestedClaimAdditionalInformation requestedClaimAdditionalInformation = (RequestedClaimAdditionalInformation) obj;
        Boolean bool = this.mEssential;
        if (bool == null ? requestedClaimAdditionalInformation.mEssential != null : !bool.equals(requestedClaimAdditionalInformation.mEssential)) {
            return false;
        }
        List<Object> list = this.mValues;
        if (list == null ? requestedClaimAdditionalInformation.mValues != null : !list.equals(requestedClaimAdditionalInformation.mValues)) {
            return false;
        }
        Object obj2 = this.mValue;
        Object obj3 = requestedClaimAdditionalInformation.mValue;
        if (obj2 != null) {
            return obj2.equals(obj3);
        }
        if (obj3 == null) {
            return true;
        }
        return false;
    }

    public Boolean getEssential() {
        return this.mEssential;
    }

    public Object getValue() {
        return this.mValue;
    }

    public List<Object> getValues() {
        return this.mValues;
    }

    public int hashCode() {
        int i10;
        int i11;
        Boolean bool = this.mEssential;
        int i12 = 0;
        if (bool != null) {
            i10 = bool.hashCode();
        } else {
            i10 = 0;
        }
        int i13 = i10 * 31;
        List<Object> list = this.mValues;
        if (list != null) {
            i11 = list.hashCode();
        } else {
            i11 = 0;
        }
        int i14 = (i13 + i11) * 31;
        Object obj = this.mValue;
        if (obj != null) {
            i12 = obj.hashCode();
        }
        return i14 + i12;
    }

    public void setEssential(Boolean bool) {
        this.mEssential = bool;
    }

    public void setValue(Object obj) {
        this.mValue = obj;
    }

    public void setValues(List<Object> list) {
        this.mValues = list;
    }
}
