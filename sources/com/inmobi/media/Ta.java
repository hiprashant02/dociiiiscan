package com.inmobi.media;

import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class Ta implements InterfaceC1067s1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Ya f21980a;

    public Ta(Ya ya2) {
        this.f21980a = ya2;
    }

    @Override // com.inmobi.media.InterfaceC1067s1
    public final void a(C0948k assetBatch, byte b10) {
        String G;
        kotlin.jvm.internal.r.g(assetBatch, "assetBatch");
        if (assetBatch.f22632c == null || assetBatch.f22636g.size() <= 0) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", ((C0933j) assetBatch.f22636g.get(0)).f22591b);
            jSONObject.put("reason", (int) ((C0933j) assetBatch.f22636g.get(0)).f22601l);
        } catch (JSONException unused) {
        }
        String jSONObject2 = jSONObject.toString();
        kotlin.jvm.internal.r.f(jSONObject2, "toString(...)");
        G = kotlin.text.u.G(jSONObject2, "\"", "\\\"", false, 4, null);
        String str = "sendSaveContentResult(\"saveContent_" + assetBatch.f22635f + "\", 'failed', \"" + G + "\");";
        InterfaceC0879f5 interfaceC0879f5 = this.f21980a.f22137i;
        if (interfaceC0879f5 != null) {
            String str2 = Ya.P0;
            ((C0894g5) interfaceC0879f5).b(str2, AbstractC0955k6.a(str2, "access$getTAG$cp(...)", "Failure injection ", str));
        }
        this.f21980a.a(assetBatch.f22632c, str);
    }

    @Override // com.inmobi.media.InterfaceC1067s1
    public final void a(C0948k assetBatch) {
        kotlin.jvm.internal.r.g(assetBatch, "assetBatch");
        if (assetBatch.f22632c == null || assetBatch.f22636g.size() <= 0) {
            return;
        }
        String str = "sendSaveContentResult(\"saveContent_" + assetBatch.f22635f + "\", 'success', \"" + ((C0933j) assetBatch.f22636g.get(0)).f22599j + "\");";
        InterfaceC0879f5 interfaceC0879f5 = this.f21980a.f22137i;
        if (interfaceC0879f5 != null) {
            String str2 = Ya.P0;
            ((C0894g5) interfaceC0879f5).a(str2, AbstractC0955k6.a(str2, "access$getTAG$cp(...)", "Success injection ", str));
        }
        this.f21980a.a(assetBatch.f22632c, str);
    }
}
