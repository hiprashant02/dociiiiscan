package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.qf;
import java.util.Locale;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class pb implements qf, qf.a {

    /* renamed from: a  reason: collision with root package name */
    private JSONObject f26623a = new JSONObject();

    private final JSONObject h() {
        JSONObject optJSONObject = this.f26623a.optJSONObject(qb.f26830a);
        if (optJSONObject == null) {
            return new JSONObject();
        }
        return optJSONObject;
    }

    @Override // com.ironsource.qf.a
    public void a(JSONObject jSONObject) {
        if (jSONObject == null) {
            jSONObject = this.f26623a;
        }
        this.f26623a = jSONObject;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("setEpConfig: " + this.f26623a);
    }

    @Override // com.ironsource.rb
    public long b() {
        Long r10;
        String optString = h().optString(sb.f27071d);
        kotlin.jvm.internal.r.f(optString, "traits.optString(LPM_DEL…_TIME_AFTER_INIT_PROCESS)");
        r10 = kotlin.text.t.r(optString);
        if (r10 != null) {
            return r10.longValue();
        }
        return 2000L;
    }

    @Override // com.ironsource.rb
    public int c() {
        Integer p10;
        String optString = h().optString(sb.f27069b);
        kotlin.jvm.internal.r.f(optString, "traits.optString(ISN_CTRL_INIT_DELAY)");
        p10 = kotlin.text.t.p(optString);
        if (p10 != null) {
            return p10.intValue();
        }
        return 0;
    }

    @Override // com.ironsource.qf
    public JSONObject config() {
        return this.f26623a;
    }

    @Override // com.ironsource.rb
    public boolean d() {
        return h().optBoolean(sb.f27072e, true);
    }

    @Override // com.ironsource.rb
    public long e() {
        Long r10;
        String optString = h().optString(sb.f27070c);
        kotlin.jvm.internal.r.f(optString, "traits.optString(LPM_BN_…FRESH_ANIMATION_DURATION)");
        r10 = kotlin.text.t.r(optString);
        if (r10 != null) {
            return r10.longValue();
        }
        return 0L;
    }

    @Override // com.ironsource.rb
    public boolean f() {
        return h().optBoolean(sb.f27074g, true);
    }

    @Override // com.ironsource.rb
    public boolean g() {
        String optString = h().optString(sb.f27068a);
        kotlin.jvm.internal.r.f(optString, "traits.optString(IS_EP_CONFIG_ENABLED)");
        String lowerCase = optString.toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.r.f(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        return kotlin.jvm.internal.r.b(lowerCase, "true");
    }

    @Override // com.ironsource.rb
    public boolean a() {
        return h().optBoolean(sb.f27073f, true);
    }
}
