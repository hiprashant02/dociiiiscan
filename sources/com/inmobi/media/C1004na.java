package com.inmobi.media;
/* renamed from: com.inmobi.media.na  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1004na extends AbstractC1034pa {

    /* renamed from: a  reason: collision with root package name */
    public final int f22770a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22771b;

    public C1004na(String message, int i10) {
        kotlin.jvm.internal.r.g(message, "message");
        this.f22770a = i10;
        this.f22771b = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1004na)) {
            return false;
        }
        C1004na c1004na = (C1004na) obj;
        if (this.f22770a == c1004na.f22770a && kotlin.jvm.internal.r.b(this.f22771b, c1004na.f22771b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f22771b.hashCode() + (Integer.hashCode(this.f22770a) * 31);
    }

    public final String toString() {
        return "Failure(statusCode=" + this.f22770a + ", message=" + this.f22771b + ')';
    }
}
