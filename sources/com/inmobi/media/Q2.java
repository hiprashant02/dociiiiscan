package com.inmobi.media;

import com.inmobi.commons.core.configs.Config;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class Q2 extends C0973l9 {
    public final int A;
    public final String B;
    public final boolean C;

    /* renamed from: y  reason: collision with root package name */
    public final Map f21895y;

    /* renamed from: z  reason: collision with root package name */
    public final int f21896z;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public Q2(java.util.Map r12, com.inmobi.media.Kc r13, java.lang.String r14, int r15, int r16, boolean r17, java.lang.String r18, boolean r19) {
        /*
            r11 = this;
            r8 = r11
            r9 = r12
            r10 = r18
            java.lang.String r0 = "requestedConfigMap"
            kotlin.jvm.internal.r.g(r12, r0)
            java.lang.String r0 = "uidMap"
            r3 = r13
            kotlin.jvm.internal.r.g(r13, r0)
            java.lang.String r0 = "url"
            r1 = r14
            kotlin.jvm.internal.r.g(r14, r0)
            java.lang.String r0 = "accountId"
            kotlin.jvm.internal.r.g(r10, r0)
            java.lang.String r2 = "POST"
            java.lang.String r0 = "root"
            java.lang.Object r0 = r12.get(r0)
            if (r0 == 0) goto L27
            goto L35
        L27:
            java.lang.CharSequence r0 = kotlin.text.j.U0(r14)
            java.lang.String r0 = r0.toString()
            int r0 = r0.length()
            if (r0 != 0) goto L39
        L35:
            java.lang.String r0 = "https://config.inmobi.com/config-server/v1/config/secure.cfg"
            r4 = r0
            goto L3a
        L39:
            r4 = r1
        L3a:
            r5 = 0
            java.lang.String r6 = "application/x-www-form-urlencoded"
            r7 = 64
            r0 = r11
            r1 = r2
            r2 = r4
            r3 = r13
            r4 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            r8.f21895y = r9
            r0 = r15
            r8.f21896z = r0
            r0 = r16
            r8.A = r0
            r8.B = r10
            r0 = r19
            r8.C = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q2.<init>(java.util.Map, com.inmobi.media.Kc, java.lang.String, int, int, boolean, java.lang.String, boolean):void");
    }

    @Override // com.inmobi.media.C0973l9
    public final void f() {
        String str;
        this.f22681u = false;
        super.f();
        HashMap hashMap = this.f22671k;
        if (hashMap != null) {
            M2 m22 = new M2();
            try {
                JSONArray jSONArray = new JSONArray();
                for (Map.Entry entry : this.f21895y.entrySet()) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(com.ironsource.cc.f23844q, entry.getKey());
                    jSONObject.put("t", m22.a((String) entry.getKey(), ((Config) entry.getValue()).getAccountId$media_release()));
                    jSONArray.put(jSONObject);
                }
                str = jSONArray.toString();
                kotlin.jvm.internal.r.f(str, "toString(...)");
            } catch (JSONException unused) {
                str = "";
            }
            String str2 = (String) hashMap.put("p", str);
        }
        HashMap hashMap2 = this.f22671k;
        if (hashMap2 != null) {
            String str3 = (String) hashMap2.put("im-accid", this.B);
        }
        if (this.C) {
            this.f22669i.put("rip", "true");
        }
    }
}
