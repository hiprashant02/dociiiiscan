package com.inmobi.unifiedId;

import java.util.HashMap;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class InMobiUserDataModel {

    /* renamed from: a  reason: collision with root package name */
    public final InMobiUserDataTypes f23186a;

    /* renamed from: b  reason: collision with root package name */
    public final InMobiUserDataTypes f23187b;

    /* renamed from: c  reason: collision with root package name */
    public final HashMap f23188c;

    /* loaded from: classes4.dex */
    public static final class Builder {

        /* renamed from: a  reason: collision with root package name */
        public InMobiUserDataTypes f23189a;

        /* renamed from: b  reason: collision with root package name */
        public InMobiUserDataTypes f23190b;

        /* renamed from: c  reason: collision with root package name */
        public HashMap f23191c;

        public final InMobiUserDataModel build() {
            return new InMobiUserDataModel(this.f23189a, this.f23190b, this.f23191c);
        }

        public final Builder emailId(InMobiUserDataTypes inMobiUserDataTypes) {
            this.f23190b = inMobiUserDataTypes;
            return this;
        }

        public final Builder extras(HashMap<String, String> hashMap) {
            this.f23191c = hashMap;
            return this;
        }

        public final Builder phoneNumber(InMobiUserDataTypes inMobiUserDataTypes) {
            this.f23189a = inMobiUserDataTypes;
            return this;
        }
    }

    public InMobiUserDataModel(InMobiUserDataTypes inMobiUserDataTypes, InMobiUserDataTypes inMobiUserDataTypes2, HashMap<String, String> hashMap) {
        this.f23186a = inMobiUserDataTypes;
        this.f23187b = inMobiUserDataTypes2;
        this.f23188c = hashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InMobiUserDataModel copy$default(InMobiUserDataModel inMobiUserDataModel, InMobiUserDataTypes inMobiUserDataTypes, InMobiUserDataTypes inMobiUserDataTypes2, HashMap hashMap, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            inMobiUserDataTypes = inMobiUserDataModel.f23186a;
        }
        if ((i10 & 2) != 0) {
            inMobiUserDataTypes2 = inMobiUserDataModel.f23187b;
        }
        if ((i10 & 4) != 0) {
            hashMap = inMobiUserDataModel.f23188c;
        }
        return inMobiUserDataModel.copy(inMobiUserDataTypes, inMobiUserDataTypes2, hashMap);
    }

    public final InMobiUserDataTypes component1() {
        return this.f23186a;
    }

    public final InMobiUserDataTypes component2() {
        return this.f23187b;
    }

    public final HashMap<String, String> component3() {
        return this.f23188c;
    }

    public final InMobiUserDataModel copy(InMobiUserDataTypes inMobiUserDataTypes, InMobiUserDataTypes inMobiUserDataTypes2, HashMap<String, String> hashMap) {
        return new InMobiUserDataModel(inMobiUserDataTypes, inMobiUserDataTypes2, hashMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InMobiUserDataModel)) {
            return false;
        }
        InMobiUserDataModel inMobiUserDataModel = (InMobiUserDataModel) obj;
        if (r.b(this.f23186a, inMobiUserDataModel.f23186a) && r.b(this.f23187b, inMobiUserDataModel.f23187b) && r.b(this.f23188c, inMobiUserDataModel.f23188c)) {
            return true;
        }
        return false;
    }

    public final InMobiUserDataTypes getEmailId() {
        return this.f23187b;
    }

    public final HashMap<String, String> getExtras() {
        return this.f23188c;
    }

    public final InMobiUserDataTypes getPhoneNumber() {
        return this.f23186a;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        InMobiUserDataTypes inMobiUserDataTypes = this.f23186a;
        int i10 = 0;
        if (inMobiUserDataTypes == null) {
            hashCode = 0;
        } else {
            hashCode = inMobiUserDataTypes.hashCode();
        }
        int i11 = hashCode * 31;
        InMobiUserDataTypes inMobiUserDataTypes2 = this.f23187b;
        if (inMobiUserDataTypes2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = inMobiUserDataTypes2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        HashMap hashMap = this.f23188c;
        if (hashMap != null) {
            i10 = hashMap.hashCode();
        }
        return i12 + i10;
    }

    public String toString() {
        return "InMobiUserDataModel(phoneNumber=" + this.f23186a + ", emailId=" + this.f23187b + ", extras=" + this.f23188c + ')';
    }
}
