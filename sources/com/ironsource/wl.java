package com.ironsource;

import android.content.Context;
import android.os.Handler;
import android.view.Choreographer;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.integration.IntegrationHelper;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.ms;
import com.unity3d.mediation.LevelPlay;
import java.util.ArrayList;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class wl {

    /* renamed from: a */
    private final yi f28293a = new yi(null, 1, null);

    /* loaded from: classes4.dex */
    public static final class a extends ir {

        /* renamed from: a */
        final /* synthetic */ Runnable f28294a;

        a(Runnable runnable) {
            this.f28294a = runnable;
        }

        @Override // com.ironsource.ir
        public void a() {
            this.f28294a.run();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends ir {

        /* renamed from: a */
        final /* synthetic */ jk.a<xj.e0> f28295a;

        b(jk.a<xj.e0> aVar) {
            this.f28295a = aVar;
        }

        @Override // com.ironsource.ir
        public void a() {
            this.f28295a.invoke();
        }
    }

    public final Handler a() {
        return this.f28293a.a();
    }

    public final void b(ir safeRunnable) {
        kotlin.jvm.internal.r.g(safeRunnable, "safeRunnable");
        this.f28293a.a(safeRunnable);
    }

    public static final void b(wl this$0, Runnable runnable) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(runnable, "$runnable");
        Choreographer.getInstance().postFrameCallback(new y10(this$0, runnable));
    }

    public final IronSource.AD_UNIT a(LevelPlay.AdFormat adFormat) {
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        return com.unity3d.mediation.a.a(adFormat);
    }

    public final void c(Runnable runnable) {
        kotlin.jvm.internal.r.g(runnable, "runnable");
        a(this, new z10(this, runnable), 0L, 2, (Object) null);
    }

    public final void d(Runnable runnable) {
        kotlin.jvm.internal.r.g(runnable, "runnable");
        this.f28293a.b(runnable);
    }

    public final void e(Runnable callback) {
        kotlin.jvm.internal.r.g(callback, "callback");
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, callback, 0L, 2, null);
    }

    private final String a(String str, long j10) {
        return "responseOrigin=" + str + ";delayTimeAfterInitProcess=" + j10;
    }

    public final void b(Runnable runnable) {
        kotlin.jvm.internal.r.g(runnable, "runnable");
        a(this, new a20(this, runnable), 0L, 2, (Object) null);
    }

    public final void a(long j10, ms.a responseOrigin, long j11) {
        kotlin.jvm.internal.r.g(responseOrigin, "responseOrigin");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isMultipleAdUnits", 1);
        jSONObject.put(IronSourceConstants.EVENTS_DURATION, j10);
        String a10 = responseOrigin.a();
        kotlin.jvm.internal.r.f(a10, "responseOrigin.value");
        jSONObject.put(IronSourceConstants.EVENTS_EXT1, a(a10, j11));
        wt.a((int) IronSourceConstants.SDK_INIT_SUCCESS, jSONObject);
    }

    public final void b(String adUnitId, int i10, String str) {
        kotlin.jvm.internal.r.g(adUnitId, "adUnitId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorCode", i10);
        jSONObject.putOpt("reason", str);
        jSONObject.put("mediationAdUnitId", adUnitId);
        jSONObject.put("isMultipleAdUnits", 1);
        wt.a((int) IronSourceConstants.TROUBLESHOOTING_AD_UNIT_REWARD_PARSE_ERROR, jSONObject);
    }

    public final void a(Context context) {
        kotlin.jvm.internal.r.g(context, "context");
        IntegrationHelper.validateIntegration(context.getApplicationContext());
    }

    public final void a(ir safeRunnable) {
        kotlin.jvm.internal.r.g(safeRunnable, "safeRunnable");
        a(this, safeRunnable, 0L, 2, (Object) null);
    }

    public final void a(ir safeRunnable, long j10) {
        kotlin.jvm.internal.r.g(safeRunnable, "safeRunnable");
        this.f28293a.a(safeRunnable, j10);
    }

    public final void a(nr error, long j10) {
        kotlin.jvm.internal.r.g(error, "error");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorCode", error.c());
        jSONObject.put("reason", error.d());
        jSONObject.put("isMultipleAdUnits", 1);
        jSONObject.put(IronSourceConstants.EVENTS_DURATION, j10);
        wt.a((int) IronSourceConstants.SDK_INIT_FAILED, jSONObject);
    }

    public static /* synthetic */ void a(wl wlVar, ir irVar, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postTask");
        }
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        wlVar.a(irVar, j10);
    }

    public static final void a(wl this$0, Runnable runnable) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(runnable, "$runnable");
        this$0.f28293a.b(runnable);
    }

    public static final void a(wl this$0, Runnable runnable, long j10) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(runnable, "$runnable");
        this$0.b(runnable);
    }

    public static /* synthetic */ void a(wl wlVar, Runnable runnable, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postOnUIThread");
        }
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        wlVar.a(runnable, j10);
    }

    public static /* synthetic */ void a(wl wlVar, jk.a aVar, long j10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postTask");
        }
        if ((i10 & 2) != 0) {
            j10 = 0;
        }
        wlVar.a(aVar, j10);
    }

    public final void a(Runnable callback) {
        kotlin.jvm.internal.r.g(callback, "callback");
        this.f28293a.a(callback);
    }

    public final void a(Runnable runnable, long j10) {
        kotlin.jvm.internal.r.g(runnable, "runnable");
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(runnable), j10);
    }

    public final void a(String adUnitId, int i10, String str) {
        kotlin.jvm.internal.r.g(adUnitId, "adUnitId");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorCode", i10);
        jSONObject.putOpt("reason", str);
        jSONObject.put("mediationAdUnitId", adUnitId);
        jSONObject.put("isMultipleAdUnits", 1);
        wt.a((int) IronSourceConstants.TROUBLESHOOTING_AD_UNIT_CAPPING_PARSE_ERROR, jSONObject);
    }

    public final void a(String placementName, LevelPlay.AdFormat adFormat, int i10, String str) {
        kotlin.jvm.internal.r.g(placementName, "placementName");
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("errorCode", i10);
        jSONObject.putOpt("reason", str);
        jSONObject.put("placement", placementName);
        jSONObject.put(gl.f24594f, adFormat.getValue());
        jSONObject.put("adf", wt.b(com.unity3d.mediation.a.a(adFormat)));
        jSONObject.put("isMultipleAdUnits", 1);
        wt.a((int) IronSourceConstants.TROUBLESHOOTING_PLACEMENT_CAPPING_PARSE_ERROR, jSONObject);
    }

    public final void a(jk.a<xj.e0> action, long j10) {
        kotlin.jvm.internal.r.g(action, "action");
        a((ir) new b(action), j10);
    }

    public final boolean a(AdapterBaseInterface networkAdapter, IronSource.AD_UNIT adFormat, String providerName) {
        kotlin.jvm.internal.r.g(networkAdapter, "networkAdapter");
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        kotlin.jvm.internal.r.g(providerName, "providerName");
        return wt.a(networkAdapter, adFormat, providerName);
    }

    public final IronSource.AD_UNIT[] a(LevelPlay.AdFormat... adFormats) {
        kotlin.jvm.internal.r.g(adFormats, "adFormats");
        ArrayList arrayList = new ArrayList();
        for (LevelPlay.AdFormat adFormat : adFormats) {
            arrayList.add(a(adFormat));
        }
        return (IronSource.AD_UNIT[]) arrayList.toArray(new IronSource.AD_UNIT[0]);
    }
}
