package com.inmobi.media;

import android.graphics.RectF;
/* loaded from: classes4.dex */
public final class B {

    /* renamed from: a  reason: collision with root package name */
    public final RectF f21311a;

    /* renamed from: b  reason: collision with root package name */
    public final RectF f21312b;

    /* renamed from: c  reason: collision with root package name */
    public final RectF f21313c;

    /* renamed from: d  reason: collision with root package name */
    public final RectF f21314d;

    public B(RectF rectF, RectF rectF2, RectF rectF3, RectF rectF4) {
        this.f21311a = rectF;
        this.f21312b = rectF2;
        this.f21313c = rectF3;
        this.f21314d = rectF4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b10 = (B) obj;
        if (kotlin.jvm.internal.r.b(this.f21311a, b10.f21311a) && kotlin.jvm.internal.r.b(this.f21312b, b10.f21312b) && kotlin.jvm.internal.r.b(this.f21313c, b10.f21313c) && kotlin.jvm.internal.r.b(this.f21314d, b10.f21314d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        RectF rectF = this.f21311a;
        int i10 = 0;
        if (rectF == null) {
            hashCode = 0;
        } else {
            hashCode = rectF.hashCode();
        }
        int i11 = hashCode * 31;
        RectF rectF2 = this.f21312b;
        if (rectF2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = rectF2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        RectF rectF3 = this.f21313c;
        if (rectF3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = rectF3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        RectF rectF4 = this.f21314d;
        if (rectF4 != null) {
            i10 = rectF4.hashCode();
        }
        return i13 + i10;
    }

    public final String toString() {
        return "CurvedEdges(topLeft=" + this.f21311a + ", topRight=" + this.f21312b + ", bottomLeft=" + this.f21313c + ", bottomRight=" + this.f21314d + ')';
    }
}
