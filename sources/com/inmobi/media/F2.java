package com.inmobi.media;
/* loaded from: classes4.dex */
public final class F2 {

    /* renamed from: a  reason: collision with root package name */
    public final String f21481a;

    /* renamed from: b  reason: collision with root package name */
    public final String f21482b;

    public F2(String url, String accountId) {
        kotlin.jvm.internal.r.g(url, "url");
        kotlin.jvm.internal.r.g(accountId, "accountId");
        this.f21481a = url;
        this.f21482b = accountId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F2)) {
            return false;
        }
        F2 f22 = (F2) obj;
        if (kotlin.jvm.internal.r.b(this.f21481a, f22.f21481a) && kotlin.jvm.internal.r.b(this.f21482b, f22.f21482b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f21482b.hashCode() + (this.f21481a.hashCode() * 31);
    }

    public final String toString() {
        return "ConfigIdentifier(url=" + this.f21481a + ", accountId=" + this.f21482b + ')';
    }
}
