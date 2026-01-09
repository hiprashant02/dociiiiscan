package com.cv.lufick.common.helper;

import android.util.Log;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.lufick.common.helper.c2;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.inmobi.sdk.InMobiSdk;
import com.ironsource.mediationsdk.IronSource;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import g5.d6;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
/* compiled from: AppMainActivityAdsHelper.java */
/* loaded from: classes2.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    AppMainActivity f13377a;

    /* renamed from: b  reason: collision with root package name */
    private final AtomicBoolean f13378b = new AtomicBoolean(false);

    /* renamed from: c  reason: collision with root package name */
    d6 f13379c;

    public f(AppMainActivity appMainActivity) {
        this.f13377a = appMainActivity;
    }

    private void c() {
        if (this.f13378b.getAndSet(true)) {
            return;
        }
        c.d().f().k("IS_FIRST_CONSENT_CHECKED", true);
        c2.e(c.d(), new c2.a() { // from class: com.cv.lufick.common.helper.e
            @Override // com.cv.lufick.common.helper.c2.a
            public final void a(InitializationStatus initializationStatus) {
                f.this.d(initializationStatus);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void d(InitializationStatus initializationStatus) {
        this.f13377a.initGlobal(r6.b.f51794m);
        this.f13377a.initGBannerHomeBackpress();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void e(wb.d dVar) {
        if (dVar != null) {
            Log.w("AppMainActivity", String.format("%s: %s", Integer.valueOf(dVar.a()), dVar.b()));
        }
        d6 d6Var = this.f13379c;
        if (d6Var != null && d6Var.d()) {
            g(this.f13379c);
            c();
        }
    }

    public static void g(d6 d6Var) {
        String str;
        boolean z10;
        String str2;
        if (d6Var != null) {
            try {
                boolean d10 = d6Var.d();
                IronSource.setConsent(d10);
                if (d10) {
                    str = TelemetryEventStrings.Value.FALSE;
                } else {
                    str = "true";
                }
                IronSource.setMetaData(com.ironsource.mediationsdk.metadata.a.f25786a, str);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(InMobiSdk.IM_GDPR_CONSENT_AVAILABLE, d10);
                    if (d10) {
                        str2 = "1";
                    } else {
                        str2 = "0";
                    }
                    jSONObject.put(InMobiSdk.IM_GDPR_CONSENT_GDPR_APPLIES, str2);
                    com.google.ads.mediation.inmobi.g.b(jSONObject);
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
                com.vungle.ads.f0.setGDPRStatus(d10, "1.0.0");
                if (!d10) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                com.vungle.ads.f0.setCCPAStatus(z10);
            } catch (Exception e11) {
                o6.a.h(e11);
            }
        }
    }

    public void f() {
        if (l5.c.b()) {
            c();
            return;
        }
        try {
            this.f13377a.setDefaultAdaptiveSizeToBanner(r6.b.f51794m);
            d6 f10 = d6.f(this.f13377a.getApplicationContext());
            this.f13379c = f10;
            f10.e(this.f13377a, new d6.a() { // from class: com.cv.lufick.common.helper.d
                @Override // g5.d6.a
                public final void a(wb.d dVar) {
                    f.this.e(dVar);
                }
            });
        } catch (Throwable th2) {
            o6.a.h(th2);
        }
        d6 d6Var = this.f13379c;
        if (d6Var != null && d6Var.d()) {
            c();
        }
    }
}
