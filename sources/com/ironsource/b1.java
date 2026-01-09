package com.ironsource;

import android.app.Activity;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.HashMap;
/* loaded from: classes4.dex */
public final class b1 implements a1 {

    /* renamed from: a  reason: collision with root package name */
    private final co f23404a;

    public b1(co networkShowApi) {
        kotlin.jvm.internal.r.g(networkShowApi, "networkShowApi");
        this.f23404a = networkShowApi;
    }

    @Override // com.ironsource.a1
    public void a(Activity activity, sj adInstance) {
        kotlin.jvm.internal.r.g(activity, "activity");
        kotlin.jvm.internal.r.g(adInstance, "adInstance");
        IronLog ironLog = IronLog.ADAPTER_API;
        ironLog.verbose("Show: networkInstanceId=" + adInstance.g() + " adInstanceId=" + adInstance.e());
        this.f23404a.a(activity, adInstance, new HashMap());
    }

    @Override // com.ironsource.a1
    public boolean a(sj adInstance) {
        kotlin.jvm.internal.r.g(adInstance, "adInstance");
        return this.f23404a.a(adInstance);
    }
}
