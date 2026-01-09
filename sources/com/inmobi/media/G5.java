package com.inmobi.media;

import java.util.Calendar;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class G5 extends kotlin.jvm.internal.s implements jk.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ H5 f21512a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public G5(H5 h52) {
        super(0);
        this.f21512a = h52;
    }

    @Override // jk.a
    public final Object invoke() {
        D5 d52 = this.f21512a.f21535a;
        JSONObject jSONObject = d52.f21381a;
        JSONArray jSONArray = d52.f21382b;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("vitals", jSONObject);
        jSONObject2.put("log", jSONArray);
        String jSONObject3 = jSONObject2.toString();
        kotlin.jvm.internal.r.f(jSONObject3, "toString(...)");
        N6.a("IncompleteLogFinalizer", jSONObject3, this.f21512a.f21535a.f21383c.f23156a);
        String str = this.f21512a.f21535a.f21383c.f23156a;
        long timeInMillis = Calendar.getInstance().getTimeInMillis();
        C1170z6 c1170z6 = this.f21512a.f21535a.f21383c;
        Db.d().b(new C1170z6(str, timeInMillis, 0, c1170z6.f23159d, true, c1170z6.f23161f));
        return xj.e0.f54843a;
    }
}
