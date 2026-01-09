package com.inmobi.media;

import java.util.ArrayList;
/* renamed from: com.inmobi.media.n4  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0998n4 {

    /* renamed from: a  reason: collision with root package name */
    public final float f22762a;

    /* renamed from: b  reason: collision with root package name */
    public final C1013o4 f22763b;

    /* renamed from: c  reason: collision with root package name */
    public final ArrayList f22764c;

    public C0998n4(float f10, C1013o4 c1013o4, ArrayList arrayList) {
        this.f22762a = f10;
        this.f22763b = c1013o4;
        this.f22764c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0998n4)) {
            return false;
        }
        C0998n4 c0998n4 = (C0998n4) obj;
        if (Float.compare(this.f22762a, c0998n4.f22762a) == 0 && kotlin.jvm.internal.r.b(this.f22763b, c0998n4.f22763b) && kotlin.jvm.internal.r.b(this.f22764c, c0998n4.f22764c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = Float.hashCode(this.f22762a) * 31;
        C1013o4 c1013o4 = this.f22763b;
        int i10 = 0;
        if (c1013o4 == null) {
            hashCode = 0;
        } else {
            hashCode = c1013o4.hashCode();
        }
        int i11 = (hashCode2 + hashCode) * 31;
        ArrayList arrayList = this.f22764c;
        if (arrayList != null) {
            i10 = arrayList.hashCode();
        }
        return i11 + i10;
    }

    public final String toString() {
        return "ExposureMetrics(exposedPercentage=" + this.f22762a + ", visibleRectangle=" + this.f22763b + ", occlusionRectangles=" + this.f22764c + ')';
    }
}
