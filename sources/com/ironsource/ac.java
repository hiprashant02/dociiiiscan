package com.ironsource;

import com.ironsource.e2;
import com.ironsource.mediationsdk.IronSource;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
/* loaded from: classes4.dex */
public final class ac implements d2 {

    /* renamed from: a  reason: collision with root package name */
    private final IronSource.AD_UNIT f23304a;

    /* renamed from: b  reason: collision with root package name */
    private final e2 f23305b;

    /* renamed from: c  reason: collision with root package name */
    private final List<d2> f23306c;

    /* renamed from: d  reason: collision with root package name */
    private final li f23307d;

    /* renamed from: e  reason: collision with root package name */
    private final am f23308e;

    /* renamed from: f  reason: collision with root package name */
    private final bv f23309f;

    /* renamed from: g  reason: collision with root package name */
    private final r4 f23310g;

    /* renamed from: h  reason: collision with root package name */
    private final n0 f23311h;

    /* renamed from: i  reason: collision with root package name */
    private final gv f23312i;

    /* renamed from: j  reason: collision with root package name */
    private final wo f23313j;

    public ac(IronSource.AD_UNIT adFormat, e2.b level, List<? extends d2> eventsInterfaces, s7 s7Var) {
        List<d2> k02;
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        kotlin.jvm.internal.r.g(level, "level");
        kotlin.jvm.internal.r.g(eventsInterfaces, "eventsInterfaces");
        this.f23304a = adFormat;
        e2 e2Var = new e2(adFormat, level, this, s7Var);
        this.f23305b = e2Var;
        k02 = yj.z.k0(eventsInterfaces);
        this.f23306c = k02;
        li liVar = e2Var.f24062f;
        kotlin.jvm.internal.r.f(liVar, "wrapper.init");
        this.f23307d = liVar;
        am amVar = e2Var.f24063g;
        kotlin.jvm.internal.r.f(amVar, "wrapper.load");
        this.f23308e = amVar;
        bv bvVar = e2Var.f24064h;
        kotlin.jvm.internal.r.f(bvVar, "wrapper.token");
        this.f23309f = bvVar;
        r4 r4Var = e2Var.f24065i;
        kotlin.jvm.internal.r.f(r4Var, "wrapper.auction");
        this.f23310g = r4Var;
        n0 n0Var = e2Var.f24066j;
        kotlin.jvm.internal.r.f(n0Var, "wrapper.adInteraction");
        this.f23311h = n0Var;
        gv gvVar = e2Var.f24067k;
        kotlin.jvm.internal.r.f(gvVar, "wrapper.troubleshoot");
        this.f23312i = gvVar;
        wo woVar = e2Var.f24068l;
        kotlin.jvm.internal.r.f(woVar, "wrapper.operational");
        this.f23313j = woVar;
    }

    public final n0 a() {
        return this.f23311h;
    }

    public final r4 b() {
        return this.f23310g;
    }

    public final List<d2> c() {
        return this.f23306c;
    }

    public final li d() {
        return this.f23307d;
    }

    public final am e() {
        return this.f23308e;
    }

    public final wo f() {
        return this.f23313j;
    }

    public final bv g() {
        return this.f23309f;
    }

    public final gv h() {
        return this.f23312i;
    }

    public /* synthetic */ ac(IronSource.AD_UNIT ad_unit, e2.b bVar, List list, s7 s7Var, int i10, kotlin.jvm.internal.j jVar) {
        this(ad_unit, bVar, (i10 & 4) != 0 ? yj.r.j() : list, (i10 & 8) != 0 ? null : s7Var);
    }

    @Override // com.ironsource.d2
    public Map<String, Object> a(b2 event) {
        kotlin.jvm.internal.r.g(event, "event");
        HashMap hashMap = new HashMap();
        for (d2 d2Var : this.f23306c) {
            Map<String, Object> a10 = d2Var.a(event);
            kotlin.jvm.internal.r.f(a10, "it.getEventsAdditionalDataMap(event)");
            hashMap.putAll(a10);
        }
        return hashMap;
    }

    public final void a(d2 eventInterface) {
        kotlin.jvm.internal.r.g(eventInterface, "eventInterface");
        this.f23306c.add(eventInterface);
    }

    public final void a(boolean z10) {
        am amVar;
        boolean z11 = true;
        if (z10) {
            amVar = this.f23308e;
        } else if (z10) {
            throw new NoWhenBranchMatchedException();
        } else {
            if (this.f23304a == IronSource.AD_UNIT.BANNER) {
                this.f23308e.a();
                return;
            } else {
                amVar = this.f23308e;
                z11 = false;
            }
        }
        amVar.a(z11);
    }
}
