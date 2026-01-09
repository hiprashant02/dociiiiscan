package com.ironsource;

import android.content.Context;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.unity3d.ironsourceads.InitListener;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class x0 implements w0 {

    /* renamed from: a  reason: collision with root package name */
    private final rn f28323a;

    /* loaded from: classes4.dex */
    public static final class a implements oo {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ mi f28324a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ InitListener f28325b;

        a(mi miVar, InitListener initListener) {
            this.f28324a = miVar;
            this.f28325b = initListener;
        }

        @Override // com.ironsource.oo
        public void onFail(gh error) {
            kotlin.jvm.internal.r.g(error, "error");
            IronLog ironLog = IronLog.ADAPTER_API;
            ironLog.verbose("initSDKWithNetworkConfigurations error: " + error);
            this.f28325b.onInitFailed(wb.f28234a.a(new IronSourceError(error.a(), error.b())));
        }

        @Override // com.ironsource.oo
        public void onSuccess() {
            String str;
            JSONObject jSONObject;
            IronLog ironLog = IronLog.ADAPTER_API;
            ironLog.verbose("initSDKWithNetworkConfigurations success");
            StringBuilder sb2 = new StringBuilder();
            sb2.append("controllerURL = ");
            v0 e10 = this.f28324a.e();
            Integer num = null;
            if (e10 != null) {
                str = e10.c();
            } else {
                str = null;
            }
            sb2.append(str);
            ironLog.verbose(sb2.toString());
            StringBuilder sb3 = new StringBuilder();
            sb3.append("controllerConfig = ");
            v0 e11 = this.f28324a.e();
            if (e11 != null) {
                jSONObject = e11.a();
            } else {
                jSONObject = null;
            }
            sb3.append(jSONObject);
            ironLog.verbose(sb3.toString());
            StringBuilder sb4 = new StringBuilder();
            sb4.append("debugMode = ");
            v0 e12 = this.f28324a.e();
            if (e12 != null) {
                num = Integer.valueOf(e12.b());
            }
            sb4.append(num);
            ironLog.verbose(sb4.toString());
            ironLog.verbose("applicationKey = " + this.f28324a.d());
            ironLog.verbose("userId = " + this.f28324a.h());
            this.f28325b.onInitSuccess();
        }
    }

    public x0(rn networkInitApi) {
        kotlin.jvm.internal.r.g(networkInitApi, "networkInitApi");
        this.f28323a = networkInitApi;
    }

    @Override // com.ironsource.w0
    public void a(Context context, mi initConfig, InitListener initListener) {
        int i10;
        JSONObject a10;
        String c10;
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(initConfig, "initConfig");
        kotlin.jvm.internal.r.g(initListener, "initListener");
        rn rnVar = this.f28323a;
        v0 e10 = initConfig.e();
        if (e10 != null) {
            i10 = e10.b();
        } else {
            i10 = 0;
        }
        rnVar.a(i10);
        v0 e11 = initConfig.e();
        if (e11 != null && (c10 = e11.c()) != null) {
            this.f28323a.b(c10);
        }
        v0 e12 = initConfig.e();
        if (e12 != null && (a10 = e12.a()) != null) {
            rn rnVar2 = this.f28323a;
            String jSONObject = a10.toString();
            kotlin.jvm.internal.r.f(jSONObject, "applicationConfig.toString()");
            rnVar2.a(jSONObject);
        }
        Map<String, String> a11 = new pn().a();
        this.f28323a.a(new a(initConfig, initListener));
        this.f28323a.a(context, initConfig.d(), initConfig.h(), a11);
    }
}
