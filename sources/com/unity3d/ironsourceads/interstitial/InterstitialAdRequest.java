package com.unity3d.ironsourceads.interstitial;

import android.os.Bundle;
import com.ironsource.dk;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.zn;
import com.ironsource.zp;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class InterstitialAdRequest {

    /* renamed from: a  reason: collision with root package name */
    private final String f40913a;

    /* renamed from: b  reason: collision with root package name */
    private final String f40914b;

    /* renamed from: c  reason: collision with root package name */
    private final Bundle f40915c;

    /* renamed from: d  reason: collision with root package name */
    private final zp f40916d;

    /* renamed from: e  reason: collision with root package name */
    private final String f40917e;

    /* loaded from: classes4.dex */
    public static final class Builder {

        /* renamed from: a  reason: collision with root package name */
        private final String f40918a;

        /* renamed from: b  reason: collision with root package name */
        private final String f40919b;

        /* renamed from: c  reason: collision with root package name */
        private Bundle f40920c;

        public Builder(String instanceId, String adm) {
            r.g(instanceId, "instanceId");
            r.g(adm, "adm");
            this.f40918a = instanceId;
            this.f40919b = adm;
        }

        public final InterstitialAdRequest build() {
            IronLog ironLog = IronLog.API;
            ironLog.info("instanceId: " + this.f40918a);
            return new InterstitialAdRequest(this.f40918a, this.f40919b, this.f40920c, null);
        }

        public final String getAdm() {
            return this.f40919b;
        }

        public final String getInstanceId() {
            return this.f40918a;
        }

        public final Builder withExtraParams(Bundle extraParams) {
            r.g(extraParams, "extraParams");
            this.f40920c = extraParams;
            return this;
        }
    }

    private InterstitialAdRequest(String str, String str2, Bundle bundle) {
        this.f40913a = str;
        this.f40914b = str2;
        this.f40915c = bundle;
        this.f40916d = new zn(str);
        String b10 = dk.b();
        r.f(b10, "generateMultipleUniqueInstanceId()");
        this.f40917e = b10;
    }

    public final String getAdId$mediationsdk_release() {
        return this.f40917e;
    }

    public final String getAdm() {
        return this.f40914b;
    }

    public final Bundle getExtraParams() {
        return this.f40915c;
    }

    public final String getInstanceId() {
        return this.f40913a;
    }

    public final zp getProviderName$mediationsdk_release() {
        return this.f40916d;
    }

    public /* synthetic */ InterstitialAdRequest(String str, String str2, Bundle bundle, j jVar) {
        this(str, str2, bundle);
    }
}
