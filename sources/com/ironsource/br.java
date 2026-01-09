package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
/* loaded from: classes4.dex */
public class br extends s7 {
    private static br R;
    private String P;
    private final bi Q = nm.S().k();

    private br() {
        this.H = "outcome";
        this.G = 3;
        this.I = IronSourceConstants.REWARDED_VIDEO_EVENT_TYPE;
        this.P = "";
    }

    public static synchronized br i() {
        br brVar;
        synchronized (br.class) {
            if (R == null) {
                br brVar2 = new br();
                R = brVar2;
                brVar2.e();
            }
            brVar = R;
        }
        return brVar;
    }

    @Override // com.ironsource.s7
    protected int c(zb zbVar) {
        return this.Q.a(IronSource.AD_UNIT.REWARDED_VIDEO);
    }

    @Override // com.ironsource.s7
    protected void d() {
        this.J.add(1000);
        this.J.add(1001);
        this.J.add(1002);
        this.J.add(1003);
        this.J.add(1200);
        this.J.add(Integer.valueOf((int) IronSourceConstants.RV_INSTANCE_SHOW_CHANCE));
        this.J.add(1210);
        this.J.add(1211);
        this.J.add(Integer.valueOf((int) IronSourceConstants.RV_INSTANCE_LOAD_FAILED_REASON));
        this.J.add(1213);
        this.J.add(Integer.valueOf((int) IronSourceConstants.RV_MEDIATION_LOAD_ERROR));
    }

    @Override // com.ironsource.s7
    protected String e(int i10) {
        if (i10 != 15 && (i10 < 300 || i10 >= 400)) {
            return "";
        }
        return this.P;
    }

    @Override // com.ironsource.s7
    protected void f(zb zbVar) {
        if (zbVar.c() == 15 || (zbVar.c() >= 300 && zbVar.c() < 400)) {
            this.P = zbVar.b().optString("placement");
        }
    }

    @Override // com.ironsource.s7
    protected boolean j(zb zbVar) {
        return false;
    }

    @Override // com.ironsource.s7
    protected boolean d(zb zbVar) {
        int c10 = zbVar.c();
        return c10 == 14 || c10 == 514 || c10 == 515 || c10 == 516 || c10 == 1003 || c10 == 1005 || c10 == 1203 || c10 == 1010 || c10 == 1301 || c10 == 1302;
    }
}
