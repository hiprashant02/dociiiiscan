package com.ironsource;

import android.app.Activity;
import com.ironsource.environment.ContextProvider;
import com.ironsource.m7;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdInteractionListener;
import com.ironsource.mediationsdk.h;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.n7;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.List;
/* loaded from: classes4.dex */
public abstract class l7<Smash extends m7<?>, Listener extends AdapterAdInteractionListener> extends n7<Smash, Listener> implements j2 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes4.dex */
    public class a extends ir {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Activity f25112a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Placement f25113b;

        a(Activity activity, Placement placement) {
            this.f25112a = activity;
            this.f25113b = placement;
        }

        @Override // com.ironsource.ir
        public void a() {
            l7.this.b(this.f25112a, this.f25113b);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public l7(u0 u0Var, rk rkVar, IronSourceSegment ironSourceSegment) {
        super(u0Var, rkVar, ironSourceSegment);
    }

    private String a(List<Smash> list) {
        StringBuilder sb2 = new StringBuilder();
        for (Smash smash : list) {
            if (smash.e() != null) {
                sb2.append(smash.c());
                sb2.append(":");
                sb2.append(smash.e());
                sb2.append(SchemaConstants.SEPARATOR_COMMA);
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void b(Activity activity, Placement placement) {
        m7 m7Var;
        IronSourceError ironSourceError;
        String a10;
        IronLog.INTERNAL.verbose(b("state = " + this.f26287p));
        synchronized (this.f26295x) {
            this.f26280i = placement;
            this.f26290s.f24066j.a(activity, n());
            n7.f fVar = this.f26287p;
            n7.f fVar2 = n7.f.SHOWING;
            m7Var = null;
            if (fVar == fVar2) {
                ironSourceError = new IronSourceError(a2.g(this.f26286o.b()), "can't show ad while an ad is already showing");
            } else if (fVar != n7.f.READY_TO_SHOW) {
                ironSourceError = new IronSourceError(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "show called while no ads are available");
            } else if (placement == null) {
                ironSourceError = new IronSourceError(a2.b(this.f26286o.b()), "empty default placement");
            } else if (this.E.b(ContextProvider.getInstance().getApplicationContext(), placement, this.f26286o.b())) {
                ironSourceError = new IronSourceError(a2.f(this.f26286o.b()), "placement " + placement.getPlacementName() + " is capped");
            } else {
                ironSourceError = null;
            }
            if (ironSourceError != null) {
                IronLog.API.error(b(ironSourceError.getErrorMessage()));
                a10 = "";
            } else {
                List b10 = this.f26272a.b();
                jw jwVar = new jw(this.f26286o);
                m7Var = (m7) jwVar.c(b10);
                a((l7<Smash, Listener>) m7Var, (List<l7<Smash, Listener>>) jwVar.b(b10));
                if (m7Var != null) {
                    a(fVar2);
                    i(m7Var);
                } else {
                    ironSourceError = ErrorBuilder.buildNoAdsToShowError(this.f26286o.b().toString());
                    a10 = a(b10);
                }
            }
            a(ironSourceError, a10);
        }
        if (m7Var != null) {
            a(activity, m7Var, this.f26280i);
        }
    }

    @Override // com.ironsource.j2
    public void c(m7<?> m7Var) {
        IronLog.INTERNAL.verbose(b(m7Var.k()));
        this.f26291t.a();
    }

    @Override // com.ironsource.j2
    public String d() {
        StringBuilder sb2 = new StringBuilder();
        if (this.f26287p == n7.f.READY_TO_SHOW) {
            for (m7 m7Var : this.f26272a.b()) {
                if (m7Var.y()) {
                    sb2.append(m7Var.c());
                    sb2.append(AuthenticationConstants.Broker.CHALLENGE_REQUEST_CERT_AUTH_DELIMETER);
                }
            }
        }
        return sb2.toString();
    }

    @Override // com.ironsource.n7
    public boolean u() {
        if (!x()) {
            return false;
        }
        if (this.f26281j && !IronSourceUtils.isNetworkConnected(ContextProvider.getInstance().getApplicationContext())) {
            return false;
        }
        for (m7 m7Var : this.f26272a.b()) {
            if (m7Var.B()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.ironsource.n7
    protected boolean v() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l7(yf yfVar, xf xfVar, u0 u0Var, rk rkVar, IronSourceSegment ironSourceSegment) {
        super(yfVar, xfVar, u0Var, rkVar, ironSourceSegment);
    }

    private void a(Activity activity, m7<?> m7Var, Placement placement) {
        if (this.f26286o.h().e()) {
            this.f26289r.a();
        }
        m7Var.a(activity, placement);
    }

    @Override // com.ironsource.j2
    public void b(m7<?> m7Var) {
        IronLog.INTERNAL.verbose(b(m7Var.k()));
        this.f26291t.g(m7Var.f());
    }

    @Override // com.ironsource.j2
    public void d(m7<?> m7Var) {
        IronLog.INTERNAL.verbose(b(m7Var.k()));
        this.f26291t.b();
    }

    public void a(Activity activity, Placement placement) {
        if (c()) {
            a(new a(activity, placement));
        } else {
            b(activity, placement);
        }
    }

    @Override // com.ironsource.j2
    public void a(m7<?> m7Var) {
        IronLog.INTERNAL.verbose(b(m7Var.k()));
        if (this.f26287p == n7.f.SHOWING) {
            a(n7.f.READY_TO_LOAD);
        }
        this.f26288q.f();
        this.f26291t.a(m7Var.f());
    }

    private void a(Smash smash, List<Smash> list) {
        for (Smash smash2 : list) {
            if (smash != null && smash2 == smash) {
                smash.b(true);
                return;
            }
            smash2.b(false);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose(b(smash2.k() + " - not ready to show"));
        }
    }

    @Override // com.ironsource.j2
    public void a(IronSourceError ironSourceError, m7<?> m7Var) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(b(m7Var.k() + " - error = " + ironSourceError));
        this.f26273b.put(m7Var.c(), h.a.ISAuctionPerformanceFailedToShow);
        a(n7.f.READY_TO_LOAD);
        a(ironSourceError, m7Var, "");
    }

    private void a(IronSourceError ironSourceError, m7<?> m7Var, String str) {
        this.f26290s.f24066j.a(n(), ironSourceError.getErrorCode(), ironSourceError.getErrorMessage(), str);
        this.f26288q.g();
        this.f26291t.a(ironSourceError, m7Var != null ? m7Var.f() : null);
        if (this.f26286o.h().e()) {
            b(false);
        }
    }

    private void a(IronSourceError ironSourceError, String str) {
        a(ironSourceError, (m7<?>) null, str);
    }
}
