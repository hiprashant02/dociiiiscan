package com.unity3d.ironsourceads.rewarded;

import android.os.Bundle;
import com.ironsource.dk;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.zn;
import com.ironsource.zp;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class RewardedAdRequest {

    /* renamed from: a  reason: collision with root package name */
    private final String f40926a;

    /* renamed from: b  reason: collision with root package name */
    private final String f40927b;

    /* renamed from: c  reason: collision with root package name */
    private final Bundle f40928c;

    /* renamed from: d  reason: collision with root package name */
    private final zp f40929d;

    /* renamed from: e  reason: collision with root package name */
    private final String f40930e;

    /* loaded from: classes4.dex */
    public static final class Builder {

        /* renamed from: a  reason: collision with root package name */
        private final String f40931a;

        /* renamed from: b  reason: collision with root package name */
        private final String f40932b;

        /* renamed from: c  reason: collision with root package name */
        private Bundle f40933c;

        public Builder(String instanceId, String adm) {
            r.g(instanceId, "instanceId");
            r.g(adm, "adm");
            this.f40931a = instanceId;
            this.f40932b = adm;
        }

        public final RewardedAdRequest build() {
            IronLog ironLog = IronLog.API;
            ironLog.info("instanceId: " + this.f40931a);
            return new RewardedAdRequest(this.f40931a, this.f40932b, this.f40933c, null);
        }

        public final String getAdm() {
            return this.f40932b;
        }

        public final String getInstanceId() {
            return this.f40931a;
        }

        public final Builder withExtraParams(Bundle extraParams) {
            r.g(extraParams, "extraParams");
            this.f40933c = extraParams;
            return this;
        }
    }

    private RewardedAdRequest(String str, String str2, Bundle bundle) {
        this.f40926a = str;
        this.f40927b = str2;
        this.f40928c = bundle;
        this.f40929d = new zn(str);
        String b10 = dk.b();
        r.f(b10, "generateMultipleUniqueInstanceId()");
        this.f40930e = b10;
    }

    public final String getAdId$mediationsdk_release() {
        return this.f40930e;
    }

    public final String getAdm() {
        return this.f40927b;
    }

    public final Bundle getExtraParams() {
        return this.f40928c;
    }

    public final String getInstanceId() {
        return this.f40926a;
    }

    public final zp getProviderName$mediationsdk_release() {
        return this.f40929d;
    }

    public /* synthetic */ RewardedAdRequest(String str, String str2, Bundle bundle, j jVar) {
        this(str, str2, bundle);
    }
}
