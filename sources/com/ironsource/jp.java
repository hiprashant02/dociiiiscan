package com.ironsource;

import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
/* loaded from: classes4.dex */
public final class jp extends s7 {
    public static final jp P;

    /* loaded from: classes4.dex */
    public static final class a {
        public final void a() {
            new bk().b(ContextProvider.getInstance().getApplicationContext());
            jp.P.a(new zb(IronSourceConstants.INIT_DEFERRED_DATA, new oi().a()));
        }
    }

    static {
        jp jpVar = new jp();
        P = jpVar;
        jpVar.H = "outcome";
        jpVar.G = 0;
        jpVar.I = IronSourceConstants.PIXEL_EVENT_TYPE;
        jpVar.e();
    }

    private jp() {
    }

    @Override // com.ironsource.s7
    protected int c(zb zbVar) {
        return 1;
    }

    @Override // com.ironsource.s7
    protected void d() {
    }

    @Override // com.ironsource.s7
    protected String e(int i10) {
        return "";
    }

    @Override // com.ironsource.s7
    protected boolean g(zb zbVar) {
        return false;
    }

    @Override // com.ironsource.s7
    protected boolean h(zb zbVar) {
        return false;
    }

    @Override // com.ironsource.s7
    protected boolean j(zb zbVar) {
        return false;
    }

    @Override // com.ironsource.s7
    protected boolean d(zb zbVar) {
        return true;
    }

    @Override // com.ironsource.s7
    protected void a(ArrayList<zb> arrayList) {
    }

    @Override // com.ironsource.s7
    protected void f(zb zbVar) {
    }
}
