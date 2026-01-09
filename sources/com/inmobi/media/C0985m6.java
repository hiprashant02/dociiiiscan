package com.inmobi.media;
/* renamed from: com.inmobi.media.m6  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0985m6 {

    /* renamed from: a  reason: collision with root package name */
    public final int f22710a;

    /* renamed from: b  reason: collision with root package name */
    public final Integer f22711b;

    public C0985m6(int i10) {
        this.f22710a = i10;
        this.f22711b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0985m6)) {
            return false;
        }
        C0985m6 c0985m6 = (C0985m6) obj;
        if (this.f22710a == c0985m6.f22710a && kotlin.jvm.internal.r.b(this.f22711b, c0985m6.f22711b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = Integer.hashCode(this.f22710a) * 31;
        Integer num = this.f22711b;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "OpenRequestResultData(result=" + this.f22710a + ", errorCode=" + this.f22711b + ')';
    }

    public C0985m6(int i10, Integer num) {
        this.f22710a = i10;
        this.f22711b = num;
    }
}
