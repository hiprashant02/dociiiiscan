package com.inmobi.media;

import android.content.Context;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.media.Z2;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes4.dex */
public final class Z2 {

    /* renamed from: a  reason: collision with root package name */
    public final C0903h f22181a;

    /* renamed from: b  reason: collision with root package name */
    public final long f22182b;

    /* renamed from: c  reason: collision with root package name */
    public final String f22183c = Z2.class.getSimpleName();

    /* renamed from: d  reason: collision with root package name */
    public final C0847d3 f22184d = new C0847d3();

    /* renamed from: e  reason: collision with root package name */
    public long f22185e = -1;

    /* renamed from: f  reason: collision with root package name */
    public final AtomicBoolean f22186f = new AtomicBoolean();

    /* renamed from: g  reason: collision with root package name */
    public final AtomicBoolean f22187g = new AtomicBoolean();

    public Z2(C0903h c0903h, long j10) {
        this.f22181a = c0903h;
        this.f22182b = j10;
    }

    public final void a() {
        C0903h c0903h;
        C0903h c0903h2;
        Long m10;
        String h10;
        Boolean C;
        kotlin.jvm.internal.r.d(this.f22183c);
        C0903h c0903h3 = this.f22181a;
        if (c0903h3 != null && (C = c0903h3.C()) != null) {
            boolean booleanValue = C.booleanValue();
            C0832c3 c0832c3 = C0832c3.f22299a;
            Context d10 = Kb.d();
            if (d10 != null) {
                kotlin.jvm.internal.r.d("c3");
                if (booleanValue != C0832c3.d()) {
                    kotlin.jvm.internal.r.d("c3");
                    ConcurrentHashMap concurrentHashMap = C0865e6.f22431b;
                    C0865e6.a(AbstractC0850d6.a(d10, "c_data_store"), "isEnabled", booleanValue, false, 4, (Object) null);
                    if (!booleanValue) {
                        c0832c3.e();
                    }
                }
            }
        }
        if (C0832c3.d() && !this.f22186f.getAndSet(true)) {
            this.f22185e = System.currentTimeMillis();
            if (!this.f22187g.get()) {
                C0903h c0903h4 = this.f22181a;
                if ((c0903h4 != null ? c0903h4.h() : null) != null && (h10 = this.f22181a.h()) != null) {
                    C0847d3 c0847d3 = this.f22184d;
                    c0847d3.getClass();
                    kotlin.jvm.internal.r.g(h10, "<set-?>");
                    c0847d3.f22363a = h10;
                    kotlin.jvm.internal.r.d(this.f22183c);
                }
            }
            if (!this.f22187g.get() && (c0903h2 = this.f22181a) != null && (m10 = c0903h2.m()) != null) {
                this.f22184d.f22364b = m10.longValue();
                kotlin.jvm.internal.r.d(this.f22183c);
            }
            if (!this.f22187g.get()) {
                this.f22184d.f22367e = this.f22182b;
                kotlin.jvm.internal.r.d(this.f22183c);
            }
            if (!this.f22187g.get() && (c0903h = this.f22181a) != null) {
                this.f22184d.f22368f = c0903h.n();
                kotlin.jvm.internal.r.d(this.f22183c);
            }
            long j10 = this.f22185e / 1000;
            if (this.f22187g.get()) {
                return;
            }
            this.f22184d.f22365c = j10;
            kotlin.jvm.internal.r.d(this.f22183c);
        }
    }

    public final void b() {
        if (!C0832c3.d()) {
            kotlin.jvm.internal.r.d(this.f22183c);
        } else if (!this.f22186f.get()) {
            kotlin.jvm.internal.r.d(this.f22183c);
        } else {
            int currentTimeMillis = (int) (System.currentTimeMillis() - this.f22185e);
            if (!this.f22187g.get()) {
                this.f22184d.f22366d = currentTimeMillis;
                kotlin.jvm.internal.r.d(this.f22183c);
            }
            if (this.f22187g.getAndSet(true)) {
                kotlin.jvm.internal.r.d(this.f22183c);
                return;
            }
            kotlin.jvm.internal.r.d(this.f22183c);
            Kb.a(new Runnable() { // from class: af.q4
                @Override // java.lang.Runnable
                public final void run() {
                    Z2.a(Z2.this);
                }
            });
        }
    }

    public static final void a(Z2 this$0) {
        List<String> j10;
        AdConfig.ContextualDataConfig contextualData;
        AdConfig.ContextualDataConfig contextualData2;
        AdConfig.ContextualDataConfig contextualData3;
        AdConfig.ContextualDataConfig contextualData4;
        kotlin.jvm.internal.r.g(this$0, "this$0");
        C0832c3 c0832c3 = C0832c3.f22299a;
        C0847d3 contextualDataModel = this$0.f22184d;
        kotlin.jvm.internal.r.g(contextualDataModel, "contextualDataModel");
        synchronized (c0832c3) {
            kotlin.jvm.internal.r.d("c3");
            long currentTimeMillis = System.currentTimeMillis();
            AdConfig adConfig = C0832c3.f22303e;
            int i10 = 0;
            long expiryTime = currentTimeMillis - (((adConfig == null || (contextualData4 = adConfig.getContextualData()) == null) ? 0 : contextualData4.getExpiryTime()) * 1000);
            AdConfig adConfig2 = C0832c3.f22303e;
            C0832c3.a(expiryTime, ((adConfig2 == null || (contextualData3 = adConfig2.getContextualData()) == null) ? 0 : contextualData3.getMaxAdRecords()) - 1);
            AdConfig adConfig3 = C0832c3.f22303e;
            if (adConfig3 == null || (contextualData2 = adConfig3.getContextualData()) == null || (j10 = contextualData2.getSkipFields()) == null) {
                j10 = yj.r.j();
            }
            String jSONArray = AbstractC0862e3.a(contextualDataModel, j10).toString();
            kotlin.jvm.internal.r.f(jSONArray, "toString(...)");
            Z3 z32 = new Z3(AbstractC0803a4.a(jSONArray, C0832c3.f22304f), currentTimeMillis);
            C0832c3.f22300b.add(z32);
            Object clone = C0832c3.f22300b.clone();
            kotlin.jvm.internal.r.e(clone, "null cannot be cast to non-null type java.util.LinkedList<com.inmobi.signals.contextualdata.EncryptedContextualData>");
            C0832c3.f22301c = (LinkedList) clone;
            AdConfig adConfig4 = C0832c3.f22303e;
            if (adConfig4 != null && (contextualData = adConfig4.getContextualData()) != null) {
                i10 = contextualData.getMaxAdRecords();
            }
            kotlin.jvm.internal.r.d("c3");
            Y2 y22 = (Y2) Db.f21417d.getValue();
            y22.getClass();
            Objects.toString(z32);
            y22.a(z32);
            y22.a("id NOT IN (SELECT id FROM ( SELECT id FROM c_data WHERE timestamp > " + expiryTime + " ORDER BY timestamp DESC LIMIT " + i10 + ") foo);", null);
            xj.e0 e0Var = xj.e0.f54843a;
        }
    }
}
