package com.ironsource;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class g4 {

    /* renamed from: a  reason: collision with root package name */
    private final boolean f24455a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f24456b;

    /* renamed from: c  reason: collision with root package name */
    private final boolean f24457c;

    /* renamed from: d  reason: collision with root package name */
    private final int f24458d;

    /* renamed from: e  reason: collision with root package name */
    private final String f24459e;

    /* renamed from: f  reason: collision with root package name */
    private final String f24460f;

    /* renamed from: g  reason: collision with root package name */
    private final int f24461g;

    /* renamed from: h  reason: collision with root package name */
    private final int f24462h;

    /* renamed from: i  reason: collision with root package name */
    private final int f24463i;

    /* renamed from: j  reason: collision with root package name */
    private final List<Integer> f24464j;

    /* renamed from: k  reason: collision with root package name */
    private final List<Integer> f24465k;

    /* renamed from: l  reason: collision with root package name */
    private final List<Integer> f24466l;

    /* renamed from: m  reason: collision with root package name */
    private final List<Integer> f24467m;

    public g4(JSONObject applicationEvents) {
        kotlin.jvm.internal.r.g(applicationEvents, "applicationEvents");
        this.f24455a = applicationEvents.optBoolean(i4.f24742a, false);
        this.f24456b = applicationEvents.optBoolean(i4.f24743b, false);
        this.f24457c = applicationEvents.optBoolean(i4.f24744c, false);
        this.f24458d = applicationEvents.optInt(i4.f24745d, -1);
        String optString = applicationEvents.optString(i4.f24746e);
        kotlin.jvm.internal.r.f(optString, "applicationEvents.optStr…(SERVER_EVENTS_URL_FIELD)");
        this.f24459e = optString;
        String optString2 = applicationEvents.optString(i4.f24747f);
        kotlin.jvm.internal.r.f(optString2, "applicationEvents.optString(SERVER_EVENTS_TYPE)");
        this.f24460f = optString2;
        this.f24461g = applicationEvents.optInt(i4.f24748g, -1);
        this.f24462h = applicationEvents.optInt(i4.f24749h, -1);
        this.f24463i = applicationEvents.optInt(i4.f24750i, 5000);
        this.f24464j = a(applicationEvents, i4.f24751j);
        this.f24465k = a(applicationEvents, i4.f24752k);
        this.f24466l = a(applicationEvents, i4.f24753l);
        this.f24467m = a(applicationEvents, i4.f24754m);
    }

    public final int a() {
        return this.f24461g;
    }

    public final boolean b() {
        return this.f24457c;
    }

    public final int c() {
        return this.f24458d;
    }

    public final String d() {
        return this.f24460f;
    }

    public final int e() {
        return this.f24463i;
    }

    public final int f() {
        return this.f24462h;
    }

    public final List<Integer> g() {
        return this.f24467m;
    }

    public final List<Integer> h() {
        return this.f24465k;
    }

    public final List<Integer> i() {
        return this.f24464j;
    }

    public final boolean j() {
        return this.f24456b;
    }

    public final boolean k() {
        return this.f24455a;
    }

    public final String l() {
        return this.f24459e;
    }

    public final List<Integer> m() {
        return this.f24466l;
    }

    private final List<Integer> a(JSONObject jSONObject, String str) {
        List<Integer> j10;
        ok.d l10;
        int t10;
        JSONArray optJSONArray = jSONObject.optJSONArray(str);
        if (optJSONArray != null) {
            l10 = ok.g.l(0, optJSONArray.length());
            t10 = yj.s.t(l10, 10);
            ArrayList arrayList = new ArrayList(t10);
            Iterator<Integer> it2 = l10.iterator();
            while (it2.hasNext()) {
                arrayList.add(Integer.valueOf(optJSONArray.getInt(((yj.h0) it2).a())));
            }
            return arrayList;
        }
        j10 = yj.r.j();
        return j10;
    }
}
