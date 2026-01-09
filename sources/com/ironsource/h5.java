package com.ironsource;

import com.ironsource.mediationsdk.e;
import java.net.URL;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class h5 extends e.a {
    public h5(s4 s4Var, URL url, JSONObject jSONObject, boolean z10, int i10, long j10, boolean z11, boolean z12, int i11) {
        super(s4Var, url, jSONObject, z10, i10, j10, z11, z12, i11);
    }

    @Override // com.ironsource.mediationsdk.e.a
    protected void a(boolean z10, s4 s4Var, long j10) {
        try {
            if (z10) {
                ((a5) s4Var).a(this.f25665b, this.f25669f + 1, j10, this.f25673j, this.f25672i);
            } else {
                s4Var.a(this.f25666c, this.f25667d, this.f25669f + 1, this.f25670g, j10);
            }
        } catch (Exception e10) {
            o9.d().a(e10);
            s4Var.a(1009, e10.getMessage(), this.f25669f + 1, this.f25670g, j10);
        }
    }
}
