package com.ironsource;

import com.ironsource.mediationsdk.demandOnly.p;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public interface v4 {

    /* loaded from: classes4.dex */
    public static final class a implements v4 {

        /* renamed from: a  reason: collision with root package name */
        private final JSONObject f28032a;

        public a() {
            this(null, 1, null);
        }

        @Override // com.ironsource.v4
        public com.ironsource.mediationsdk.demandOnly.p a(String instanceId) {
            JSONObject jSONObject;
            kotlin.jvm.internal.r.g(instanceId, "instanceId");
            JSONObject jSONObject2 = this.f28032a;
            String str = null;
            if (jSONObject2 != null) {
                jSONObject = jSONObject2.optJSONObject(instanceId);
            } else {
                jSONObject = null;
            }
            if (jSONObject != null) {
                str = jSONObject.optString("plumbus");
            }
            if (str != null) {
                return new p.a(str);
            }
            return new p.b();
        }

        public a(JSONObject jSONObject) {
            this.f28032a = jSONObject;
        }

        public /* synthetic */ a(JSONObject jSONObject, int i10, kotlin.jvm.internal.j jVar) {
            this((i10 & 1) != 0 ? new JSONObject() : jSONObject);
        }
    }

    com.ironsource.mediationsdk.demandOnly.p a(String str);
}
