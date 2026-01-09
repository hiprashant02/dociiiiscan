package com.bytedance.sdk.component.QlQ.zJ;

import android.content.Context;
import com.bytedance.sdk.component.QlQ.AC;
import com.bytedance.sdk.component.QlQ.ACI;
import com.bytedance.sdk.component.QlQ.FtF;
import com.bytedance.sdk.component.QlQ.eJ;
import com.bytedance.sdk.component.QlQ.vv;
import com.bytedance.sdk.component.QlQ.yN;
import java.util.concurrent.ExecutorService;
/* loaded from: classes.dex */
public class QlQ implements yN {
    private FtF ISU;
    private com.bytedance.sdk.component.QlQ.zJ KN;
    private ACI LbE;
    private eJ QM;
    private vv QlQ;
    private AC Ry;
    private com.bytedance.sdk.component.QlQ.tU jC;
    private ExecutorService tU;
    private com.bytedance.sdk.component.QlQ.LbE zJ;

    /* loaded from: classes.dex */
    public static class Ry {
        private FtF ISU;
        private com.bytedance.sdk.component.QlQ.zJ KN;
        private ACI LbE;
        private eJ QM;
        private vv QlQ;
        private AC Ry;
        private com.bytedance.sdk.component.QlQ.tU jC;
        private ExecutorService tU;
        private com.bytedance.sdk.component.QlQ.LbE zJ;

        public Ry Ry(com.bytedance.sdk.component.QlQ.tU tUVar) {
            this.jC = tUVar;
            return this;
        }

        public Ry Ry(eJ eJVar) {
            this.QM = eJVar;
            return this;
        }

        public Ry Ry(com.bytedance.sdk.component.QlQ.LbE lbE) {
            this.zJ = lbE;
            return this;
        }

        public QlQ Ry() {
            return new QlQ(this);
        }
    }

    @Override // com.bytedance.sdk.component.QlQ.yN
    public com.bytedance.sdk.component.QlQ.zJ ISU() {
        return this.KN;
    }

    @Override // com.bytedance.sdk.component.QlQ.yN
    public vv KN() {
        return this.QlQ;
    }

    @Override // com.bytedance.sdk.component.QlQ.yN
    public com.bytedance.sdk.component.QlQ.LbE LbE() {
        return this.zJ;
    }

    @Override // com.bytedance.sdk.component.QlQ.yN
    public com.bytedance.sdk.component.QlQ.tU QM() {
        return this.jC;
    }

    @Override // com.bytedance.sdk.component.QlQ.yN
    public ACI QlQ() {
        return this.LbE;
    }

    @Override // com.bytedance.sdk.component.QlQ.yN
    public AC Ry() {
        return this.Ry;
    }

    @Override // com.bytedance.sdk.component.QlQ.yN
    public FtF jC() {
        return this.ISU;
    }

    @Override // com.bytedance.sdk.component.QlQ.yN
    public ExecutorService tU() {
        return this.tU;
    }

    @Override // com.bytedance.sdk.component.QlQ.yN
    public eJ zJ() {
        return this.QM;
    }

    private QlQ(Ry ry) {
        this.Ry = ry.Ry;
        this.tU = ry.tU;
        this.zJ = ry.zJ;
        this.LbE = ry.LbE;
        this.QlQ = ry.QlQ;
        this.KN = ry.KN;
        this.jC = ry.jC;
        this.ISU = ry.ISU;
        this.QM = ry.QM;
    }

    public static QlQ Ry(Context context) {
        return new Ry().Ry();
    }
}
