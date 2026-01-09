package com.inmobi.media;
/* renamed from: com.inmobi.media.i9  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0928i9 {

    /* renamed from: a  reason: collision with root package name */
    public final EnumC0833c4 f22567a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22568b;

    public C0928i9(EnumC0833c4 errorCode, String str) {
        kotlin.jvm.internal.r.g(errorCode, "errorCode");
        this.f22567a = errorCode;
        this.f22568b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0928i9)) {
            return false;
        }
        C0928i9 c0928i9 = (C0928i9) obj;
        if (this.f22567a == c0928i9.f22567a && kotlin.jvm.internal.r.b(this.f22568b, c0928i9.f22568b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.f22567a.hashCode() * 31;
        String str = this.f22568b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "NetworkError(errorCode=" + this.f22567a + ", errorMessage=" + this.f22568b + ')';
    }
}
