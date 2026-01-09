package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class W2 {

    /* renamed from: e  reason: collision with root package name */
    public static final /* synthetic */ int f22048e = 0;

    /* renamed from: a  reason: collision with root package name */
    public final C0988m9 f22049a;

    /* renamed from: b  reason: collision with root package name */
    public final TreeMap f22050b;

    /* renamed from: c  reason: collision with root package name */
    public final LinkedHashMap f22051c;

    /* renamed from: d  reason: collision with root package name */
    public final N2 f22052d;

    public W2(Q2 networkRequest, C0988m9 mNetworkResponse) {
        Map k10;
        Map k11;
        Map k12;
        kotlin.jvm.internal.r.g(networkRequest, "networkRequest");
        kotlin.jvm.internal.r.g(mNetworkResponse, "mNetworkResponse");
        this.f22049a = mNetworkResponse;
        TreeMap treeMap = new TreeMap(networkRequest.f21895y);
        this.f22050b = treeMap;
        this.f22051c = new LinkedHashMap();
        C0928i9 c0928i9 = mNetworkResponse.f22720c;
        xj.e0 e0Var = null;
        if (c0928i9 != null) {
            for (Map.Entry entry : treeMap.entrySet()) {
                Object value = entry.getValue();
                kotlin.jvm.internal.r.f(value, "<get-value>(...)");
                S2 s22 = new S2(null, (Config) value);
                s22.f21959c = new N2((byte) 0, "Network error in fetching config.");
                LinkedHashMap linkedHashMap = this.f22051c;
                Object key = entry.getKey();
                kotlin.jvm.internal.r.f(key, "<get-key>(...)");
                linkedHashMap.put(key, s22);
            }
            this.f22052d = new N2((byte) 0, c0928i9.f22568b);
            kotlin.jvm.internal.r.f("W2", "TAG");
            xj.o a10 = R2.a(this.f22050b);
            k12 = yj.m0.k(xj.u.a("errorCode", Integer.valueOf(c0928i9.f22567a.f22331a)), xj.u.a("name", (List) a10.a()), xj.u.a("lts", (List) a10.b()), xj.u.a("networkType", E3.q()));
            C0931ic c0931ic = C0931ic.f22580a;
            C0931ic.b("InvalidConfig", k12, EnumC0991mc.f22736a);
            e0Var = xj.e0.f54843a;
        }
        if (e0Var == null) {
            try {
                JSONObject jSONObject = new JSONObject(this.f22049a.a());
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                    Config config = (Config) this.f22050b.get(next);
                    if (config != null) {
                        kotlin.jvm.internal.r.d(config);
                        S2 s23 = new S2(jSONObject2, config);
                        LinkedHashMap linkedHashMap2 = this.f22051c;
                        kotlin.jvm.internal.r.d(next);
                        linkedHashMap2.put(next, s23);
                    }
                }
                xj.o a11 = R2.a(this.f22050b);
                k11 = yj.m0.k(xj.u.a("name", (List) a11.a()), xj.u.a("lts", (List) a11.b()));
                C0931ic c0931ic2 = C0931ic.f22580a;
                C0931ic.b("ConfigFetched", k11, EnumC0991mc.f22736a);
            } catch (JSONException e10) {
                String localizedMessage = e10.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "Exception while parsing config";
                } else {
                    kotlin.jvm.internal.r.d(localizedMessage);
                }
                this.f22052d = new N2((byte) 2, localizedMessage);
                xj.o a12 = R2.a(this.f22050b);
                k10 = yj.m0.k(xj.u.a("errorCode", (short) 1), xj.u.a("name", (List) a12.a()), xj.u.a("lts", (List) a12.b()), xj.u.a("networkType", E3.q()));
                C0931ic c0931ic3 = C0931ic.f22580a;
                C0931ic.b("InvalidConfig", k10, EnumC0991mc.f22736a);
            }
        }
    }

    public final boolean a() {
        EnumC0833c4 enumC0833c4;
        EnumC0833c4 enumC0833c42;
        C0928i9 c0928i9 = this.f22049a.f22720c;
        if (c0928i9 != null) {
            enumC0833c4 = c0928i9.f22567a;
        } else {
            enumC0833c4 = null;
        }
        if (enumC0833c4 != EnumC0833c4.f22313i) {
            if (c0928i9 == null || (enumC0833c42 = c0928i9.f22567a) == null) {
                enumC0833c42 = EnumC0833c4.f22309e;
            }
            int i10 = enumC0833c42.f22331a;
            if (500 > i10 || i10 >= 600) {
                return false;
            }
        }
        return true;
    }
}
