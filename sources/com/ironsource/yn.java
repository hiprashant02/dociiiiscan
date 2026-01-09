package com.ironsource;

import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class yn {

    /* renamed from: a  reason: collision with root package name */
    private final i5 f28535a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f28536b;

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f28537a = new a();

        /* renamed from: b  reason: collision with root package name */
        public static final String f28538b = "adm";

        /* renamed from: c  reason: collision with root package name */
        public static final String f28539c = "isOneFlow";

        /* renamed from: d  reason: collision with root package name */
        public static final String f28540d = "isMultipleAdObjects";

        /* renamed from: e  reason: collision with root package name */
        public static final String f28541e = "adsInternalInfo";

        /* renamed from: f  reason: collision with root package name */
        public static final String f28542f = "success";

        /* renamed from: g  reason: collision with root package name */
        public static final String f28543g = "error";

        /* renamed from: h  reason: collision with root package name */
        public static final String f28544h = "data";

        private a() {
        }
    }

    public yn() {
        this(null, false, 3, null);
    }

    public final HashMap<String, String> a() {
        JSONObject put;
        n5 g10;
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("isOneFlow", String.valueOf(this.f28536b));
        hashMap.put("isMultipleAdObjects", "true");
        List<o0> a10 = nm.f26352r.d().F().a();
        if (a10 != null) {
            put = new JSONObject().put("success", true).put("data", a10);
        } else {
            put = new JSONObject().put("success", false).put("error", "Failed to get ad internal info");
        }
        String jSONObject = put.toString();
        kotlin.jvm.internal.r.f(jSONObject, "if (jsonAdInternalInfo !…    .toString()\n        }");
        hashMap.put(a.f28541e, jSONObject);
        i5 i5Var = this.f28535a;
        if (i5Var != null && (g10 = i5Var.g()) != null) {
            hashMap.put("adm", g10.a());
            hashMap.putAll(g10.b());
        }
        return hashMap;
    }

    public yn(i5 i5Var, boolean z10) {
        this.f28535a = i5Var;
        this.f28536b = z10;
    }

    public /* synthetic */ yn(i5 i5Var, boolean z10, int i10, kotlin.jvm.internal.j jVar) {
        this((i10 & 1) != 0 ? null : i5Var, (i10 & 2) != 0 ? false : z10);
    }
}
