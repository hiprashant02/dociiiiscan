package com.ironsource;

import android.app.ActivityManager;
import android.content.Context;
import android.text.TextUtils;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.WaterfallConfiguration;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class bk {

    /* renamed from: a  reason: collision with root package name */
    ke f23731a = new ke();

    public void a(int i10) {
        this.f23731a.a(ge.f24518g0, Integer.valueOf(i10));
    }

    public void b(int i10) {
        if (i10 >= 0) {
            this.f23731a.a(ge.Q0, Integer.valueOf(i10));
        }
    }

    public void c(int i10) {
        this.f23731a.a(ge.f24512e0, Integer.valueOf(i10));
    }

    public void d(String str) {
        this.f23731a.a(com.ironsource.mediationsdk.metadata.a.f25794i, str);
    }

    public void e(String str) {
        this.f23731a.a(ge.X0, str);
    }

    public void f(String str) {
        this.f23731a.a(ge.A, str);
    }

    public void g(String str) {
        this.f23731a.a(ge.f24501a1, str);
    }

    public void h(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f23731a.a(ge.f24509d0, str);
        }
    }

    public void a(Context context) {
        this.f23731a.a(context);
    }

    public void b(Context context) {
        of f10 = nm.S().f();
        ActivityManager.MemoryInfo z10 = f10.z(context);
        this.f23731a.a(ge.f24565w, f10.c(z10));
        this.f23731a.a(ge.f24568x, f10.b(z10));
    }

    public void c(String str) {
        this.f23731a.a(ge.J0, str);
    }

    public void a(hg hgVar) {
        try {
            HashMap hashMap = new HashMap();
            hashMap.put(ge.D, hgVar.a());
            hashMap.put(ge.C, hgVar.b());
            hashMap.put(ge.U, hgVar.c());
            this.f23731a.a(hashMap);
        } catch (Exception e10) {
            o9.d().a(e10);
        }
    }

    public void b(String str) {
        this.f23731a.a(ge.H0, str);
    }

    public void a(IronSource.AD_UNIT ad_unit, WaterfallConfiguration waterfallConfiguration) {
        JSONObject jSONObject = new JSONObject();
        if (waterfallConfiguration != null) {
            try {
                jSONObject.put(ge.f24552r1, waterfallConfiguration.getFloor());
                jSONObject.put(ge.f24555s1, waterfallConfiguration.getCeiling());
            } catch (JSONException e10) {
                o9.d().a(e10);
            }
        }
        if (jSONObject.length() == 0) {
            this.f23731a.a(ge.f24549q1, x2.a(ad_unit));
        } else {
            this.f23731a.a(ge.f24549q1, jSONObject, x2.a(ad_unit));
        }
    }

    public void b(JSONObject jSONObject) {
        this.f23731a.a(ge.f24507c1, (Object) jSONObject);
    }

    public void a(Boolean bool) {
        this.f23731a.a(ge.R0, bool);
    }

    public void b(boolean z10) {
        this.f23731a.a("gpi", Boolean.valueOf(z10));
    }

    public void a(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f23731a.a(ge.M0, str);
    }

    public void a(JSONObject jSONObject) {
        this.f23731a.a(ge.f24559u, (Object) jSONObject);
    }

    public void a(boolean z10) {
        this.f23731a.a(ge.O0, Boolean.valueOf(z10));
    }
}
