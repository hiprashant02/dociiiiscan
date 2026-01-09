package com.inmobi.media;

import com.inmobi.commons.core.configs.SignalsConfig;
/* renamed from: com.inmobi.media.u9  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1103u9 {

    /* renamed from: a  reason: collision with root package name */
    public final String f23032a;

    /* renamed from: b  reason: collision with root package name */
    public final String f23033b;

    /* renamed from: c  reason: collision with root package name */
    public final SignalsConfig.NovatiqConfig f23034c;

    public C1103u9(String hyperId, String spHost, SignalsConfig.NovatiqConfig novatiqConfig) {
        kotlin.jvm.internal.r.g(hyperId, "hyperId");
        kotlin.jvm.internal.r.g("i6i", "sspId");
        kotlin.jvm.internal.r.g(spHost, "spHost");
        kotlin.jvm.internal.r.g("inmobi", "pubId");
        kotlin.jvm.internal.r.g(novatiqConfig, "novatiqConfig");
        this.f23032a = hyperId;
        this.f23033b = spHost;
        this.f23034c = novatiqConfig;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1103u9)) {
            return false;
        }
        C1103u9 c1103u9 = (C1103u9) obj;
        if (kotlin.jvm.internal.r.b(this.f23032a, c1103u9.f23032a) && kotlin.jvm.internal.r.b("i6i", "i6i") && kotlin.jvm.internal.r.b(this.f23033b, c1103u9.f23033b) && kotlin.jvm.internal.r.b("inmobi", "inmobi") && kotlin.jvm.internal.r.b(this.f23034c, c1103u9.f23034c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f23033b.hashCode();
        return this.f23034c.hashCode() + ((((hashCode + (((this.f23032a.hashCode() * 31) + 102684) * 31)) * 31) - 1183962098) * 31);
    }

    public final String toString() {
        return "NovatiqData(hyperId=" + this.f23032a + ", sspId=i6i, spHost=" + this.f23033b + ", pubId=inmobi, novatiqConfig=" + this.f23034c + ')';
    }
}
