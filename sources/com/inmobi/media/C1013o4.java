package com.inmobi.media;
/* renamed from: com.inmobi.media.o4  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1013o4 {

    /* renamed from: a  reason: collision with root package name */
    public final float f22786a;

    /* renamed from: b  reason: collision with root package name */
    public final float f22787b;

    /* renamed from: c  reason: collision with root package name */
    public final int f22788c;

    /* renamed from: d  reason: collision with root package name */
    public final int f22789d;

    public C1013o4(float f10, float f11, int i10, int i11) {
        this.f22786a = f10;
        this.f22787b = f11;
        this.f22788c = i10;
        this.f22789d = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1013o4)) {
            return false;
        }
        C1013o4 c1013o4 = (C1013o4) obj;
        if (Float.compare(this.f22786a, c1013o4.f22786a) == 0 && Float.compare(this.f22787b, c1013o4.f22787b) == 0 && this.f22788c == c1013o4.f22788c && this.f22789d == c1013o4.f22789d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = Float.hashCode(this.f22787b);
        int hashCode2 = Integer.hashCode(this.f22788c);
        return Integer.hashCode(this.f22789d) + ((hashCode2 + ((hashCode + (Float.hashCode(this.f22786a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "ExposureRectangle(x=" + this.f22786a + ", y=" + this.f22787b + ", width=" + this.f22788c + ", height=" + this.f22789d + ')';
    }
}
