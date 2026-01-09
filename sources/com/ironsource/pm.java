package com.ironsource;

import com.ironsource.sdk.controller.f;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class pm {

    /* renamed from: d  reason: collision with root package name */
    public static final a f26693d = new a(null);

    /* renamed from: a  reason: collision with root package name */
    private final String f26694a;

    /* renamed from: b  reason: collision with root package name */
    private final String f26695b;

    /* renamed from: c  reason: collision with root package name */
    private final JSONObject f26696c;

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final pm a(String jsonStr) {
            kotlin.jvm.internal.r.g(jsonStr, "jsonStr");
            JSONObject jSONObject = new JSONObject(jsonStr);
            String adId = jSONObject.getString(f.b.f27260c);
            String command = jSONObject.getString(f.b.f27264g);
            JSONObject optJSONObject = jSONObject.optJSONObject("params");
            kotlin.jvm.internal.r.f(adId, "adId");
            kotlin.jvm.internal.r.f(command, "command");
            return new pm(adId, command, optJSONObject);
        }
    }

    public pm(String adId, String command, JSONObject jSONObject) {
        kotlin.jvm.internal.r.g(adId, "adId");
        kotlin.jvm.internal.r.g(command, "command");
        this.f26694a = adId;
        this.f26695b = command;
        this.f26696c = jSONObject;
    }

    public static /* synthetic */ pm a(pm pmVar, String str, String str2, JSONObject jSONObject, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = pmVar.f26694a;
        }
        if ((i10 & 2) != 0) {
            str2 = pmVar.f26695b;
        }
        if ((i10 & 4) != 0) {
            jSONObject = pmVar.f26696c;
        }
        return pmVar.a(str, str2, jSONObject);
    }

    public final String b() {
        return this.f26695b;
    }

    public final JSONObject c() {
        return this.f26696c;
    }

    public final String d() {
        return this.f26694a;
    }

    public final String e() {
        return this.f26695b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pm)) {
            return false;
        }
        pm pmVar = (pm) obj;
        if (kotlin.jvm.internal.r.b(this.f26694a, pmVar.f26694a) && kotlin.jvm.internal.r.b(this.f26695b, pmVar.f26695b) && kotlin.jvm.internal.r.b(this.f26696c, pmVar.f26696c)) {
            return true;
        }
        return false;
    }

    public final JSONObject f() {
        return this.f26696c;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = ((this.f26694a.hashCode() * 31) + this.f26695b.hashCode()) * 31;
        JSONObject jSONObject = this.f26696c;
        if (jSONObject == null) {
            hashCode = 0;
        } else {
            hashCode = jSONObject.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public String toString() {
        return "MessageToNative(adId=" + this.f26694a + ", command=" + this.f26695b + ", params=" + this.f26696c + ')';
    }

    public static final pm a(String str) {
        return f26693d.a(str);
    }

    public final pm a(String adId, String command, JSONObject jSONObject) {
        kotlin.jvm.internal.r.g(adId, "adId");
        kotlin.jvm.internal.r.g(command, "command");
        return new pm(adId, command, jSONObject);
    }

    public final String a() {
        return this.f26694a;
    }
}
