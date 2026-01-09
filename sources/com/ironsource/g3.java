package com.ironsource;

import java.util.Calendar;
import java.util.Map;
/* loaded from: classes4.dex */
public final class g3 {

    /* renamed from: a  reason: collision with root package name */
    private final dt f24449a;

    /* renamed from: b  reason: collision with root package name */
    private final jg f24450b;

    /* renamed from: c  reason: collision with root package name */
    private final String f24451c;

    /* renamed from: d  reason: collision with root package name */
    private final long f24452d;

    public g3(dt recordType, jg adProvider, String adInstanceId) {
        kotlin.jvm.internal.r.g(recordType, "recordType");
        kotlin.jvm.internal.r.g(adProvider, "adProvider");
        kotlin.jvm.internal.r.g(adInstanceId, "adInstanceId");
        this.f24449a = recordType;
        this.f24450b = adProvider;
        this.f24451c = adInstanceId;
        this.f24452d = Calendar.getInstance().getTimeInMillis() / 1000;
    }

    public final String a() {
        return this.f24451c;
    }

    public final jg b() {
        return this.f24450b;
    }

    public final Map<String, Object> c() {
        Map<String, Object> j10;
        j10 = yj.m0.j(xj.u.a(zk.f28660c, Integer.valueOf(this.f24450b.b())), xj.u.a("ts", String.valueOf(this.f24452d)));
        return j10;
    }

    public final Map<String, Object> d() {
        Map<String, Object> j10;
        j10 = yj.m0.j(xj.u.a(zk.f28659b, this.f24451c), xj.u.a(zk.f28660c, Integer.valueOf(this.f24450b.b())), xj.u.a("ts", String.valueOf(this.f24452d)), xj.u.a("rt", Integer.valueOf(this.f24449a.ordinal())));
        return j10;
    }

    public final dt e() {
        return this.f24449a;
    }

    public final long f() {
        return this.f24452d;
    }
}
