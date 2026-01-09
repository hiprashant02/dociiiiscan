package com.inmobi.media;
/* loaded from: classes4.dex */
public final class N2 {

    /* renamed from: a  reason: collision with root package name */
    public final byte f21742a;

    /* renamed from: b  reason: collision with root package name */
    public final String f21743b;

    public N2(byte b10, String str) {
        this.f21742a = b10;
        this.f21743b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N2)) {
            return false;
        }
        N2 n22 = (N2) obj;
        if (this.f21742a == n22.f21742a && kotlin.jvm.internal.r.b(this.f21743b, n22.f21743b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = Byte.hashCode(this.f21742a) * 31;
        String str = this.f21743b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "ConfigError(errorCode=" + ((int) this.f21742a) + ", errorMessage=" + this.f21743b + ')';
    }
}
