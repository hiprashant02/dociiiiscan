package com.ironsource;

import com.ironsource.mediationsdk.demandOnly.a;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
import xj.p;
/* loaded from: classes4.dex */
public final class i5 {

    /* renamed from: h  reason: collision with root package name */
    public static final b f24757h = new b(null);

    /* renamed from: a  reason: collision with root package name */
    private final String f24758a;

    /* renamed from: b  reason: collision with root package name */
    private final com.ironsource.mediationsdk.demandOnly.a f24759b;

    /* renamed from: c  reason: collision with root package name */
    private final m5 f24760c;

    /* renamed from: d  reason: collision with root package name */
    private final JSONObject f24761d;

    /* renamed from: e  reason: collision with root package name */
    private final JSONObject f24762e;

    /* renamed from: f  reason: collision with root package name */
    private final c5 f24763f;

    /* renamed from: g  reason: collision with root package name */
    private final n5 f24764g;

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final JSONObject f24765a;

        /* renamed from: b  reason: collision with root package name */
        private final String f24766b;

        /* renamed from: c  reason: collision with root package name */
        private final String f24767c;

        /* renamed from: d  reason: collision with root package name */
        private final com.ironsource.mediationsdk.demandOnly.a f24768d;

        /* renamed from: e  reason: collision with root package name */
        private final m5 f24769e;

        /* renamed from: f  reason: collision with root package name */
        private final JSONObject f24770f;

        /* renamed from: g  reason: collision with root package name */
        private final JSONObject f24771g;

        /* renamed from: h  reason: collision with root package name */
        private final c5 f24772h;

        /* renamed from: i  reason: collision with root package name */
        private final n5 f24773i;

        public a(JSONObject auctionData, String instanceId) {
            kotlin.jvm.internal.r.g(auctionData, "auctionData");
            kotlin.jvm.internal.r.g(instanceId, "instanceId");
            this.f24765a = auctionData;
            this.f24766b = instanceId;
            JSONObject a10 = a(auctionData);
            this.f24767c = auctionData.optString("auctionId");
            com.ironsource.mediationsdk.demandOnly.a a11 = a(auctionData, a10);
            this.f24768d = a11;
            this.f24769e = c(a10);
            this.f24770f = d(a10);
            this.f24771g = b(a10);
            this.f24772h = a(a11, instanceId);
            this.f24773i = b(a11, instanceId);
        }

        private final c5 a(com.ironsource.mediationsdk.demandOnly.a aVar, String str) {
            m5 a10 = aVar.a(str);
            if (a10 != null) {
                c5 c5Var = new c5();
                c5Var.a(a10.b());
                c5Var.c(a10.h());
                c5Var.b(a10.g());
                return c5Var;
            }
            return null;
        }

        private final n5 b(com.ironsource.mediationsdk.demandOnly.a aVar, String str) {
            m5 a10 = aVar.a(str);
            if (a10 != null) {
                String k10 = a10.k();
                kotlin.jvm.internal.r.f(k10, "it.serverData");
                return new n5(k10);
            }
            return null;
        }

        private final m5 c(JSONObject jSONObject) {
            return new m5(jSONObject);
        }

        private final JSONObject d(JSONObject jSONObject) {
            return jSONObject.optJSONObject("genericParams");
        }

        public final i5 a() {
            return new i5(this.f24767c, this.f24768d, this.f24769e, this.f24770f, this.f24771g, this.f24772h, this.f24773i);
        }

        public final JSONObject b() {
            return this.f24765a;
        }

        public final String c() {
            return this.f24766b;
        }

        private final com.ironsource.mediationsdk.demandOnly.a a(JSONObject jSONObject, JSONObject jSONObject2) {
            ok.d l10;
            ArrayList arrayList = new ArrayList();
            JSONObject optJSONObject = jSONObject2.optJSONObject(com.ironsource.mediationsdk.d.f25426d);
            JSONArray optJSONArray = jSONObject.optJSONArray(com.ironsource.mediationsdk.d.f25430h);
            if (optJSONArray != null) {
                l10 = ok.g.l(0, optJSONArray.length());
                ArrayList arrayList2 = new ArrayList();
                Iterator<Integer> it2 = l10.iterator();
                while (it2.hasNext()) {
                    int a10 = ((yj.h0) it2).a();
                    m5 m5Var = new m5(optJSONArray.getJSONObject(a10), a10, optJSONObject);
                    if (!m5Var.m()) {
                        m5Var = null;
                    }
                    if (m5Var != null) {
                        arrayList2.add(m5Var);
                    }
                }
                arrayList.addAll(arrayList2);
            }
            return new a.C0408a(arrayList);
        }

        private final JSONObject b(JSONObject jSONObject) {
            return jSONObject.optJSONObject("configurations");
        }

        private final JSONObject a(JSONObject jSONObject) {
            JSONObject optJSONObject = jSONObject.optJSONObject("settings");
            return optJSONObject == null ? new JSONObject() : optJSONObject;
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.jvm.internal.j jVar) {
            this();
        }

        private final Object a(i5 i5Var, String str) {
            rg rgVar;
            String b10 = i5Var.b();
            boolean z10 = false;
            if (b10 == null || b10.length() == 0) {
                p.a aVar = xj.p.f54856b;
                rgVar = new rg(wb.f28234a.i());
            } else if (i5Var.i()) {
                p.a aVar2 = xj.p.f54856b;
                rgVar = new rg(wb.f28234a.f());
            } else {
                m5 a10 = i5Var.a(str);
                if (a10 == null) {
                    p.a aVar3 = xj.p.f54856b;
                    rgVar = new rg(wb.f28234a.j());
                } else {
                    String k10 = a10.k();
                    if (k10 == null || k10.length() == 0) {
                        z10 = true;
                    }
                    if (!z10) {
                        return xj.p.b(i5Var);
                    }
                    p.a aVar4 = xj.p.f54856b;
                    rgVar = new rg(wb.f28234a.e());
                }
            }
            return xj.p.b(xj.q.a(rgVar));
        }

        public final Object a(JSONObject auctionData, String instanceId) {
            kotlin.jvm.internal.r.g(auctionData, "auctionData");
            kotlin.jvm.internal.r.g(instanceId, "instanceId");
            return a(new a(auctionData, instanceId).a(), instanceId);
        }
    }

    public i5(String str, com.ironsource.mediationsdk.demandOnly.a waterfall, m5 genericNotifications, JSONObject jSONObject, JSONObject jSONObject2, c5 c5Var, n5 n5Var) {
        kotlin.jvm.internal.r.g(waterfall, "waterfall");
        kotlin.jvm.internal.r.g(genericNotifications, "genericNotifications");
        this.f24758a = str;
        this.f24759b = waterfall;
        this.f24760c = genericNotifications;
        this.f24761d = jSONObject;
        this.f24762e = jSONObject2;
        this.f24763f = c5Var;
        this.f24764g = n5Var;
    }

    private final m5 a(com.ironsource.mediationsdk.demandOnly.a aVar, String str) {
        return aVar.a(str);
    }

    public final String b() {
        return this.f24758a;
    }

    public final c5 c() {
        return this.f24763f;
    }

    public final JSONObject d() {
        return this.f24762e;
    }

    public final m5 e() {
        return this.f24760c;
    }

    public final JSONObject f() {
        return this.f24761d;
    }

    public final n5 g() {
        return this.f24764g;
    }

    public final com.ironsource.mediationsdk.demandOnly.a h() {
        return this.f24759b;
    }

    public final boolean i() {
        return this.f24759b.isEmpty();
    }

    public final m5 a(String providerName) {
        kotlin.jvm.internal.r.g(providerName, "providerName");
        return a(this.f24759b, providerName);
    }

    public final String a() {
        n5 n5Var = this.f24764g;
        if (n5Var != null) {
            return n5Var.d();
        }
        return null;
    }
}
