package com.ironsource;

import android.text.TextUtils;
import com.ironsource.e2;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.p1;
import java.lang.ref.WeakReference;
import java.util.Arrays;
/* loaded from: classes4.dex */
public final class l6 extends p1 {

    /* renamed from: k  reason: collision with root package name */
    private final WeakReference<o6> f25108k;

    /* renamed from: l  reason: collision with root package name */
    private final a f25109l;

    /* renamed from: m  reason: collision with root package name */
    private final m6 f25110m;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes4.dex */
    public final class a extends p1.a implements z5 {
        public a() {
            super();
        }

        @Override // com.ironsource.z5
        public void a(x5 instance) {
            kotlin.jvm.internal.r.g(instance, "instance");
            IronLog.INTERNAL.verbose(l6.this.a(instance.p()));
            o6 o6Var = (o6) l6.this.f25108k.get();
            if (o6Var != null) {
                o6Var.d();
            }
        }

        @Override // com.ironsource.p1.a, com.ironsource.e0
        public void b(a0 instance) {
            kotlin.jvm.internal.r.g(instance, "instance");
            super.b(instance);
            y1 i10 = l6.this.i();
            if (i10 != null) {
                i10.b();
            }
        }

        @Override // com.ironsource.z5
        public void c(x5 instance) {
            kotlin.jvm.internal.r.g(instance, "instance");
            IronLog.INTERNAL.verbose(l6.this.a(instance.p()));
            o6 o6Var = (o6) l6.this.f25108k.get();
            if (o6Var != null) {
                o6Var.e();
            }
        }

        @Override // com.ironsource.z5
        public void b(x5 instance) {
            kotlin.jvm.internal.r.g(instance, "instance");
            IronLog.INTERNAL.verbose(l6.this.a(instance.p()));
            o6 o6Var = (o6) l6.this.f25108k.get();
            if (o6Var != null) {
                o6Var.g();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l6(o1 tools, m6 adUnitData, o6 listener) {
        super(tools, adUnitData, listener, null, 8, null);
        String str;
        String format;
        int b10;
        kotlin.jvm.internal.r.g(tools, "tools");
        kotlin.jvm.internal.r.g(adUnitData, "adUnitData");
        kotlin.jvm.internal.r.g(listener, "listener");
        this.f25108k = new WeakReference<>(listener);
        this.f25109l = new a();
        this.f25110m = adUnitData;
        Placement g10 = g();
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("placement = " + g10);
        if (g10 != null && !TextUtils.isEmpty(g10.getPlacementName())) {
            format = null;
            b10 = 510;
        } else {
            kotlin.jvm.internal.j0 j0Var = kotlin.jvm.internal.j0.f48060a;
            Object[] objArr = new Object[1];
            if (g10 == null) {
                str = "placement is null";
            } else {
                str = "placement name is empty";
            }
            objArr[0] = str;
            format = String.format("can't load banner - %s", Arrays.copyOf(objArr, 1));
            kotlin.jvm.internal.r.f(format, "format(format, *args)");
            b10 = a2.b(adUnitData.b().a());
        }
        if (format != null) {
            IronLog.API.error(a(format));
            a(b10, format);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final a0 a(l6 this$0, b0 instanceData, h0 adInstancePayload) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        kotlin.jvm.internal.r.g(instanceData, "instanceData");
        kotlin.jvm.internal.r.g(adInstancePayload, "adInstancePayload");
        return new x5(new w2(this$0.f(), e2.b.PROVIDER), instanceData, adInstancePayload, this$0.f25109l);
    }

    @Override // com.ironsource.p1
    public r1 b() {
        return new s6(this.f25110m.b(), a(m()));
    }

    private final ISBannerSize m() {
        return f().a(this.f25110m.b().g());
    }

    @Override // com.ironsource.p1
    protected d0 a() {
        return new lz(this);
    }

    private final ISBannerSize a(ISBannerSize iSBannerSize) {
        return iSBannerSize.isSmart() ? AdapterUtils.isLargeScreen(ContextProvider.getInstance().getApplicationContext()) ? com.ironsource.mediationsdk.l.a() : ISBannerSize.BANNER : iSBannerSize;
    }

    public final void a(sv svVar, y1 displayListener) {
        kotlin.jvm.internal.r.g(displayListener, "displayListener");
        if (svVar != null) {
            a(new b6(svVar), displayListener);
        }
    }
}
