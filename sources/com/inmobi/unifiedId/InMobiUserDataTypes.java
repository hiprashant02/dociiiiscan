package com.inmobi.unifiedId;

import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class InMobiUserDataTypes {
    private final String md5;
    private final String sha1;
    private final String sha256;

    /* loaded from: classes4.dex */
    public static final class Builder {

        /* renamed from: a  reason: collision with root package name */
        public String f23192a;

        /* renamed from: b  reason: collision with root package name */
        public String f23193b;

        /* renamed from: c  reason: collision with root package name */
        public String f23194c;

        public final InMobiUserDataTypes build() {
            return new InMobiUserDataTypes(this.f23192a, this.f23193b, this.f23194c);
        }

        public final Builder md5(String str) {
            this.f23192a = str;
            return this;
        }

        public final Builder sha1(String str) {
            this.f23193b = str;
            return this;
        }

        public final Builder sha256(String str) {
            this.f23194c = str;
            return this;
        }
    }

    public InMobiUserDataTypes(String str, String str2, String str3) {
        this.md5 = str;
        this.sha1 = str2;
        this.sha256 = str3;
    }

    public static /* synthetic */ InMobiUserDataTypes copy$default(InMobiUserDataTypes inMobiUserDataTypes, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = inMobiUserDataTypes.md5;
        }
        if ((i10 & 2) != 0) {
            str2 = inMobiUserDataTypes.sha1;
        }
        if ((i10 & 4) != 0) {
            str3 = inMobiUserDataTypes.sha256;
        }
        return inMobiUserDataTypes.copy(str, str2, str3);
    }

    public final String component1() {
        return this.md5;
    }

    public final String component2() {
        return this.sha1;
    }

    public final String component3() {
        return this.sha256;
    }

    public final InMobiUserDataTypes copy(String str, String str2, String str3) {
        return new InMobiUserDataTypes(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof InMobiUserDataTypes)) {
            return false;
        }
        InMobiUserDataTypes inMobiUserDataTypes = (InMobiUserDataTypes) obj;
        if (r.b(this.md5, inMobiUserDataTypes.md5) && r.b(this.sha1, inMobiUserDataTypes.sha1) && r.b(this.sha256, inMobiUserDataTypes.sha256)) {
            return true;
        }
        return false;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getSha1() {
        return this.sha1;
    }

    public final String getSha256() {
        return this.sha256;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        String str = this.md5;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.sha1;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.sha256;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return i12 + i10;
    }

    public String toString() {
        return "InMobiUserDataTypes(md5=" + this.md5 + ", sha1=" + this.sha1 + ", sha256=" + this.sha256 + ')';
    }
}
