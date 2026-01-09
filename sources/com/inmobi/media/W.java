package com.inmobi.media;

import java.util.Map;
import java.util.UUID;
/* loaded from: classes4.dex */
public final class W {

    /* renamed from: a  reason: collision with root package name */
    private final String f22028a;

    /* renamed from: b  reason: collision with root package name */
    private long f22029b;

    /* renamed from: c  reason: collision with root package name */
    private Map<String, String> f22030c;

    /* renamed from: d  reason: collision with root package name */
    private String f22031d;

    /* renamed from: e  reason: collision with root package name */
    private String f22032e;

    /* renamed from: f  reason: collision with root package name */
    private final String f22033f;

    /* renamed from: g  reason: collision with root package name */
    private String f22034g;

    /* renamed from: h  reason: collision with root package name */
    private boolean f22035h;

    /* renamed from: i  reason: collision with root package name */
    private String f22036i;

    /* renamed from: j  reason: collision with root package name */
    private String f22037j;

    public W(String mAdType) {
        kotlin.jvm.internal.r.g(mAdType, "mAdType");
        this.f22028a = mAdType;
        this.f22029b = Long.MIN_VALUE;
        String uuid = UUID.randomUUID().toString();
        kotlin.jvm.internal.r.f(uuid, "toString(...)");
        this.f22033f = uuid;
        this.f22034g = "";
        this.f22036i = "activity";
    }

    private static /* synthetic */ void b() {
    }

    private static /* synthetic */ void c() {
    }

    public final W a(long j10) {
        this.f22029b = j10;
        return this;
    }

    public final W d(String m10Context) {
        kotlin.jvm.internal.r.g(m10Context, "m10Context");
        this.f22036i = m10Context;
        return this;
    }

    public final W e(String str) {
        this.f22032e = str;
        return this;
    }

    public final W a(Y placement) {
        kotlin.jvm.internal.r.g(placement, "placement");
        this.f22029b = placement.g();
        this.f22036i = placement.j();
        this.f22030c = placement.f();
        this.f22034g = placement.a();
        return this;
    }

    public final W b(String str) {
        this.f22037j = str;
        return this;
    }

    public final W c(String str) {
        this.f22031d = str;
        return this;
    }

    public final W a(String adSize) {
        kotlin.jvm.internal.r.g(adSize, "adSize");
        this.f22034g = adSize;
        return this;
    }

    public final W a(Map<String, String> map) {
        this.f22030c = map;
        return this;
    }

    public final W a(boolean z10) {
        this.f22035h = z10;
        return this;
    }

    public final Y a() {
        long j10 = this.f22029b;
        if (j10 != Long.MIN_VALUE) {
            Map<String, String> map = this.f22030c;
            Y y10 = new Y(j10, (map == null || (r0 = map.get("tp")) == null) ? "" : "", this.f22028a, this.f22032e, null);
            y10.f22084d = this.f22031d;
            y10.a(this.f22030c);
            y10.a(this.f22034g);
            y10.b(this.f22036i);
            y10.f22087g = this.f22033f;
            y10.f22090j = this.f22035h;
            y10.f22091k = this.f22037j;
            return y10;
        }
        throw new IllegalStateException("When the integration type is IM, IM-Plc can't be empty");
    }
}
