package com.ironsource;

import android.app.Activity;
import com.ironsource.j2;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterAdFullScreenInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.q7;
import com.microsoft.identity.common.java.telemetry.TelemetryEventStrings;
import java.util.Locale;
/* loaded from: classes4.dex */
public abstract class m7<Listener extends j2> extends q7<Listener> implements AdapterAdInteractionListener {

    /* loaded from: classes4.dex */
    class a extends ir {
        a() {
        }

        @Override // com.ironsource.ir
        public void a() {
            m7.this.P();
        }
    }

    /* loaded from: classes4.dex */
    class b extends ir {
        b() {
        }

        @Override // com.ironsource.ir
        public void a() {
            m7.this.S();
        }
    }

    /* loaded from: classes4.dex */
    class c extends ir {
        c() {
        }

        @Override // com.ironsource.ir
        public void a() {
            m7.this.Q();
        }
    }

    /* loaded from: classes4.dex */
    class d extends ir {
        d() {
        }

        @Override // com.ironsource.ir
        public void a() {
            m7.this.T();
        }
    }

    /* loaded from: classes4.dex */
    class e extends ir {
        e() {
        }

        @Override // com.ironsource.ir
        public void a() {
            m7.this.R();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class f extends ir {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f25319a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f25320b;

        f(int i10, String str) {
            this.f25319a = i10;
            this.f25320b = str;
        }

        @Override // com.ironsource.ir
        public void a() {
            m7.this.b(this.f25319a, this.f25320b);
        }
    }

    public m7(up upVar, m1 m1Var, BaseAdAdapter<?, ?> baseAdAdapter, c3 c3Var, m5 m5Var, Listener listener) {
        super(upVar, m1Var, baseAdAdapter, c3Var, m5Var, listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P() {
        String str;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(d());
        synchronized (this.f26803q) {
            if (this.f26791e == q7.h.SHOWING) {
                a(q7.h.NONE);
                if (this.f26790d != null) {
                    String str2 = "";
                    if (this.f26787a.a() == IronSource.AD_UNIT.REWARDED_VIDEO) {
                        String d10 = ((j2) this.f26788b).d();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("otherInstanceAvailable = ");
                        if (d10.length() > 0) {
                            str = "true|" + d10;
                        } else {
                            str = TelemetryEventStrings.Value.FALSE;
                        }
                        sb2.append(str);
                        str2 = sb2.toString();
                    }
                    this.f26790d.f24066j.a(j(), str2);
                }
                ((j2) this.f26788b).a(this);
                return;
            }
            ironLog.error("unexpected ad closed for " + k() + " - state = " + this.f26791e);
            e2 e2Var = this.f26790d;
            if (e2Var != null) {
                e2Var.f24067k.k("unexpected ad closed - state = " + this.f26791e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q() {
        IronLog.INTERNAL.verbose(d());
        e2 e2Var = this.f26790d;
        if (e2Var != null) {
            e2Var.f24066j.d(j());
        }
        ((j2) this.f26788b).c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R() {
        IronLog.INTERNAL.verbose(d());
        e2 e2Var = this.f26790d;
        if (e2Var != null) {
            e2Var.f24066j.l(j());
        }
        ((j2) this.f26788b).b((m7<?>) this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        IronLog.INTERNAL.verbose(d());
        e2 e2Var = this.f26790d;
        if (e2Var != null) {
            e2Var.f24066j.i(j());
        }
        ((j2) this.f26788b).d(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T() {
        IronLog.INTERNAL.verbose(d());
        e2 e2Var = this.f26790d;
        if (e2Var != null) {
            e2Var.f24066j.k(j());
        }
    }

    static String a(q7.h hVar, int i10, String str) {
        return String.format(Locale.ENGLISH, "unexpected show failed, state - %s, error - %d %s", hVar, Integer.valueOf(i10), str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i10, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("error = " + i10 + ", " + str));
        q7.h hVar = this.f26791e;
        if (hVar == q7.h.SHOWING) {
            a(q7.h.FAILED);
            e2 e2Var = this.f26790d;
            if (e2Var != null) {
                e2Var.f24066j.a(j(), i10, str, "");
            }
            ((j2) this.f26788b).a(new IronSourceError(i10, str), (m7<?>) this);
            return;
        }
        String a10 = a(hVar, i10, str);
        ironLog.error(a(a10));
        e2 e2Var2 = this.f26790d;
        if (e2Var2 != null) {
            e2Var2.f24067k.s(a10);
        }
    }

    @Override // com.ironsource.q7
    public boolean B() {
        BaseAdAdapter<?, AdapterAdListener> baseAdAdapter;
        if (this.f26797k == null || !y()) {
            return false;
        }
        try {
            baseAdAdapter = this.f26789c;
        } catch (Throwable th2) {
            o9.d().a(th2);
            String str = "isReadyToShow - exception = " + th2.getMessage() + " - state = " + this.f26791e;
            IronLog.INTERNAL.error(a(str));
            e2 e2Var = this.f26790d;
            if (e2Var != null) {
                e2Var.f24067k.g(str);
            }
        }
        if (baseAdAdapter instanceof AdapterAdFullScreenInterface) {
            return ((AdapterAdFullScreenInterface) baseAdAdapter).isAdAvailable(this.f26797k);
        }
        IronLog.INTERNAL.error(a("isReadyToShow - adapter not instance of AdapterAdFullScreenInterface"));
        e2 e2Var2 = this.f26790d;
        if (e2Var2 != null) {
            e2Var2.f24067k.g("isReadyToShow - adapter not instance of AdapterAdFullScreenInterface");
        }
        return false;
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdClosed() {
        if (!u().c()) {
            P();
        } else {
            u().a(new a());
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdEnded() {
        if (!u().c()) {
            Q();
        } else {
            u().a(new c());
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdShowFailed(int i10, String str) {
        if (!u().c()) {
            b(i10, str);
        } else {
            u().a(new f(i10, str));
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdShowSuccess() {
        if (!u().c()) {
            R();
        } else {
            u().a(new e());
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdStarted() {
        if (!u().c()) {
            S();
        } else {
            u().a(new b());
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener
    public void onAdVisible() {
        if (!u().c()) {
            T();
        } else {
            u().a(new d());
        }
    }

    public void a(Activity activity, Placement placement) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(a("placementName = " + placement.getPlacementName()));
        try {
            this.f26793g = placement;
            a(q7.h.SHOWING);
            this.f26790d.f24066j.a(activity, j());
            BaseAdAdapter<?, AdapterAdListener> baseAdAdapter = this.f26789c;
            if (baseAdAdapter instanceof AdapterAdFullScreenInterface) {
                ((AdapterAdFullScreenInterface) baseAdAdapter).showAd(this.f26797k, this);
            } else {
                ironLog.error(a("showAd - adapter not instance of AdapterAdFullScreenInterface"));
                e2 e2Var = this.f26790d;
                if (e2Var != null) {
                    e2Var.f24067k.g("showAd - adapter not instance of AdapterAdFullScreenInterface");
                }
            }
        } catch (Throwable th2) {
            o9.d().a(th2);
            a(q7.h.FAILED);
            String str = "showAd - exception = " + th2.getMessage() + " - state = " + this.f26791e;
            IronLog.INTERNAL.error(a(str));
            e2 e2Var2 = this.f26790d;
            if (e2Var2 != null) {
                e2Var2.f24067k.g(str);
            }
            onAdShowFailed(a2.h(this.f26787a.a()), str);
        }
    }

    public void b(boolean z10) {
        e2 e2Var = this.f26790d;
        if (e2Var != null) {
            e2Var.f24066j.a(z10);
        }
    }
}
