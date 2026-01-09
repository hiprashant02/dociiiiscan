package com.inmobi.media;

import com.inmobi.ads.InMobiAdRequestStatus;
/* loaded from: classes4.dex */
public final class K extends RuntimeException {

    /* renamed from: a  reason: collision with root package name */
    public final InMobiAdRequestStatus f21601a;

    /* renamed from: b  reason: collision with root package name */
    public final short f21602b;

    public K(InMobiAdRequestStatus status, short s10) {
        kotlin.jvm.internal.r.g(status, "status");
        this.f21601a = status;
        this.f21602b = s10;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f21601a.getMessage();
    }
}
