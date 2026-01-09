package com.bytedance.adsdk.ugeno.core.Ry;

import android.util.Log;
import com.bytedance.adsdk.ugeno.LbE.tU;
import com.bytedance.adsdk.ugeno.core.AC;
import com.bytedance.adsdk.ugeno.core.BOt;
import com.bytedance.adsdk.ugeno.tU.zJ;
import com.bytedance.sdk.component.uchain.action.EventChainAction;
import com.bytedance.sdk.component.uchain.listener.ICustomRouter;
import com.bytedance.sdk.component.uchain.listener.IEventChainLifeCycleListener;
import com.vungle.ads.internal.e;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Ry implements AC {
    private JSONObject LbE;
    private volatile C0181Ry QlQ;
    private AC Ry;
    private String tU;
    private boolean zJ = true;
    private boolean KN = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.adsdk.ugeno.core.Ry.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0181Ry implements ICustomRouter {
        private AC.tU LbE;
        AC.Ry Ry;
        private BOt zJ;

        C0181Ry() {
        }

        public void Ry(BOt bOt) {
            this.zJ = bOt;
        }

        public void Ry(AC.tU tUVar) {
            this.LbE = tUVar;
        }

        public void Ry(AC.Ry ry) {
            this.Ry = ry;
        }
    }

    public Ry(AC ac2) {
        this.Ry = ac2;
    }

    private void zJ(BOt bOt, AC.tU tUVar, AC.Ry ry) {
        if (this.QlQ == null) {
            this.QlQ = tU();
        }
        this.QlQ.Ry(bOt);
        this.QlQ.Ry(tUVar);
        this.QlQ.Ry(ry);
        JSONObject zJ = bOt.zJ();
        if (zJ == null) {
            return;
        }
        new EventChainAction.Builder(zJ.optString("type")).setChainData(this.LbE).setEventChainLifeCycleListener(new IEventChainLifeCycleListener() { // from class: com.bytedance.adsdk.ugeno.core.Ry.Ry.1
        }).build().run();
    }

    public void Ry(JSONObject jSONObject) {
        this.LbE = jSONObject;
    }

    public void tU(boolean z10) {
        this.KN = z10;
    }

    private void tU(BOt bOt, AC.tU tUVar, AC.Ry ry) {
        AC ac2 = this.Ry;
        if (ac2 == null) {
            return;
        }
        ac2.Ry(bOt, tUVar, ry);
    }

    public void Ry(String str) {
        this.tU = str;
    }

    public void Ry(boolean z10) {
        this.zJ = z10;
    }

    private C0181Ry tU() {
        if (this.QlQ != null) {
            return this.QlQ;
        }
        synchronized (C0181Ry.class) {
            if (this.QlQ != null) {
                return this.QlQ;
            }
            this.QlQ = new C0181Ry();
            return this.QlQ;
        }
    }

    public boolean Ry() {
        String str;
        return this.zJ && (str = this.tU) != null && e.AD_VISIBILITY_VISIBLE_LATER.compareTo(str) <= 0 && this.LbE != null;
    }

    @Override // com.bytedance.adsdk.ugeno.core.AC
    public void Ry(BOt bOt, AC.tU tUVar, AC.Ry ry) {
        if (Ry()) {
            zJ(bOt, tUVar, ry);
        } else {
            tU(bOt, tUVar, ry);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.AC
    public void Ry(zJ zJVar, String str, tU.Ry ry) {
        AC ac2 = this.Ry;
        if (ac2 == null) {
            return;
        }
        ac2.Ry(zJVar, str, ry);
        Log.d("UGenEvent", "onUGenEvent: ");
    }
}
