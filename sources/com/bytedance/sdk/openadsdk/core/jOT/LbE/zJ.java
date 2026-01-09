package com.bytedance.sdk.openadsdk.core.jOT.LbE;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.LbE.tU;
import com.bytedance.adsdk.ugeno.core.AC;
import com.bytedance.adsdk.ugeno.core.BOt;
import com.bytedance.adsdk.ugeno.core.QM;
import com.bytedance.adsdk.ugeno.core.yN;
import com.bytedance.sdk.component.adexpress.tU.ISU;
import com.bytedance.sdk.component.adexpress.tU.fzd;
import com.bytedance.sdk.component.adexpress.tU.jC;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.model.fzd;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.settings.pjf;
import com.bytedance.sdk.openadsdk.core.tU.zJ;
import com.bytedance.sdk.openadsdk.core.widget.KN;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class zJ implements AC, yN, com.bytedance.sdk.component.adexpress.dynamic.LbE, com.bytedance.sdk.component.adexpress.tU.LbE<View> {
    private static float VgX = 0.0f;

    /* renamed from: bi  reason: collision with root package name */
    private static float f10873bi = 0.0f;
    private static float gM = 0.0f;
    private static float iy = 0.0f;
    private static long utO = 0;
    protected static int vv = 24;
    protected float AC;
    protected long FtF;
    private final boolean Gn;
    protected FrameLayout ISU;
    protected Ry KN;
    protected JSONObject LbE;
    protected fzd QM;
    protected vv QlQ;
    protected QM Ry;
    protected String eJ;
    protected float fzd;
    protected jC jC;
    protected com.bytedance.adsdk.ugeno.tU.zJ jOT;
    private LbE kV;

    /* renamed from: kj  reason: collision with root package name */
    protected float f10874kj;
    protected JSONObject pIU;
    protected long pjf;

    /* renamed from: qi  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.jC.vv f10876qi;
    private ISU qv;

    /* renamed from: ri  reason: collision with root package name */
    protected WeakReference<View> f10877ri;
    protected Context tU;
    protected float yN;
    protected com.bytedance.adsdk.ugeno.tU.zJ<View> zJ;
    protected boolean ACI = true;

    /* renamed from: kp  reason: collision with root package name */
    public SparseArray<zJ.Ry> f10875kp = new SparseArray<>();
    private String MSB = "";
    private final com.bytedance.sdk.component.jC.jC xD = new com.bytedance.sdk.component.jC.jC("ugen_render_template") { // from class: com.bytedance.sdk.openadsdk.core.jOT.LbE.zJ.1
        @Override // java.lang.Runnable
        public void run() {
            zJ zJVar = zJ.this;
            zJVar.LbE = zJVar.Ry();
            if (zJ.this.f10876qi == null) {
                zJ.this.MSB = "expressView is null";
            } else {
                zJ zJVar2 = zJ.this;
                zJVar2.MSB = zJVar2.f10876qi.getUgenTemplateErrorReason();
            }
            com.bytedance.sdk.openadsdk.core.fzd.zJ().post(zJ.this.uV);
        }
    };
    private final Runnable uV = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jOT.LbE.zJ.2
        @Override // java.lang.Runnable
        public void run() {
            if (zJ.this.qv != null) {
                zJ zJVar = zJ.this;
                zJVar.tU(zJVar.qv);
            }
        }
    };
    private boolean NpP = false;
    protected AtomicBoolean BOt = new AtomicBoolean(false);

    static {
        if (FtF.Ry() != null) {
            vv = FtF.tU();
        }
    }

    public zJ(Context context, vv vvVar, boolean z10, Ry ry, ViewGroup viewGroup) {
        this.tU = context;
        this.Gn = z10;
        this.Ry = new QM(context);
        this.QlQ = vvVar;
        this.KN = ry;
        this.ISU = new FrameLayout(context);
        if (viewGroup instanceof com.bytedance.sdk.openadsdk.core.jC.vv) {
            this.f10876qi = (com.bytedance.sdk.openadsdk.core.jC.vv) viewGroup;
        }
        this.eJ = ry.LbE();
        JSONObject tU = tU();
        this.pIU = tU;
        this.kV = new LbE(this.tU, this.QlQ, this.eJ, tU);
    }

    private void jC() {
        com.bytedance.adsdk.ugeno.tU.zJ<View> zJ;
        if (this.zJ == null) {
            return;
        }
        if (this.QlQ.nDo() && (zJ = this.zJ.zJ("tvskip")) != null) {
            zJ.zJ(8);
        }
        com.bytedance.adsdk.ugeno.tU.zJ<View> zJ2 = this.zJ.zJ("skip");
        if (zJ2 != null && (zJ2 instanceof com.bytedance.adsdk.ugeno.QM.LbE.zJ)) {
            if (!pjf.vIB().fzd(String.valueOf(this.QlQ.UMT())) || this.QlQ.ACI() == 5 || this.QlQ.ACI() == 6 || this.QlQ.him() == 3) {
                ((com.bytedance.adsdk.ugeno.QM.LbE.zJ) zJ2).jC("local://tt_close_btn");
                zJ2.tU();
            }
        }
    }

    protected com.bytedance.adsdk.ugeno.tU.zJ ISU() {
        com.bytedance.adsdk.ugeno.tU.zJ<View> zJVar = this.zJ;
        if (zJVar == null) {
            return null;
        }
        return zJVar.zJ("feedback");
    }

    protected com.bytedance.adsdk.ugeno.tU.zJ KN() {
        com.bytedance.adsdk.ugeno.tU.zJ<View> zJVar = this.zJ;
        if (zJVar == null) {
            return null;
        }
        return zJVar.zJ("video");
    }

    protected int LbE() {
        this.Ry.Ry((AC) this);
        this.Ry.Ry((yN) this);
        com.bytedance.adsdk.ugeno.tU.zJ<View> Ry = this.Ry.Ry(this.LbE);
        this.zJ = Ry;
        LbE lbE = this.kV;
        if (lbE != null && Ry != null) {
            lbE.Ry(Ry);
        }
        this.KN.iy().tU();
        this.KN.iy().zJ();
        this.Ry.tU(this.pIU);
        return 0;
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.LbE
    public View QlQ() {
        return this.ISU;
    }

    @Override // com.bytedance.adsdk.ugeno.core.AC
    public void Ry(com.bytedance.adsdk.ugeno.tU.zJ zJVar, String str, tU.Ry ry) {
    }

    public void setSoundMute(boolean z10) {
        com.bytedance.adsdk.ugeno.tU.zJ<View> zJ;
        com.bytedance.adsdk.ugeno.tU.zJ<View> zJVar = this.zJ;
        if (zJVar != null && (zJ = zJVar.zJ("mute")) != null) {
            if (z10) {
                ((com.bytedance.adsdk.ugeno.QM.LbE.zJ) zJ).jC("local://tt_reward_full_mute");
            } else {
                ((com.bytedance.adsdk.ugeno.QM.LbE.zJ) zJ).jC("local://tt_reward_full_unmute");
            }
            zJ.tU();
        }
    }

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

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(ISU isu) {
        List<String> tU;
        this.KN.iy().Ry();
        if (this.LbE == null) {
            isu.Ry(Sdk$SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, "ugen template is null real reason is " + this.MSB);
        } else if (this.pIU == null) {
            isu.Ry(Sdk$SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, "ugen data is null");
        } else {
            int LbE = LbE();
            if (this.Ry.Ry()) {
                if (this.Ry.tU() == null) {
                    isu.Ry(Sdk$SDKError.Reason.CONFIG_REFRESH_FAILED_VALUE, "unknow widget");
                    return;
                }
                isu.Ry(Sdk$SDKError.Reason.CONFIG_REFRESH_FAILED_VALUE, "unknow widget;" + tU.toString());
            } else if (LbE != 0) {
                isu.Ry(LbE, "ugen render fail");
            } else if (this.zJ != null) {
                tU tUVar = new tU();
                this.QM = tUVar;
                tUVar.Ry(true);
                this.QM.Ry(zJ());
                setSoundMute(this.Gn);
                jC();
                com.bytedance.adsdk.ugeno.tU.zJ KN = KN();
                this.jOT = KN;
                if (KN != null && (KN instanceof com.bytedance.sdk.openadsdk.core.jOT.tU.Ry.tU)) {
                    ((tU) this.QM).Ry((FrameLayout) ((com.bytedance.sdk.openadsdk.core.jOT.tU.Ry.tU) KN).FQj());
                }
                com.bytedance.adsdk.ugeno.tU.zJ ISU = ISU();
                LbE lbE = this.kV;
                if (lbE != null) {
                    lbE.Ry();
                }
                if (ISU != null && ISU.QM() != null) {
                    this.f10877ri = new WeakReference<>(ISU.QM());
                }
                this.ISU.addView(this.zJ.QM(), new FrameLayout.LayoutParams(this.zJ.qi(), this.zJ.MSB()));
                float utO2 = this.KN.utO();
                float VgX2 = this.KN.VgX();
                float zJ = uV.zJ(this.tU, utO2);
                float zJ2 = uV.zJ(this.tU, VgX2);
                if (zJ() != 7) {
                    this.ISU.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                } else if (VgX2 <= 0.0f) {
                    this.ISU.setLayoutParams(new FrameLayout.LayoutParams((int) zJ, -2));
                } else {
                    this.ISU.setLayoutParams(new FrameLayout.LayoutParams((int) zJ, (int) zJ2));
                }
                if (VgX2 > 0.0f && utO2 > 0.0f) {
                    this.QM.Ry(utO2);
                    this.QM.tU(VgX2);
                } else {
                    this.ISU.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                    int LbE2 = uV.LbE(this.tU, this.ISU.getMeasuredWidth());
                    int LbE3 = uV.LbE(this.tU, this.ISU.getMeasuredHeight());
                    this.QM.Ry(LbE2);
                    this.QM.tU(LbE3);
                }
                if (this.BOt.get()) {
                    isu.Ry(Sdk$SDKError.Reason.TPAT_RETRY_FAILED_VALUE, "ugen render timeout");
                } else {
                    isu.Ry(this.ISU, this.QM);
                }
            } else {
                isu.Ry(Sdk$SDKError.Reason.CONFIG_REFRESH_FAILED_VALUE, "ugen render error");
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.LbE
    public int zJ() {
        return this.QlQ.VgX();
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.LbE
    public void Ry(ISU isu) {
        this.qv = isu;
        qi.tU(this.xD);
    }

    protected JSONObject Ry() {
        return this.KN.zJ();
    }

    public void Ry(boolean z10) {
        this.BOt.set(z10);
    }

    public void Ry(jC jCVar) {
        this.jC = jCVar;
    }

    public void Ry(KN kn2) {
        LbE lbE = this.kV;
        if (lbE != null) {
            lbE.Ry(kn2);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.AC
    public void Ry(BOt bOt, AC.tU tUVar, AC.Ry ry) {
        if (bOt == null) {
            return;
        }
        if (bOt.tU() == 1 || bOt.tU() == 4) {
            Ry(bOt);
        }
        if (bOt.tU() == 10) {
            Ry(bOt.zJ());
        }
        if (tUVar == null || bOt.LbE() == null) {
            return;
        }
        tUVar.Ry(bOt.LbE());
    }

    private void Ry(JSONObject jSONObject) {
        com.bytedance.adsdk.ugeno.tU.zJ<View> zJ;
        if (this.zJ == null || jSONObject == null) {
            return;
        }
        String optString = jSONObject.optString("type");
        String optString2 = jSONObject.optString("nodeId");
        if (TextUtils.isEmpty(optString2) || (zJ = this.zJ.zJ(optString2)) == null) {
            return;
        }
        if (TextUtils.equals(optString, "onShow")) {
            zJ.zJ(0);
        } else if (TextUtils.equals(optString, "onDismiss")) {
            zJ.zJ(8);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.LbE
    public void onvideoComplate() {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.LbE
    public void setTimeUpdate(int i10) {
    }

    private void Ry(BOt bOt) {
        JSONObject jSONObject;
        boolean z10;
        int i10;
        String str;
        LbE lbE;
        LbE lbE2;
        LbE lbE3;
        if (this.jC == null) {
            return;
        }
        String optString = bOt.zJ().optString("type");
        if ("swiperLeft".equals(optString) && (lbE3 = this.kV) != null) {
            lbE3.tU();
        } else if ("swiperRight".equals(optString) && (lbE2 = this.kV) != null) {
            lbE2.zJ();
        } else {
            boolean z11 = false;
            if (!"swiperClick".equals(optString) || (lbE = this.kV) == null) {
                jSONObject = null;
                z10 = false;
                i10 = 0;
            } else {
                z10 = lbE.Ry(bOt);
                jSONObject = this.kV.LbE();
                i10 = 2;
            }
            optString.hashCode();
            char c10 = 65535;
            switch (optString.hashCode()) {
                case -314498168:
                    if (optString.equals("privacy")) {
                        c10 = 0;
                        break;
                    }
                    break;
                case -191501435:
                    if (optString.equals("feedback")) {
                        c10 = 1;
                        break;
                    }
                    break;
                case 3363353:
                    if (optString.equals("mute")) {
                        c10 = 2;
                        break;
                    }
                    break;
                case 3532159:
                    if (optString.equals("skip")) {
                        c10 = 3;
                        break;
                    }
                    break;
                case 112202875:
                    if (optString.equals("video")) {
                        c10 = 4;
                        break;
                    }
                    break;
                case 1820422063:
                    if (optString.equals("creative")) {
                        c10 = 5;
                        break;
                    }
                    break;
            }
            switch (c10) {
                case 0:
                    i10 = 7;
                    break;
                case 1:
                    i10 = 3;
                    break;
                case 2:
                    i10 = 5;
                    break;
                case 3:
                    i10 = 6;
                    break;
                case 4:
                    i10 = 4;
                    break;
                case 5:
                    i10 = 2;
                    break;
            }
            com.bytedance.adsdk.ugeno.tU.zJ Ry = bOt.Ry();
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            WeakReference<View> weakReference = this.f10877ri;
            if (weakReference != null) {
                int[] Ry2 = uV.Ry(weakReference.get());
                if (Ry2 != null) {
                    iArr = Ry2;
                }
                int[] zJ = uV.zJ(this.f10877ri.get());
                if (zJ != null) {
                    iArr2 = zJ;
                }
            }
            fzd.Ry Ry3 = new fzd.Ry().LbE(this.AC).zJ(this.yN).tU(this.fzd).Ry(this.f10874kj).tU(this.pjf).Ry(this.FtF).zJ(iArr[0]).LbE(iArr[1]).QlQ(iArr2[0]).KN(iArr2[1]).Ry(this.f10875kp);
            if (bOt.tU() != 1 || this.ACI) {
                z11 = true;
            }
            fzd.Ry Ry4 = Ry3.Ry(z11);
            if (Ry == null) {
                str = "";
            } else {
                str = Ry.kV() + "_" + Ry.gM();
            }
            this.jC.Ry(bOt.Ry().QM(), i10, Ry4.Ry(str).tU(z10).tU(jSONObject).Ry());
        }
    }

    protected JSONObject tU() {
        return this.KN.bi();
    }

    private void tU(CharSequence charSequence, boolean z10, int i10, boolean z11) {
        com.bytedance.adsdk.ugeno.tU.zJ<View> zJ;
        View QM;
        com.bytedance.adsdk.ugeno.tU.zJ<View> zJVar = this.zJ;
        if (zJVar == null || (zJ = zJVar.zJ("skip")) == null || (QM = zJ.QM()) == null) {
            return;
        }
        int i11 = 0;
        if (!z10 && !z11) {
            i11 = 8;
        }
        QM.setVisibility(i11);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0058, code lost:
        if (com.bytedance.sdk.openadsdk.core.jOT.LbE.zJ.gM <= r2) goto L23;
     */
    @Override // com.bytedance.adsdk.ugeno.core.yN
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Ry(com.bytedance.adsdk.ugeno.tU.zJ r12, android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.jOT.LbE.zJ.Ry(com.bytedance.adsdk.ugeno.tU.zJ, android.view.MotionEvent):void");
    }

    private void Ry(CharSequence charSequence, boolean z10, int i10, boolean z11) {
        com.bytedance.adsdk.ugeno.tU.zJ<View> zJ;
        int i11;
        com.bytedance.adsdk.ugeno.tU.zJ<View> zJVar = this.zJ;
        if (zJVar == null || (zJ = zJVar.zJ("countdown")) == null) {
            return;
        }
        View QM = zJ.QM();
        if (QM instanceof TextView) {
            try {
                i11 = Integer.parseInt((String) charSequence);
            } catch (Exception unused) {
                com.bytedance.sdk.component.utils.AC.Ry("UGenRender", "parse duration exception", charSequence);
                i11 = 0;
            }
            if (!z11 && i11 > 0 && !this.NpP) {
                QM.setVisibility(0);
                if (!z10 && this.KN.Ry() && com.bytedance.sdk.component.adexpress.LbE.ISU.tU(this.KN.LbE())) {
                    ((TextView) QM).setText(String.format(com.bytedance.sdk.component.utils.vv.Ry(com.bytedance.sdk.component.adexpress.LbE.Ry(), "tt_reward_full_skip"), Integer.valueOf(i10)));
                    return;
                } else if (!"open_ad".equals(this.KN.LbE()) && this.KN.Ry()) {
                    this.NpP = true;
                    QM.setVisibility(8);
                    return;
                } else {
                    ((TextView) QM).setText(((Object) charSequence) + "s");
                    return;
                }
            }
            QM.setVisibility(8);
        }
    }
}
