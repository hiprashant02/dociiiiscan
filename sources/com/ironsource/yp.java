package com.ironsource;

import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.unity3d.mediation.LevelPlay;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
/* loaded from: classes4.dex */
public final class yp {

    /* renamed from: a  reason: collision with root package name */
    private final w2 f28545a;

    /* renamed from: b  reason: collision with root package name */
    private final List<ao> f28546b;

    /* renamed from: c  reason: collision with root package name */
    private final w1 f28547c;

    /* renamed from: d  reason: collision with root package name */
    private final IronSource.AD_UNIT f28548d;

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f28549a;

        static {
            int[] iArr = new int[LevelPlay.AdFormat.values().length];
            try {
                iArr[LevelPlay.AdFormat.REWARDED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LevelPlay.AdFormat.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LevelPlay.AdFormat.BANNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LevelPlay.AdFormat.NATIVE_AD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f28549a = iArr;
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends ir {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ NetworkSettings f28551b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ AdapterBaseInterface f28552c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ AdData f28553d;

        b(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface, AdData adData) {
            this.f28551b = networkSettings;
            this.f28552c = adapterBaseInterface;
            this.f28553d = adData;
        }

        @Override // com.ironsource.ir
        public void a() {
            yp ypVar = yp.this;
            NetworkSettings networkSettings = this.f28551b;
            AdapterBaseInterface networkAdapter = this.f28552c;
            kotlin.jvm.internal.r.f(networkAdapter, "networkAdapter");
            ypVar.a(networkSettings, networkAdapter, this.f28553d);
        }

        @Override // com.ironsource.ir
        public void a(Throwable t10) {
            kotlin.jvm.internal.r.g(t10, "t");
            gv h10 = yp.this.f28545a.e().h();
            h10.g("initProvider - exception while calling networkAdapter.init with " + this.f28551b.getProviderName() + " - " + t10);
        }
    }

    public yp(w2 adUnitTools, LevelPlay.AdFormat adFormat, List<ao> providers, w1 adUnitData) {
        kotlin.jvm.internal.r.g(adUnitTools, "adUnitTools");
        kotlin.jvm.internal.r.g(adFormat, "adFormat");
        kotlin.jvm.internal.r.g(providers, "providers");
        kotlin.jvm.internal.r.g(adUnitData, "adUnitData");
        this.f28545a = adUnitTools;
        this.f28546b = providers;
        this.f28547c = adUnitData;
        this.f28548d = a(adFormat);
    }

    private final IronSource.AD_UNIT a(LevelPlay.AdFormat adFormat) {
        int i10 = a.f28549a[adFormat.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        return IronSource.AD_UNIT.NATIVE_AD;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return IronSource.AD_UNIT.BANNER;
            }
            return IronSource.AD_UNIT.INTERSTITIAL;
        }
        return IronSource.AD_UNIT.REWARDED_VIDEO;
    }

    public final void a() {
        IronLog.INTERNAL.verbose(o1.a(this.f28545a, (String) null, (String) null, 3, (Object) null));
        UUID randomUUID = UUID.randomUUID();
        for (ao aoVar : this.f28546b) {
            NetworkSettings f10 = aoVar.f();
            AdapterBaseInterface b10 = com.ironsource.mediationsdk.c.b().b(f10, this.f28548d, randomUUID);
            if (a(f10, b10)) {
                xt.a(xt.f28402a, new b(f10, b10, this.f28547c.a(f10)), 0L, 2, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface, AdData adData) {
        a("Start initializing provider %s on thread %s", networkSettings);
        adapterBaseInterface.init(adData, ContextProvider.getInstance().getApplicationContext(), null);
        a("Done initializing provider %s on thread %s", networkSettings);
    }

    private final void a(String str, NetworkSettings networkSettings) {
        IronLog ironLog = IronLog.INTERNAL;
        w2 w2Var = this.f28545a;
        kotlin.jvm.internal.j0 j0Var = kotlin.jvm.internal.j0.f48060a;
        String format = String.format(str, Arrays.copyOf(new Object[]{networkSettings.getProviderInstanceName(), Thread.currentThread().getName()}, 2));
        kotlin.jvm.internal.r.f(format, "format(format, *args)");
        ironLog.verbose(o1.a(w2Var, format, (String) null, 2, (Object) null));
    }

    private final boolean a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        if (adapterBaseInterface == null) {
            return false;
        }
        w2 w2Var = this.f28545a;
        IronSource.AD_UNIT ad_unit = this.f28548d;
        String providerInstanceName = networkSettings.getProviderInstanceName();
        kotlin.jvm.internal.r.f(providerInstanceName, "providerSettings.providerInstanceName");
        if (w2Var.a(adapterBaseInterface, ad_unit, providerInstanceName)) {
            return false;
        }
        return networkSettings.shouldEarlyInit() || networkSettings.isIronSource() || networkSettings.isBidder(this.f28548d);
    }
}
