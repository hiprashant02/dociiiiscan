package com.bytedance.sdk.component.adexpress.Ry.tU;

import android.text.TextUtils;
import com.bytedance.sdk.component.adexpress.Ry.zJ.Ry;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.component.utils.FtF;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.ironsource.b9;
import java.io.File;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
/* loaded from: classes.dex */
public class QlQ extends zJ {
    private static File Ry;
    private static volatile QlQ tU;
    private AtomicBoolean zJ = new AtomicBoolean(true);
    private AtomicBoolean LbE = new AtomicBoolean(false);
    private boolean QlQ = false;
    private AtomicBoolean KN = new AtomicBoolean(false);
    private AtomicInteger ISU = new AtomicInteger(0);
    private AtomicLong jC = new AtomicLong();

    private QlQ() {
        BOt();
    }

    private void BOt() {
        com.bytedance.sdk.component.adexpress.LbE.LbE.tU(new com.bytedance.sdk.component.jC.jC(b9.a.f23505f) { // from class: com.bytedance.sdk.component.adexpress.Ry.tU.QlQ.1
            @Override // java.lang.Runnable
            public void run() {
                jC.Ry();
                QlQ.this.zJ.set(false);
                QlQ.this.LbE();
                QlQ.this.ISU();
                if (com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ() != null && FtF.Ry(com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ().tU())) {
                    com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ().zJ().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.Ry.tU.QlQ.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ() != null) {
                                com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ().LbE();
                            }
                        }
                    });
                }
            }
        }, 10);
    }

    public static File jC() {
        if (Ry == null) {
            try {
                File file = new File(new File(LbE.Ry(), "tt_tmpl_pkg"), "template");
                file.mkdirs();
                Ry = file;
            } catch (Throwable th2) {
                AC.Ry("TemplateManager", "getTemplateDir error", th2);
            }
        }
        return Ry;
    }

    private void jOT() {
        if (this.ISU.getAndSet(0) > 0 && System.currentTimeMillis() - this.jC.get() > TTAdConstant.AD_MAX_EVENT_TIME) {
            ISU();
        }
    }

    public static QlQ tU() {
        if (tU == null) {
            synchronized (QlQ.class) {
                if (tU == null) {
                    tU = new QlQ();
                }
            }
        }
        return tU;
    }

    public void ISU() {
        Ry(false);
    }

    public com.bytedance.sdk.component.adexpress.Ry.zJ.Ry KN() {
        return jC.tU();
    }

    public void LbE() {
        com.bytedance.sdk.component.adexpress.Ry.zJ.Ry tU2 = jC.tU();
        if (tU2 != null && tU2.ISU()) {
            boolean Ry2 = Ry(tU2);
            if (!Ry2) {
                jC.LbE();
            }
            this.QlQ = Ry2;
        }
    }

    public void QM() {
        this.KN.set(true);
        this.QlQ = false;
        this.LbE.set(false);
    }

    public boolean QlQ() {
        return this.QlQ;
    }

    public void zJ() {
        BOt();
    }

    public boolean Ry(com.bytedance.sdk.component.adexpress.Ry.zJ.Ry ry) {
        if (ry == null) {
            return false;
        }
        return Ry(ry.Ry()) || Ry(ry.QlQ()) || Ry(ry.KN());
    }

    @Override // com.bytedance.sdk.component.adexpress.Ry.tU.zJ
    public File Ry() {
        return jC();
    }

    public void Ry(boolean z10) {
        List<Ry.C0204Ry> list;
        boolean z11;
        if (this.zJ.get()) {
            return;
        }
        try {
            if (this.LbE.get()) {
                if (z10) {
                    this.ISU.getAndIncrement();
                    return;
                }
                return;
            }
            boolean z12 = true;
            this.LbE.set(true);
            com.bytedance.sdk.component.adexpress.Ry.zJ.Ry QlQ = com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ().QlQ();
            com.bytedance.sdk.component.adexpress.Ry.zJ.Ry tU2 = jC.tU();
            if (QlQ != null && QlQ.ISU()) {
                if (!jC.tU(QlQ)) {
                    this.LbE.set(false);
                    this.jC.set(System.currentTimeMillis());
                    return;
                }
                if (com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ() != null) {
                    com.bytedance.sdk.component.adexpress.Ry.Ry.Ry.Ry().zJ().zJ().post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.Ry.tU.QlQ.2
                        @Override // java.lang.Runnable
                        public void run() {
                            com.bytedance.sdk.component.adexpress.QlQ.QlQ.Ry().tU();
                        }
                    });
                }
                jC.Ry(QlQ);
                boolean Ry2 = (QlQ.QlQ() == null || TextUtils.isEmpty(QlQ.QlQ().Ry())) ? false : Ry(QlQ.QlQ().Ry());
                if (QlQ.Ry().size() != 0) {
                    list = Ry(QlQ, tU2);
                    z11 = list != null;
                } else {
                    list = null;
                    z11 = Ry2;
                }
                if (!Ry2) {
                    List<Ry.C0204Ry> tU3 = tU(QlQ, tU2);
                    if (list == null || tU3 == null) {
                        list = tU3;
                    } else {
                        list.addAll(tU3);
                    }
                    if (tU3 == null) {
                        z12 = false;
                    }
                    if (tU3 == null) {
                        this.LbE.set(false);
                    }
                    z11 = z12;
                }
                if (z11 && Ry(QlQ)) {
                    jC.Ry(QlQ);
                    jC.zJ();
                    tU(list);
                }
                LbE();
                this.LbE.set(false);
                this.jC.set(System.currentTimeMillis());
                jOT();
                return;
            }
            this.LbE.set(false);
            Ry(109);
        } catch (Throwable unused) {
        }
    }

    public void tU(boolean z10) {
        this.KN.set(z10);
    }
}
