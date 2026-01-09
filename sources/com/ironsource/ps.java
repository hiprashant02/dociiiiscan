package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class ps {

    /* renamed from: a  reason: collision with root package name */
    private zc f26731a;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public final class a extends os {
        public a() {
        }

        @Override // com.ironsource.os, java.lang.Runnable
        public void run() {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
            try {
                mediationAdditionalData.put(IronSourceConstants.EVENTS_DURATION, a());
            } catch (JSONException e10) {
                o9.d().a(e10);
                IronLog.INTERNAL.error(e10.toString());
            }
            jp.P.a(new zb(44, mediationAdditionalData));
        }
    }

    public final void a(cf applicationLifecycleService) {
        kotlin.jvm.internal.r.g(applicationLifecycleService, "applicationLifecycleService");
        this.f26731a = new zc(applicationLifecycleService, new a());
    }
}
