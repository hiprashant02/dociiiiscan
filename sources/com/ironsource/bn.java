package com.ironsource;

import android.text.TextUtils;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.n7;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class bn extends n7<fn, AdapterAdListener> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bn(List<? extends NetworkSettings> list, sm configs, String str, rk publisherDataHolder, IronSourceSegment ironSourceSegment) {
        super(new cn(str, list, configs), publisherDataHolder, ironSourceSegment);
        kotlin.jvm.internal.r.g(configs, "configs");
        kotlin.jvm.internal.r.g(publisherDataHolder, "publisherDataHolder");
    }

    @Override // com.ironsource.n7
    protected boolean H() {
        return false;
    }

    public final void M() {
        gv gvVar;
        int intValue;
        am amVar;
        IronLog.INTERNAL.verbose();
        try {
            fn fnVar = (fn) this.f26272a.d();
            if (fnVar != null) {
                Integer r10 = fnVar.r();
                if (r10 == null) {
                    intValue = this.C.a(this.f26286o.b());
                } else {
                    kotlin.jvm.internal.r.f(r10, "it.sessionDepth ?: sessi…epth(mManagerData.adUnit)");
                    intValue = r10.intValue();
                }
                e2 e2Var = this.f26290s;
                if (e2Var != null && (amVar = e2Var.f24063g) != null) {
                    amVar.a(intValue);
                }
                fnVar.P();
                this.f26272a.a(null);
                this.f26272a.b(null);
            }
            this.f26280i = null;
            a(n7.f.NONE);
        } catch (Throwable th2) {
            o9.d().a(th2);
            String str = "destroyNativeAd - exception = " + th2.getLocalizedMessage();
            IronLog.INTERNAL.error(b(str));
            e2 e2Var2 = this.f26290s;
            if (e2Var2 != null && (gvVar = e2Var2.f24067k) != null) {
                gvVar.g(str);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ironsource.n7
    /* renamed from: b */
    public fn a(NetworkSettings providerSettings, BaseAdAdapter<?, AdapterAdListener> adapter, int i10, String currentAuctionId, m5 item) {
        kotlin.jvm.internal.r.g(providerSettings, "providerSettings");
        kotlin.jvm.internal.r.g(adapter, "adapter");
        kotlin.jvm.internal.r.g(currentAuctionId, "currentAuctionId");
        kotlin.jvm.internal.r.g(item, "item");
        return new fn(this, new m1(IronSource.AD_UNIT.NATIVE_AD, this.f26286o.o(), i10, this.f26278g, currentAuctionId, this.f26276e, this.f26277f, providerSettings, this.f26286o.n()), adapter, this.f26280i, item, this);
    }

    @Override // com.ironsource.n7
    protected l2 g() {
        return new jb();
    }

    @Override // com.ironsource.n7
    protected String l() {
        return "NA";
    }

    @Override // com.ironsource.n7
    protected String o() {
        return IronSourceConstants.OPW_NT_MANAGER_NAME;
    }

    @Override // com.ironsource.n7
    protected boolean v() {
        return false;
    }

    @Override // com.ironsource.n7, com.ironsource.d2
    public Map<String, Object> a(b2 event) {
        kotlin.jvm.internal.r.g(event, "event");
        Map<String, Object> data = super.a(event);
        Placement placement = this.f26280i;
        if (placement != null) {
            kotlin.jvm.internal.r.f(data, "data");
            data.put("placement", placement.getPlacementName());
        }
        UUID uuid = this.f26294w;
        if (uuid != null) {
            kotlin.jvm.internal.r.f(data, "data");
            data.put(IronSourceConstants.EVENTS_OBJECT_ID, uuid);
        }
        kotlin.jvm.internal.r.f(data, "data");
        return data;
    }

    @Override // com.ironsource.n7
    protected JSONObject b(NetworkSettings providerSettings) {
        kotlin.jvm.internal.r.g(providerSettings, "providerSettings");
        JSONObject nativeAdSettings = providerSettings.getNativeAdSettings();
        kotlin.jvm.internal.r.f(nativeAdSettings, "providerSettings.nativeAdSettings");
        return nativeAdSettings;
    }

    public final void a(InternalNativeAdListener nativeAdListener) {
        kotlin.jvm.internal.r.g(nativeAdListener, "nativeAdListener");
        a(new an(nativeAdListener));
    }

    @Override // com.ironsource.n7
    protected void a(IronSourceError ironSourceError) {
        this.f26291t.a(ironSourceError);
    }

    public final void a(Placement placement) {
        String format;
        int b10;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("placement = " + placement);
        if (placement == null || TextUtils.isEmpty(placement.getPlacementName())) {
            kotlin.jvm.internal.j0 j0Var = kotlin.jvm.internal.j0.f48060a;
            Object[] objArr = new Object[1];
            objArr[0] = placement == null ? "placement is null" : "placement name is empty";
            format = String.format("can't load native ad - %s", Arrays.copyOf(objArr, 1));
            kotlin.jvm.internal.r.f(format, "format(format, *args)");
            b10 = a2.b(this.f26286o.b());
        } else if (this.E.b(ContextProvider.getInstance().getApplicationContext(), placement, this.f26286o.b())) {
            kotlin.jvm.internal.j0 j0Var2 = kotlin.jvm.internal.j0.f48060a;
            format = String.format("placement %s is capped", Arrays.copyOf(new Object[]{placement.getPlacementName()}, 1));
            kotlin.jvm.internal.r.f(format, "format(format, *args)");
            b10 = a2.f(this.f26286o.b());
        } else {
            format = null;
            b10 = 510;
        }
        if (TextUtils.isEmpty(format)) {
            this.f26280i = placement;
            A();
            return;
        }
        IronLog.API.error(b(format));
        a(b10, format, false);
    }

    @Override // com.ironsource.n7
    protected void a(q7<?> q7Var, AdInfo adInfo) {
        if (q7Var instanceof fn) {
            fn fnVar = (fn) q7Var;
            this.f26291t.a(fnVar.Q(), fnVar.R(), adInfo);
        }
    }

    @Override // com.ironsource.n7
    protected void G() {
    }
}
