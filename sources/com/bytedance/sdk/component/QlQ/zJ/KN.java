package com.bytedance.sdk.component.QlQ.zJ;

import android.content.Context;
import android.graphics.Bitmap;
import android.widget.ImageView;
import com.bytedance.sdk.component.QlQ.AC;
import com.bytedance.sdk.component.QlQ.ACI;
import com.bytedance.sdk.component.QlQ.FtF;
import com.bytedance.sdk.component.QlQ.eJ;
import com.bytedance.sdk.component.QlQ.vv;
import com.bytedance.sdk.component.QlQ.yN;
import java.io.File;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
/* loaded from: classes.dex */
public class KN {
    private AC ISU;
    private com.bytedance.sdk.component.QlQ.LbE KN;
    private FtF QM;
    private ExecutorService jC;
    private final yN tU;
    private Map<String, List<zJ>> Ry = new ConcurrentHashMap();
    private Map<String, ACI> zJ = new HashMap();
    private Map<String, vv> LbE = new HashMap();
    private Map<String, com.bytedance.sdk.component.QlQ.zJ> QlQ = new HashMap();

    public KN(Context context, yN yNVar) {
        this.tU = (yN) jC.Ry(yNVar);
        com.bytedance.sdk.component.QlQ.zJ.Ry.Ry.Ry(context, yNVar.QM());
    }

    private FtF AC() {
        FtF jC = this.tU.jC();
        if (jC == null) {
            return new ISU();
        }
        return jC;
    }

    private AC BOt() {
        AC Ry = this.tU.Ry();
        if (Ry != null) {
            return Ry;
        }
        return com.bytedance.sdk.component.QlQ.Ry.tU.Ry();
    }

    private com.bytedance.sdk.component.QlQ.zJ KN(com.bytedance.sdk.component.QlQ.tU tUVar) {
        com.bytedance.sdk.component.QlQ.zJ ISU = this.tU.ISU();
        return ISU != null ? ISU : new com.bytedance.sdk.component.QlQ.zJ.Ry.Ry.tU(tUVar.QlQ(), tUVar.Ry(), KN());
    }

    private ACI LbE(com.bytedance.sdk.component.QlQ.tU tUVar) {
        ACI QlQ = this.tU.QlQ();
        if (QlQ != null) {
            return com.bytedance.sdk.component.QlQ.zJ.Ry.tU.Ry.Ry(QlQ);
        }
        return com.bytedance.sdk.component.QlQ.zJ.Ry.tU.Ry.Ry(tUVar.tU());
    }

    private com.bytedance.sdk.component.QlQ.LbE QM() {
        com.bytedance.sdk.component.QlQ.LbE LbE = this.tU.LbE();
        if (LbE == null) {
            return com.bytedance.sdk.component.QlQ.tU.tU.Ry();
        }
        return LbE;
    }

    private vv QlQ(com.bytedance.sdk.component.QlQ.tU tUVar) {
        vv KN = this.tU.KN();
        return KN != null ? KN : com.bytedance.sdk.component.QlQ.zJ.Ry.tU.QlQ.Ry(tUVar.tU());
    }

    private ExecutorService jOT() {
        ExecutorService tU = this.tU.tU();
        if (tU != null) {
            return tU;
        }
        return com.bytedance.sdk.component.QlQ.Ry.zJ.Ry();
    }

    public Map<String, List<zJ>> ISU() {
        return this.Ry;
    }

    public Collection<ACI> Ry() {
        return this.zJ.values();
    }

    public FtF jC() {
        if (this.QM == null) {
            this.QM = AC();
        }
        return this.QM;
    }

    public Collection<vv> tU() {
        return this.LbE.values();
    }

    public Collection<com.bytedance.sdk.component.QlQ.zJ> zJ() {
        return this.QlQ.values();
    }

    public ACI Ry(com.bytedance.sdk.component.QlQ.tU tUVar) {
        if (tUVar == null) {
            tUVar = com.bytedance.sdk.component.QlQ.zJ.Ry.Ry.ISU();
        }
        String file = tUVar.QlQ().toString();
        ACI aci = this.zJ.get(file);
        if (aci == null) {
            ACI LbE = LbE(tUVar);
            this.zJ.put(file, LbE);
            return LbE;
        }
        return aci;
    }

    public vv tU(com.bytedance.sdk.component.QlQ.tU tUVar) {
        if (tUVar == null) {
            tUVar = com.bytedance.sdk.component.QlQ.zJ.Ry.Ry.ISU();
        }
        String file = tUVar.QlQ().toString();
        vv vvVar = this.LbE.get(file);
        if (vvVar == null) {
            vv QlQ = QlQ(tUVar);
            this.LbE.put(file, QlQ);
            return QlQ;
        }
        return vvVar;
    }

    public com.bytedance.sdk.component.QlQ.zJ zJ(com.bytedance.sdk.component.QlQ.tU tUVar) {
        if (tUVar == null) {
            tUVar = com.bytedance.sdk.component.QlQ.zJ.Ry.Ry.ISU();
        }
        String file = tUVar.QlQ().toString();
        com.bytedance.sdk.component.QlQ.zJ zJVar = this.QlQ.get(file);
        if (zJVar == null) {
            com.bytedance.sdk.component.QlQ.zJ KN = KN(tUVar);
            this.QlQ.put(file, KN);
            return KN;
        }
        return zJVar;
    }

    public ExecutorService KN() {
        ExecutorService Ry;
        eJ zJ = this.tU.zJ();
        if (zJ == null || (Ry = zJ.Ry()) == null) {
            if (this.jC == null) {
                this.jC = jOT();
            }
            return this.jC;
        }
        return Ry;
    }

    public AC QlQ() {
        if (this.ISU == null) {
            this.ISU = BOt();
        }
        return this.ISU;
    }

    public com.bytedance.sdk.component.QlQ.LbE LbE() {
        if (this.KN == null) {
            this.KN = QM();
        }
        return this.KN;
    }

    public com.bytedance.sdk.component.QlQ.zJ Ry(String str) {
        return zJ(com.bytedance.sdk.component.QlQ.zJ.Ry.Ry.Ry(new File(str)));
    }

    public com.bytedance.sdk.component.QlQ.zJ.tU.Ry Ry(zJ zJVar) {
        ImageView.ScaleType LbE = zJVar.LbE();
        if (LbE == null) {
            LbE = com.bytedance.sdk.component.QlQ.zJ.tU.Ry.Ry;
        }
        ImageView.ScaleType scaleType = LbE;
        Bitmap.Config jOT = zJVar.jOT();
        if (jOT == null) {
            jOT = com.bytedance.sdk.component.QlQ.zJ.tU.Ry.tU;
        }
        return new com.bytedance.sdk.component.QlQ.zJ.tU.Ry(zJVar.tU(), zJVar.zJ(), scaleType, jOT, zJVar.ISU(), zJVar.jC());
    }
}
