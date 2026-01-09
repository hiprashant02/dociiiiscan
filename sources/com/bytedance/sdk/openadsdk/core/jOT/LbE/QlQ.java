package com.bytedance.sdk.openadsdk.core.jOT.LbE;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.LbE.tU;
import com.bytedance.adsdk.ugeno.core.AC;
import com.bytedance.adsdk.ugeno.core.jC;
import com.bytedance.adsdk.ugeno.core.yN;
import com.bytedance.sdk.component.adexpress.LbE.ISU;
import com.bytedance.sdk.openadsdk.core.jOT.tU.KN;
import com.bytedance.sdk.openadsdk.core.model.fzd;
import com.bytedance.sdk.openadsdk.core.model.utO;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class QlQ extends zJ {
    private com.bytedance.adsdk.ugeno.tU.zJ Gn;
    private com.bytedance.adsdk.ugeno.tU.zJ qv;
    private boolean utO;

    public QlQ(Context context, vv vvVar, boolean z10, Ry ry, ViewGroup viewGroup) {
        super(context, vvVar, z10, ry, viewGroup);
        this.utO = false;
    }

    private void QM() {
        jC jCVar = new jC();
        HashMap hashMap = new HashMap();
        hashMap.put("image_info", this.KN.jOT());
        hashMap.put("cache_dir", this.KN.fzd());
        jCVar.Ry(hashMap);
        jCVar.Ry(this.tU);
        jCVar.Ry(this.LbE);
        jCVar.tU(this.pIU);
        this.Ry.Ry("ad", jCVar);
    }

    private void jC() {
        com.bytedance.adsdk.ugeno.tU.zJ zJVar = this.qv;
        if (zJVar != null) {
            zJVar.zJ(8);
        }
        com.bytedance.adsdk.ugeno.tU.zJ zJVar2 = this.Gn;
        if (zJVar2 != null) {
            zJVar2.zJ(8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jOT.LbE.zJ
    protected com.bytedance.adsdk.ugeno.tU.zJ ISU() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jOT.LbE.zJ
    protected com.bytedance.adsdk.ugeno.tU.zJ KN() {
        com.bytedance.adsdk.ugeno.tU.zJ<View> zJVar = this.zJ;
        if (zJVar == null) {
            return null;
        }
        return zJVar.LbE("VideoV3");
    }

    @Override // com.bytedance.sdk.openadsdk.core.jOT.LbE.zJ
    protected int LbE() {
        QM();
        this.Ry.Ry((AC) this);
        this.Ry.Ry((yN) this);
        utO cD = this.QlQ.cD();
        try {
            if (cD != null) {
                this.zJ = this.Ry.Ry(this.LbE, this.pIU, cD.QlQ());
            } else {
                this.zJ = this.Ry.Ry(this.LbE, this.pIU, null);
            }
            if (this.zJ != null) {
                if (TextUtils.equals(this.eJ, "rewarded_video")) {
                    this.qv = this.zJ.LbE("RVCountdown");
                    this.Gn = this.zJ.LbE("RVSkipView");
                } else {
                    this.qv = this.zJ.LbE("FVCountdown");
                    this.Gn = this.zJ.LbE("FVSkipView");
                }
                jC();
            }
            this.KN.iy().tU();
            this.KN.iy().zJ();
            return 0;
        } catch (NoClassDefFoundError | UnsatisfiedLinkError unused) {
            return 139;
        } catch (Throwable unused2) {
            return Sdk$SDKError.Reason.CONFIG_REFRESH_FAILED_VALUE;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jOT.LbE.zJ
    protected JSONObject Ry() {
        JSONObject zJ = this.KN.zJ();
        if (zJ != null) {
            return zJ.optJSONObject("xTemplate");
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jOT.LbE.zJ, com.bytedance.sdk.component.adexpress.dynamic.LbE
    public void setTime(CharSequence charSequence, int i10, int i11, boolean z10) {
        if (this.zJ == null) {
            return;
        }
        boolean z11 = true;
        if (i10 != 1) {
            z11 = false;
        }
        Ry(charSequence, z11, i11, z10);
        tU(charSequence, z11, i11, z10);
    }

    @Override // com.bytedance.sdk.openadsdk.core.jOT.LbE.zJ
    protected JSONObject tU() {
        return this.KN.zJ();
    }

    private void tU(CharSequence charSequence, boolean z10, int i10, boolean z11) {
        com.bytedance.adsdk.ugeno.tU.zJ zJVar = this.Gn;
        if (zJVar != null && (zJVar instanceof KN)) {
            int i11 = 0;
            if (!z10 && !z11) {
                i11 = 8;
            }
            zJVar.zJ(i11);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.jOT.LbE.zJ, com.bytedance.adsdk.ugeno.core.AC
    public void Ry(com.bytedance.adsdk.ugeno.tU.zJ zJVar, String str, tU.Ry ry) {
        if (this.jC == null || ry == null) {
            return;
        }
        String tU = ry.tU();
        tU.hashCode();
        int i10 = 6;
        boolean z10 = true;
        char c10 = 65535;
        switch (tU.hashCode()) {
            case -511324706:
                if (tU.equals("openPrivacy")) {
                    c10 = 0;
                    break;
                }
                break;
            case -55818203:
                if (tU.equals("pauseVideo")) {
                    c10 = 1;
                    break;
                }
                break;
            case 3532159:
                if (tU.equals("skip")) {
                    c10 = 2;
                    break;
                }
                break;
            case 804386914:
                if (tU.equals("videoControl")) {
                    c10 = 3;
                    break;
                }
                break;
            case 951590323:
                if (tU.equals("convert")) {
                    c10 = 4;
                    break;
                }
                break;
            case 1151744482:
                if (tU.equals("muteVideo")) {
                    c10 = 5;
                    break;
                }
                break;
            case 1671642405:
                if (tU.equals("dislike")) {
                    c10 = 6;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                i10 = 7;
                break;
            case 1:
            case 3:
                i10 = 4;
                break;
            case 2:
                break;
            case 4:
                i10 = 2;
                break;
            case 5:
                i10 = 5;
                break;
            case 6:
                i10 = 3;
                break;
            default:
                i10 = 0;
                break;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        WeakReference<View> weakReference = this.f10877ri;
        if (weakReference != null) {
            int[] Ry = uV.Ry(weakReference.get());
            if (Ry != null) {
                iArr = Ry;
            }
            int[] zJ = uV.zJ(this.f10877ri.get());
            if (zJ != null) {
                iArr2 = zJ;
            }
        }
        fzd.Ry Ry2 = new fzd.Ry().LbE(this.AC).zJ(this.yN).tU(this.fzd).Ry(this.f10874kj).tU(this.pjf).Ry(this.FtF).zJ(iArr[0]).LbE(iArr[1]).QlQ(iArr2[0]).KN(iArr2[1]).Ry(this.f10875kp);
        if (str.equals("tap") && !this.ACI) {
            z10 = false;
        }
        this.jC.Ry(zJVar.QM(), i10, Ry2.Ry(z10).Ry(zJVar.kV()).tU(false).Ry());
    }

    @Override // com.bytedance.sdk.openadsdk.core.jOT.LbE.zJ, com.bytedance.sdk.component.adexpress.dynamic.LbE
    public void setSoundMute(boolean z10) {
    }

    private void Ry(CharSequence charSequence, boolean z10, int i10, boolean z11) {
        int i11;
        com.bytedance.adsdk.ugeno.tU.zJ zJVar = this.qv;
        if (zJVar != null && (zJVar instanceof com.bytedance.sdk.openadsdk.core.jOT.tU.tU)) {
            try {
                i11 = Integer.parseInt((String) charSequence);
            } catch (Exception unused) {
                com.bytedance.sdk.component.utils.AC.Ry("UGenRender", "parse duration exception", charSequence);
                i11 = 0;
            }
            if (!z11 && i11 > 0 && !this.utO) {
                this.qv.zJ(0);
                if (!z10 && this.KN.Ry() && ISU.tU(this.KN.LbE())) {
                    ((com.bytedance.sdk.openadsdk.core.jOT.tU.tU) this.qv).ISU(String.valueOf(i10));
                    return;
                } else if (!"open_ad".equals(this.KN.LbE()) && this.KN.Ry()) {
                    this.utO = true;
                    this.qv.zJ(8);
                    return;
                } else {
                    ((com.bytedance.sdk.openadsdk.core.jOT.tU.tU) this.qv).ISU(String.valueOf(charSequence));
                    return;
                }
            }
            this.qv.zJ(8);
        }
    }
}
