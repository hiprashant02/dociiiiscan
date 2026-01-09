package com.ironsource.sdk.controller;

import java.util.UUID;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public interface f {

    /* loaded from: classes4.dex */
    public static final class a {

        /* renamed from: c  reason: collision with root package name */
        public static final C0414a f27255c = new C0414a(null);

        /* renamed from: a  reason: collision with root package name */
        private final String f27256a;

        /* renamed from: b  reason: collision with root package name */
        private final JSONObject f27257b;

        /* renamed from: com.ironsource.sdk.controller.f$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C0414a {
            private C0414a() {
            }

            public /* synthetic */ C0414a(kotlin.jvm.internal.j jVar) {
                this();
            }

            public final a a(String jsonStr) {
                kotlin.jvm.internal.r.g(jsonStr, "jsonStr");
                JSONObject jSONObject = new JSONObject(jsonStr);
                String id2 = jSONObject.getString(b.f27259b);
                JSONObject optJSONObject = jSONObject.optJSONObject("params");
                kotlin.jvm.internal.r.f(id2, "id");
                return new a(id2, optJSONObject);
            }
        }

        public a(String msgId, JSONObject jSONObject) {
            kotlin.jvm.internal.r.g(msgId, "msgId");
            this.f27256a = msgId;
            this.f27257b = jSONObject;
        }

        public static /* synthetic */ a a(a aVar, String str, JSONObject jSONObject, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = aVar.f27256a;
            }
            if ((i10 & 2) != 0) {
                jSONObject = aVar.f27257b;
            }
            return aVar.a(str, jSONObject);
        }

        public final JSONObject b() {
            return this.f27257b;
        }

        public final String c() {
            return this.f27256a;
        }

        public final JSONObject d() {
            return this.f27257b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (kotlin.jvm.internal.r.b(this.f27256a, aVar.f27256a) && kotlin.jvm.internal.r.b(this.f27257b, aVar.f27257b)) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            int hashCode;
            int hashCode2 = this.f27256a.hashCode() * 31;
            JSONObject jSONObject = this.f27257b;
            if (jSONObject == null) {
                hashCode = 0;
            } else {
                hashCode = jSONObject.hashCode();
            }
            return hashCode2 + hashCode;
        }

        public String toString() {
            return "CallbackToNative(msgId=" + this.f27256a + ", params=" + this.f27257b + ')';
        }

        public static final a a(String str) {
            return f27255c.a(str);
        }

        public final a a(String msgId, JSONObject jSONObject) {
            kotlin.jvm.internal.r.g(msgId, "msgId");
            return new a(msgId, jSONObject);
        }

        public final String a() {
            return this.f27256a;
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public static final b f27258a = new b();

        /* renamed from: b  reason: collision with root package name */
        public static final String f27259b = "msgId";

        /* renamed from: c  reason: collision with root package name */
        public static final String f27260c = "adId";

        /* renamed from: d  reason: collision with root package name */
        public static final String f27261d = "params";

        /* renamed from: e  reason: collision with root package name */
        public static final String f27262e = "success";

        /* renamed from: f  reason: collision with root package name */
        public static final String f27263f = "reason";

        /* renamed from: g  reason: collision with root package name */
        public static final String f27264g = "command";

        private b() {
        }
    }

    /* loaded from: classes4.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        private final String f27265a;

        /* renamed from: b  reason: collision with root package name */
        private final String f27266b;

        /* renamed from: c  reason: collision with root package name */
        private final JSONObject f27267c;

        /* renamed from: d  reason: collision with root package name */
        private String f27268d;

        public c(String adId, String command, JSONObject params) {
            kotlin.jvm.internal.r.g(adId, "adId");
            kotlin.jvm.internal.r.g(command, "command");
            kotlin.jvm.internal.r.g(params, "params");
            this.f27265a = adId;
            this.f27266b = command;
            this.f27267c = params;
            String uuid = UUID.randomUUID().toString();
            kotlin.jvm.internal.r.f(uuid, "randomUUID().toString()");
            this.f27268d = uuid;
        }

        public static /* synthetic */ c a(c cVar, String str, String str2, JSONObject jSONObject, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = cVar.f27265a;
            }
            if ((i10 & 2) != 0) {
                str2 = cVar.f27266b;
            }
            if ((i10 & 4) != 0) {
                jSONObject = cVar.f27267c;
            }
            return cVar.a(str, str2, jSONObject);
        }

        public final String b() {
            return this.f27266b;
        }

        public final JSONObject c() {
            return this.f27267c;
        }

        public final String d() {
            return this.f27265a;
        }

        public final String e() {
            return this.f27266b;
        }

        public boolean equals(Object obj) {
            c cVar;
            if (obj instanceof c) {
                cVar = (c) obj;
            } else {
                cVar = null;
            }
            if (cVar == null) {
                return false;
            }
            if (this == cVar) {
                return true;
            }
            if (!kotlin.jvm.internal.r.b(this.f27268d, cVar.f27268d) || !kotlin.jvm.internal.r.b(this.f27265a, cVar.f27265a) || !kotlin.jvm.internal.r.b(this.f27266b, cVar.f27266b) || !kotlin.jvm.internal.r.b(this.f27267c.toString(), cVar.f27267c.toString())) {
                return false;
            }
            return true;
        }

        public final String f() {
            return this.f27268d;
        }

        public final JSONObject g() {
            return this.f27267c;
        }

        public final String h() {
            String jSONObject = new JSONObject().put(b.f27259b, this.f27268d).put(b.f27260c, this.f27265a).put("params", this.f27267c).toString();
            kotlin.jvm.internal.r.f(jSONObject, "JSONObject()\n          .…ms)\n          .toString()");
            return jSONObject;
        }

        public int hashCode() {
            return super.hashCode();
        }

        public String toString() {
            return "MessageToController(adId=" + this.f27265a + ", command=" + this.f27266b + ", params=" + this.f27267c + ')';
        }

        public final c a(String adId, String command, JSONObject params) {
            kotlin.jvm.internal.r.g(adId, "adId");
            kotlin.jvm.internal.r.g(command, "command");
            kotlin.jvm.internal.r.g(params, "params");
            return new c(adId, command, params);
        }

        public final String a() {
            return this.f27265a;
        }

        public final void a(String str) {
            kotlin.jvm.internal.r.g(str, "<set-?>");
            this.f27268d = str;
        }
    }
}
