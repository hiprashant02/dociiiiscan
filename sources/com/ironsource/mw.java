package com.ironsource;

import android.content.Context;
import com.ironsource.b9;
import com.ironsource.fh;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.controller.FeaturesManager;
import com.ironsource.sdk.utils.Logger;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class mw {

    /* renamed from: a  reason: collision with root package name */
    private final String f26241a;

    /* renamed from: b  reason: collision with root package name */
    private Context f26242b;

    /* renamed from: c  reason: collision with root package name */
    private e9 f26243c;

    /* renamed from: d  reason: collision with root package name */
    private wa f26244d;

    /* renamed from: e  reason: collision with root package name */
    private int f26245e;

    /* renamed from: f  reason: collision with root package name */
    private gb f26246f;

    /* renamed from: g  reason: collision with root package name */
    private int f26247g;

    /* renamed from: h  reason: collision with root package name */
    private int f26248h;

    /* renamed from: i  reason: collision with root package name */
    private final String f26249i = mw.class.getSimpleName();

    /* renamed from: j  reason: collision with root package name */
    private a f26250j;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes4.dex */
    public enum a {
        NOT_RECOVERED,
        RECOVERED,
        IN_RECOVERING,
        NOT_ALLOWED
    }

    public mw(Context context, e9 e9Var, wa waVar, int i10, gb gbVar, String str) {
        a h10 = h();
        this.f26250j = h10;
        if (h10 != a.NOT_ALLOWED) {
            this.f26242b = context;
            this.f26243c = e9Var;
            this.f26244d = waVar;
            this.f26245e = i10;
            this.f26246f = gbVar;
            this.f26247g = 0;
        }
        this.f26241a = str;
    }

    private a h() {
        this.f26248h = FeaturesManager.getInstance().getInitRecoverTrials();
        String str = this.f26249i;
        Logger.i(str, "getInitialState mMaxAllowedTrials: " + this.f26248h);
        if (this.f26248h <= 0) {
            Logger.i(this.f26249i, "recovery is not allowed by config");
            return a.NOT_ALLOWED;
        }
        return a.NOT_RECOVERED;
    }

    private void j() {
        if (this.f26247g == this.f26248h) {
            Logger.i(this.f26249i, "handleRecoveringEndedFailed | Reached max trials");
            this.f26250j = a.NOT_ALLOWED;
            a();
            return;
        }
        this.f26250j = a.NOT_RECOVERED;
    }

    private void k() {
        a();
        this.f26250j = a.RECOVERED;
    }

    public void a() {
        this.f26242b = null;
        this.f26243c = null;
        this.f26244d = null;
        this.f26246f = null;
    }

    public Context b() {
        return this.f26242b;
    }

    public String c() {
        return this.f26241a;
    }

    public e9 d() {
        return this.f26243c;
    }

    public int e() {
        return this.f26245e;
    }

    public wa f() {
        return this.f26244d;
    }

    public gb g() {
        return this.f26246f;
    }

    public JSONObject i() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(b9.h.A0, m());
            jSONObject.put(b9.h.B0, this.f26247g);
            jSONObject.put(b9.h.C0, this.f26248h);
        } catch (JSONException e10) {
            o9.d().a(e10);
            IronLog.INTERNAL.error(e10.toString());
        }
        return jSONObject;
    }

    public boolean l() {
        if (this.f26250j == a.IN_RECOVERING) {
            return true;
        }
        return false;
    }

    public boolean m() {
        if (this.f26250j == a.RECOVERED) {
            return true;
        }
        return false;
    }

    public void n() {
        a aVar = this.f26250j;
        a aVar2 = a.IN_RECOVERING;
        if (aVar != aVar2) {
            this.f26247g++;
            Logger.i(this.f26249i, "recoveringStarted - trial number " + this.f26247g);
            this.f26250j = aVar2;
        }
    }

    public void a(boolean z10) {
        if (this.f26250j != a.IN_RECOVERING) {
            return;
        }
        if (z10) {
            k();
        } else {
            j();
        }
    }

    public boolean a(fh.c cVar, fh.b bVar) {
        Logger.i(this.f26249i, "shouldRecoverWebController: ");
        a aVar = this.f26250j;
        if (aVar == a.NOT_ALLOWED) {
            Logger.i(this.f26249i, "shouldRecoverWebController: false | recover is not allowed");
            return false;
        } else if (cVar != fh.c.Native) {
            String str = this.f26249i;
            Logger.i(str, "shouldRecoverWebController: false | current controller type is: " + cVar);
            return false;
        } else if (bVar == fh.b.Loading || bVar == fh.b.None) {
            Logger.i(this.f26249i, "shouldRecoverWebController: false | a Controller is currently loading");
            return false;
        } else if (aVar == a.RECOVERED) {
            Logger.i(this.f26249i, "shouldRecoverWebController: false | already recovered");
            return false;
        } else if (aVar == a.IN_RECOVERING) {
            Logger.i(this.f26249i, "shouldRecoverWebController: false | currently in recovering");
            return false;
        } else if (this.f26242b == null || this.f26243c == null || this.f26244d == null) {
            Logger.i(this.f26249i, "shouldRecoverWebController: false | missing mandatory param");
            return false;
        } else {
            Logger.i(this.f26249i, "shouldRecoverWebController: true | allow recovering ");
            return true;
        }
    }
}
