package com.inmobi.media;

import java.util.Map;
/* renamed from: com.inmobi.media.b2  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0816b2 {

    /* renamed from: a  reason: collision with root package name */
    public final int f22260a;

    /* renamed from: b  reason: collision with root package name */
    public final String f22261b;

    /* renamed from: c  reason: collision with root package name */
    public final Map f22262c;

    public C0816b2(int i10, int i11, String str) {
        str = (i11 & 2) != 0 ? null : str;
        this.f22260a = i10;
        this.f22261b = str;
        this.f22262c = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0816b2)) {
            return false;
        }
        C0816b2 c0816b2 = (C0816b2) obj;
        if (this.f22260a == c0816b2.f22260a && kotlin.jvm.internal.r.b(this.f22261b, c0816b2.f22261b) && kotlin.jvm.internal.r.b(this.f22262c, c0816b2.f22262c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = Integer.hashCode(this.f22260a) * 31;
        String str = this.f22261b;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode2 + hashCode) * 31;
        Map map = this.f22262c;
        if (map != null) {
            i10 = map.hashCode();
        }
        return i11 + i10;
    }

    public final String toString() {
        return "BusEvent(eventId=" + this.f22260a + ", eventMessage=" + this.f22261b + ", eventData=" + this.f22262c + ')';
    }

    public C0816b2(int i10, String str, Map map) {
        this.f22260a = i10;
        this.f22261b = str;
        this.f22262c = map;
    }
}
