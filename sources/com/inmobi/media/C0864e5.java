package com.inmobi.media;
/* renamed from: com.inmobi.media.e5  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0864e5 {

    /* renamed from: a  reason: collision with root package name */
    public final B6 f22429a;

    /* renamed from: b  reason: collision with root package name */
    public final double f22430b;

    public C0864e5(B6 logLevel, double d10) {
        kotlin.jvm.internal.r.g(logLevel, "logLevel");
        this.f22429a = logLevel;
        this.f22430b = d10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0864e5)) {
            return false;
        }
        C0864e5 c0864e5 = (C0864e5) obj;
        if (this.f22429a == c0864e5.f22429a && Double.compare(this.f22430b, c0864e5.f22430b) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.f22430b) + (this.f22429a.hashCode() * 31);
    }

    public final String toString() {
        return "LoggerConfiguration(logLevel=" + this.f22429a + ", samplingFactor=" + this.f22430b + ')';
    }
}
