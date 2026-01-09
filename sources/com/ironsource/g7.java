package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.o2;
/* loaded from: classes4.dex */
class g7 extends q2 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public g7(o2 o2Var, gm gmVar) {
        super(o2Var, gmVar);
    }

    private boolean n() {
        if (b().b() > 0) {
            return true;
        }
        return false;
    }

    private boolean p() {
        if (b().d() >= 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void l() {
        if (o()) {
            IronLog.INTERNAL.verbose();
            i();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void m() {
        if (o()) {
            IronLog.INTERNAL.verbose();
            i();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean o() {
        if (b().a() == o2.a.MANUAL_WITH_LOAD_ON_SHOW) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q() {
        if (o() && d()) {
            IronLog.INTERNAL.verbose();
            a(b().c());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void r() {
        if (!n()) {
            IronLog.INTERNAL.verbose("banner reload interval is disabled");
        } else if (o() && p()) {
            IronLog.INTERNAL.verbose();
            a(b().d());
        }
    }
}
