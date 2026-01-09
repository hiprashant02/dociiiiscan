package com.inmobi.media;
/* loaded from: classes4.dex */
public final class O3 {

    /* renamed from: a  reason: collision with root package name */
    public final int f21781a;

    /* renamed from: b  reason: collision with root package name */
    public final int f21782b;

    /* renamed from: c  reason: collision with root package name */
    public final float f21783c;

    public O3(int i10, float f10, int i11) {
        this.f21781a = i10;
        this.f21782b = i11;
        this.f21783c = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O3)) {
            return false;
        }
        O3 o32 = (O3) obj;
        if (this.f21781a == o32.f21781a && this.f21782b == o32.f21782b && Float.compare(this.f21783c, o32.f21783c) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.f21782b);
        return Float.hashCode(this.f21783c) + ((hashCode + (Integer.hashCode(this.f21781a) * 31)) * 31);
    }

    public final String toString() {
        return "DisplayProperties(width=" + this.f21781a + ", height=" + this.f21782b + ", density=" + this.f21783c + ')';
    }
}
