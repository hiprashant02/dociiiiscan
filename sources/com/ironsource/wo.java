package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;
/* loaded from: classes4.dex */
public final class wo {

    /* renamed from: a  reason: collision with root package name */
    private final e2 f28296a;

    public wo(e2 eventsWrapper) {
        kotlin.jvm.internal.r.g(eventsWrapper, "eventsWrapper");
        this.f28296a = eventsWrapper;
    }

    public final void a() {
        this.f28296a.a(b2.OPERATIONAL_LOAD_AD, new HashMap());
    }

    public final void b() {
        this.f28296a.a(b2.PAUSE_AD, null);
    }

    public final void c() {
        this.f28296a.a(b2.RESUME_AD, null);
    }

    public final void a(long j10) {
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j10));
        this.f28296a.a(b2.OPERATIONAL_LOAD_SUCCESS, hashMap);
    }

    public final void a(long j10, int i10, String reason) {
        kotlin.jvm.internal.r.g(reason, "reason");
        HashMap hashMap = new HashMap();
        hashMap.put("errorCode", Integer.valueOf(i10));
        hashMap.put("reason", reason);
        hashMap.put(IronSourceConstants.EVENTS_DURATION, Long.valueOf(j10));
        this.f28296a.a(b2.OPERATIONAL_LOAD_FAILED, hashMap);
    }
}
