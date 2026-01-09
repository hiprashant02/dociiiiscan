package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
/* loaded from: classes4.dex */
public final class O2 {

    /* renamed from: a  reason: collision with root package name */
    public final Config f21779a;

    /* renamed from: b  reason: collision with root package name */
    public final J2 f21780b;

    public O2(Config config, J2 j22) {
        kotlin.jvm.internal.r.g(config, "config");
        this.f21779a = config;
        this.f21780b = j22;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof O2)) {
            return false;
        }
        O2 o22 = (O2) obj;
        if (kotlin.jvm.internal.r.b(this.f21779a, o22.f21779a) && kotlin.jvm.internal.r.b(this.f21780b, o22.f21780b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = this.f21779a.hashCode() * 31;
        J2 j22 = this.f21780b;
        if (j22 == null) {
            hashCode = 0;
        } else {
            hashCode = j22.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public final String toString() {
        return "ConfigFetchInputs(config=" + this.f21779a + ", listener=" + this.f21780b + ')';
    }
}
