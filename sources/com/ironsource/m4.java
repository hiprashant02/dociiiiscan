package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
/* loaded from: classes4.dex */
public class m4 implements cf {

    /* renamed from: a  reason: collision with root package name */
    private final vf f25279a;

    /* renamed from: b  reason: collision with root package name */
    private n4 f25280b;

    /* loaded from: classes4.dex */
    public static final class a {
        public final n4 a(k4 k4Var, vf featureAvailabilityService) {
            Boolean bool;
            boolean z10;
            kotlin.jvm.internal.r.g(featureAvailabilityService, "featureAvailabilityService");
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("isAndroidxApplicationLifecycleAvailable: " + featureAvailabilityService.a());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("isAndroidxApplicationLifecycleEnabled: ");
            if (k4Var != null) {
                bool = Boolean.valueOf(k4Var.k());
            } else {
                bool = null;
            }
            sb2.append(bool);
            ironLog.verbose(sb2.toString());
            boolean z11 = false;
            if (featureAvailabilityService.a()) {
                br.i().a(new zb(IronSourceConstants.TROUBLESHOOTING_ANDROIDX_PROCESS_LIFECYCLE_OWNER_AVAILABLE, IronSourceUtils.getMediationAdditionalData(false)));
            }
            if (k4Var != null) {
                z10 = k4Var.k();
            } else {
                z10 = false;
            }
            if (z10 && featureAvailabilityService.a()) {
                z11 = true;
            }
            ironLog.verbose("isAndroidxEnabled: " + z11);
            if (z11) {
                return new v3();
            }
            return new kg();
        }
    }

    public m4(vf featureAvailabilityService) {
        kotlin.jvm.internal.r.g(featureAvailabilityService, "featureAvailabilityService");
        this.f25279a = featureAvailabilityService;
    }

    @Override // com.ironsource.cf
    public void a(k4 k4Var) {
        if (this.f25280b == null) {
            this.f25280b = new a().a(k4Var, this.f25279a);
        }
    }

    @Override // com.ironsource.n4
    public void b(ok observer) {
        kotlin.jvm.internal.r.g(observer, "observer");
        n4 n4Var = this.f25280b;
        if (n4Var != null) {
            n4Var.b(observer);
        }
    }

    @Override // com.ironsource.n4
    public void a(ok observer) {
        kotlin.jvm.internal.r.g(observer, "observer");
        n4 n4Var = this.f25280b;
        if (n4Var != null) {
            n4Var.a(observer);
        }
    }
}
