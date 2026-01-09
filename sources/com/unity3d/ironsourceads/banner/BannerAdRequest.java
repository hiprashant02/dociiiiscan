package com.unity3d.ironsourceads.banner;

import android.content.Context;
import android.os.Bundle;
import com.ironsource.dk;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.zn;
import com.ironsource.zp;
import com.unity3d.ironsourceads.AdSize;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
/* loaded from: classes4.dex */
public final class BannerAdRequest {

    /* renamed from: a  reason: collision with root package name */
    private final Context f40894a;

    /* renamed from: b  reason: collision with root package name */
    private final String f40895b;

    /* renamed from: c  reason: collision with root package name */
    private final String f40896c;

    /* renamed from: d  reason: collision with root package name */
    private final AdSize f40897d;

    /* renamed from: e  reason: collision with root package name */
    private final Bundle f40898e;

    /* renamed from: f  reason: collision with root package name */
    private final zp f40899f;

    /* renamed from: g  reason: collision with root package name */
    private final String f40900g;

    /* loaded from: classes4.dex */
    public static final class Builder {

        /* renamed from: a  reason: collision with root package name */
        private final Context f40901a;

        /* renamed from: b  reason: collision with root package name */
        private final String f40902b;

        /* renamed from: c  reason: collision with root package name */
        private final String f40903c;

        /* renamed from: d  reason: collision with root package name */
        private final AdSize f40904d;

        /* renamed from: e  reason: collision with root package name */
        private Bundle f40905e;

        public Builder(Context context, String instanceId, String adm, AdSize size) {
            r.g(context, "context");
            r.g(instanceId, "instanceId");
            r.g(adm, "adm");
            r.g(size, "size");
            this.f40901a = context;
            this.f40902b = instanceId;
            this.f40903c = adm;
            this.f40904d = size;
        }

        public final BannerAdRequest build() {
            IronLog ironLog = IronLog.API;
            ironLog.info("instanceId: " + this.f40902b + ", size: " + this.f40904d.getSizeDescription());
            return new BannerAdRequest(this.f40901a, this.f40902b, this.f40903c, this.f40904d, this.f40905e, null);
        }

        public final String getAdm() {
            return this.f40903c;
        }

        public final Context getContext() {
            return this.f40901a;
        }

        public final String getInstanceId() {
            return this.f40902b;
        }

        public final AdSize getSize() {
            return this.f40904d;
        }

        public final Builder withExtraParams(Bundle extraParams) {
            r.g(extraParams, "extraParams");
            this.f40905e = extraParams;
            return this;
        }
    }

    private BannerAdRequest(Context context, String str, String str2, AdSize adSize, Bundle bundle) {
        this.f40894a = context;
        this.f40895b = str;
        this.f40896c = str2;
        this.f40897d = adSize;
        this.f40898e = bundle;
        this.f40899f = new zn(str);
        String b10 = dk.b();
        r.f(b10, "generateMultipleUniqueInstanceId()");
        this.f40900g = b10;
    }

    public final String getAdId$mediationsdk_release() {
        return this.f40900g;
    }

    public final String getAdm() {
        return this.f40896c;
    }

    public final Context getContext() {
        return this.f40894a;
    }

    public final Bundle getExtraParams() {
        return this.f40898e;
    }

    public final String getInstanceId() {
        return this.f40895b;
    }

    public final zp getProviderName$mediationsdk_release() {
        return this.f40899f;
    }

    public final AdSize getSize() {
        return this.f40897d;
    }

    public /* synthetic */ BannerAdRequest(Context context, String str, String str2, AdSize adSize, Bundle bundle, j jVar) {
        this(context, str, str2, adSize, bundle);
    }
}
