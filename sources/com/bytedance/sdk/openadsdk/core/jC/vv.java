package com.bytedance.sdk.openadsdk.core.jC;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.tU.BOt;
import com.bytedance.sdk.component.adexpress.tU.yN;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.PAGExpressAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.gM;
import com.bytedance.sdk.openadsdk.core.iy;
import com.bytedance.sdk.openadsdk.core.kV;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.tU.Ry;
import com.bytedance.sdk.openadsdk.core.tU.zJ;
import com.bytedance.sdk.openadsdk.core.zJ.LbE;
import com.bytedance.sdk.openadsdk.pIU.tU.QlQ;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class vv extends com.bytedance.sdk.openadsdk.core.QlQ.zJ implements com.bytedance.sdk.component.adexpress.dynamic.LbE, com.bytedance.sdk.component.adexpress.tU.jC, com.bytedance.sdk.component.adexpress.tU.kj, fzd, Ry.InterfaceC0248Ry {
    public static int eJ = 500;
    public FrameLayout AC;
    protected int ACI;
    protected AdSlot BOt;
    private com.bytedance.sdk.component.adexpress.tU.pjf FBi;
    private com.bytedance.sdk.component.adexpress.tU.QM FGr;
    private float FKK;
    private BOt.Ry FQj;
    boolean FtF;
    private final Runnable Fyd;
    public com.bytedance.sdk.openadsdk.LbE.ISU Gn;
    private ThemeStatusBroadcastReceiver HVo;
    private QM ISU;
    private final Runnable Jl;
    private jC KN;
    private TTDislikeDialogAbstract LbE;
    private eJ MC;
    private String MSB;
    private boolean NpP;
    private float OgT;
    protected String QM;
    private PAGExpressAdWrapperListener QlQ;
    private boolean Ry;
    private int Un;
    protected com.bytedance.sdk.component.adexpress.tU.tU VgX;
    private com.bytedance.sdk.component.adexpress.tU.yN WI;
    private com.bytedance.sdk.openadsdk.core.zJ.ISU XXD;
    private final Runnable YrO;
    private final SparseArray<zJ.Ry> ZRY;

    /* renamed from: bi  reason: collision with root package name */
    public com.bytedance.sdk.component.adexpress.tU.LbE<? extends View> f10862bi;
    private final ViewTreeObserver.OnScrollChangedListener cD;

    /* renamed from: cm  reason: collision with root package name */
    private final AtomicBoolean f10863cm;
    private com.bytedance.sdk.openadsdk.core.jOT.LbE.zJ fEc;
    protected boolean fzd;
    private float gM;
    private String iy;
    protected final Context jC;
    private long jM;
    protected com.bytedance.sdk.openadsdk.core.model.vv jOT;
    private float kV;

    /* renamed from: ka  reason: collision with root package name */
    private float f10864ka;

    /* renamed from: kj  reason: collision with root package name */
    protected com.bytedance.sdk.component.adexpress.tU.zJ f10865kj;

    /* renamed from: kp  reason: collision with root package name */
    public boolean f10866kp;
    private pIU nvZ;
    int pIU;
    private com.bytedance.sdk.component.adexpress.tU.KN pNK;
    protected boolean pjf;
    private List<com.bytedance.sdk.component.adexpress.tU.BOt> qH;

    /* renamed from: qi  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.LbE.LbE.QlQ f10867qi;
    boolean qv;

    /* renamed from: ri  reason: collision with root package name */
    protected HashSet<String> f10868ri;

    /* renamed from: rn  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.jOT.tU.ISU f10869rn;
    private float sI;
    private int tU;
    private LbE.Ry uV;
    long utO;
    protected String vv;

    /* renamed from: wb  reason: collision with root package name */
    private zJ f10870wb;
    private String xD;
    protected boolean yN;
    private com.bytedance.sdk.openadsdk.zJ.zJ zJ;

    public vv(Context context, com.bytedance.sdk.openadsdk.core.model.vv vvVar, AdSlot adSlot, String str) {
        super(context);
        this.Ry = true;
        this.tU = 0;
        this.QM = "embeded_ad";
        this.iy = null;
        this.fzd = false;
        this.pjf = false;
        this.FtF = true;
        this.ACI = -1;
        this.MSB = "";
        this.f10866kp = false;
        this.NpP = true;
        this.pIU = -1;
        this.Gn = new com.bytedance.sdk.openadsdk.LbE.ISU();
        this.utO = 0L;
        this.f10863cm = new AtomicBoolean(false);
        this.cD = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.jC.vv.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                vv vvVar2 = vv.this;
                if (!vvVar2.FtF) {
                    return;
                }
                vvVar2.eJ();
                vv vvVar3 = vv.this;
                vvVar3.removeCallbacks(vvVar3.YrO);
                vv vvVar4 = vv.this;
                vvVar4.postDelayed(vvVar4.YrO, 500L);
            }
        };
        this.YrO = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jC.vv.2
            @Override // java.lang.Runnable
            public void run() {
                if (gM.Ry(vv.this, 0, 5)) {
                    vv vvVar2 = vv.this;
                    vvVar2.KN(vvVar2.getVisibility());
                    return;
                }
                vv.this.KN(8);
            }
        };
        this.Jl = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jC.vv.3
            @Override // java.lang.Runnable
            public void run() {
                vv.this.KN(0);
            }
        };
        this.Fyd = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jC.vv.4
            @Override // java.lang.Runnable
            public void run() {
                vv.this.KN(8);
            }
        };
        this.Un = 8;
        this.ZRY = new SparseArray<>();
        this.f10864ka = -1.0f;
        this.OgT = -1.0f;
        this.sI = -1.0f;
        this.FKK = -1.0f;
        this.jM = 0L;
        this.QM = str;
        this.jC = context;
        this.jOT = vvVar;
        this.BOt = adSlot;
        this.f10866kp = false;
        KN();
    }

    private void ACI() {
        this.tU = this.jOT.VgX();
        try {
            vv();
            ri();
        } catch (Exception e10) {
            com.bytedance.sdk.component.utils.AC.Ry("NativeExpressView", "NativeExpressView dynamicRender fail", e10);
        }
        boolean z10 = true;
        if (this.jOT.bi() != 1) {
            z10 = false;
        }
        this.Ry = z10;
        if (z10) {
            com.bytedance.sdk.component.adexpress.tU.KN kn2 = new com.bytedance.sdk.component.adexpress.tU.KN(this.jC, this.WI, new ri(this, this.HVo, this.WI));
            this.pNK = kn2;
            this.qH.add(kn2);
        }
        Objects.toString(this.qH);
        this.FQj = new com.bytedance.sdk.component.adexpress.tU.AC(this.qH, this.FGr);
    }

    private void FtF() {
        if (this.jOT.mKs() == 1 && this.jOT.OT()) {
            com.bytedance.sdk.component.adexpress.tU.KN kn2 = new com.bytedance.sdk.component.adexpress.tU.KN(this.jC, this.WI, new ri(this, this.HVo, this.WI));
            this.pNK = kn2;
            this.qH.add(kn2);
            this.FQj = new com.bytedance.sdk.component.adexpress.tU.AC(this.qH, this.FGr);
        } else if (Gn()) {
            ACI();
        } else {
            try {
                vv();
                pIU piu = new pIU(this.jC, this.WI, this.HVo, this.f10867qi, this.jOT);
                this.nvZ = piu;
                com.bytedance.sdk.component.adexpress.tU.pjf pjfVar = new com.bytedance.sdk.component.adexpress.tU.pjf(this.jC, this.WI, piu, this);
                this.FBi = pjfVar;
                this.qH.add(pjfVar);
            } catch (Exception e10) {
                com.bytedance.sdk.component.utils.AC.Ry("NativeExpressView", "NativeExpressView dynamicRender fail", e10);
            }
            com.bytedance.sdk.component.adexpress.tU.KN kn3 = new com.bytedance.sdk.component.adexpress.tU.KN(this.jC, this.WI, new ri(this, this.HVo, this.WI));
            this.pNK = kn3;
            this.qH.add(kn3);
            this.FQj = new com.bytedance.sdk.component.adexpress.tU.AC(this.qH, this.FGr);
        }
    }

    private boolean Gn() {
        if (!TextUtils.equals(this.QM, "fullscreen_interstitial_ad") && !TextUtils.equals(this.QM, "rewarded_video") && !TextUtils.equals("open_ad", this.QM) && !pIU.tU(this.QM) && !TextUtils.equals(this.QM, "embeded_ad")) {
            return false;
        }
        return true;
    }

    private void ISU() {
        vv.Ry cm2 = this.jOT.cm();
        if (TextUtils.equals(this.QM, "embeded_ad") && cm2 != null) {
            String AC = cm2.AC();
            if (!TextUtils.isEmpty(AC)) {
                try {
                    JSONObject jSONObject = new JSONObject(AC);
                    int optInt = jSONObject.optInt("width");
                    int optInt2 = jSONObject.optInt("height");
                    if (optInt != 0 && optInt2 != 0) {
                        this.kV = optInt2;
                        this.gM = optInt;
                    }
                } catch (Exception unused) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void eJ() {
        if (this.f10863cm.get()) {
            this.Gn.Ry(System.currentTimeMillis(), gM.Ry(this));
        }
    }

    private int getAdSlotType() {
        String str = this.QM;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case -1695837674:
                if (str.equals("banner_ad")) {
                    c10 = 0;
                    break;
                }
                break;
            case -1364000502:
                if (str.equals("rewarded_video")) {
                    c10 = 1;
                    break;
                }
                break;
            case -1263194568:
                if (str.equals("open_ad")) {
                    c10 = 2;
                    break;
                }
                break;
            case -764631662:
                if (str.equals("fullscreen_interstitial_ad")) {
                    c10 = 3;
                    break;
                }
                break;
            case 1844104722:
                if (str.equals("interaction")) {
                    c10 = 4;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                return 1;
            case 1:
                return 7;
            case 2:
                return 3;
            case 3:
                return 8;
            case 4:
                return 2;
            default:
                return 5;
        }
    }

    private boolean kp() {
        return com.bytedance.sdk.openadsdk.core.model.vv.QlQ(this.jOT);
    }

    private void pIU() {
        List<com.bytedance.sdk.component.adexpress.tU.BOt> list = this.qH;
        if (list == null) {
            return;
        }
        Iterator<com.bytedance.sdk.component.adexpress.tU.BOt> it2 = list.iterator();
        while (it2.hasNext()) {
            it2.next();
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(26:1|2|3|(2:5|(22:7|8|9|10|(2:12|(13:14|15|16|(2:22|23)|47|25|(1:27)(1:45)|28|(1:44)|32|(3:40|(1:42)|43)(1:36)|37|38))|50|15|16|(4:18|20|22|23)|47|25|(0)(0)|28|(1:30)|44|32|(1:34)|40|(0)|43|37|38))|53|8|9|10|(0)|50|15|16|(0)|47|25|(0)(0)|28|(0)|44|32|(0)|40|(0)|43|37|38) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007d, code lost:
        if (r12.jOT.him() != 3) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0081, code lost:
        r7 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0049 A[Catch: Exception -> 0x0081, TRY_LEAVE, TryCatch #2 {Exception -> 0x0081, blocks: (B:11:0x0041, B:13:0x0049), top: B:56:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0064 A[Catch: Exception -> 0x0082, TryCatch #1 {Exception -> 0x0082, blocks: (B:17:0x0058, B:19:0x0064, B:21:0x006d, B:23:0x0076), top: B:54:0x0058 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void pjf() {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.jC.vv.pjf():void");
    }

    private void qv() {
        List<com.bytedance.sdk.component.adexpress.tU.BOt> list = this.qH;
        if (list == null) {
            return;
        }
        Iterator<com.bytedance.sdk.component.adexpress.tU.BOt> it2 = list.iterator();
        while (it2.hasNext()) {
            it2.next();
        }
    }

    private void ri() {
        com.bytedance.sdk.openadsdk.core.KN.Ry.Ry ry = new com.bytedance.sdk.openadsdk.core.KN.Ry.Ry();
        int i10 = this.tU;
        if (i10 != 3) {
            if (i10 != 7) {
                if (i10 != 10) {
                    pIU piu = new pIU(this.jC, this.WI, this.HVo, this.f10867qi, this.jOT);
                    this.nvZ = piu;
                    com.bytedance.sdk.component.adexpress.tU.pjf pjfVar = new com.bytedance.sdk.component.adexpress.tU.pjf(this.jC, this.WI, piu, this);
                    this.FBi = pjfVar;
                    this.qH.add(pjfVar);
                    return;
                }
                com.bytedance.sdk.openadsdk.core.jOT.tU.ISU isu = new com.bytedance.sdk.openadsdk.core.jOT.tU.ISU(this.jC, new com.bytedance.sdk.openadsdk.core.jOT.LbE.QlQ(this.jC, this.jOT, this.f10866kp, (com.bytedance.sdk.openadsdk.core.jOT.LbE.Ry) this.WI, this), this, this.WI);
                this.f10869rn = isu;
                this.qH.add(isu);
                return;
            }
            com.bytedance.sdk.openadsdk.core.jOT.LbE.zJ zJVar = new com.bytedance.sdk.openadsdk.core.jOT.LbE.zJ(this.jC, this.jOT, this.f10866kp, (com.bytedance.sdk.openadsdk.core.jOT.LbE.Ry) this.WI, this);
            this.fEc = zJVar;
            com.bytedance.sdk.openadsdk.core.jOT.tU.ISU isu2 = new com.bytedance.sdk.openadsdk.core.jOT.tU.ISU(this.jC, zJVar, this, this.WI);
            this.f10869rn = isu2;
            this.qH.add(isu2);
            return;
        }
        com.bytedance.sdk.component.adexpress.dynamic.QlQ.ISU isu3 = new com.bytedance.sdk.component.adexpress.dynamic.QlQ.ISU();
        Context applicationContext = this.jC.getApplicationContext();
        com.bytedance.sdk.component.adexpress.tU.yN yNVar = this.WI;
        ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver = this.HVo;
        boolean z10 = this.f10866kp;
        com.bytedance.sdk.component.adexpress.tU.tU tUVar = new com.bytedance.sdk.component.adexpress.tU.tU(applicationContext, yNVar, themeStatusBroadcastReceiver, z10, isu3, this, ry, new KN(this.jC, themeStatusBroadcastReceiver, z10, isu3, yNVar, ry));
        this.VgX = tUVar;
        this.qH.add(tUVar);
    }

    private void vv() {
        if (!com.bytedance.sdk.openadsdk.core.fzd.QlQ()) {
            AC.Ry();
        }
    }

    public void AC() {
        try {
            FrameLayout frameLayout = this.AC;
            if (frameLayout != null && frameLayout.getParent() != null) {
                removeView(this.AC);
            }
        } catch (Throwable unused) {
        }
    }

    public void BOt() {
        pIU piu = this.nvZ;
        if (piu != null && piu.QlQ() != null) {
            this.nvZ.KN();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void KN() {
        this.f10868ri = new HashSet<>();
        this.HVo = new ThemeStatusBroadcastReceiver();
        AdSlot adSlot = this.BOt;
        if (adSlot != null) {
            this.gM = adSlot.getExpressViewAcceptedWidth();
            this.kV = this.BOt.getExpressViewAcceptedHeight();
            ISU();
            this.iy = this.BOt.getCodeId();
            if (TextUtils.equals(this.QM, "fullscreen_interstitial_ad")) {
                this.pIU = com.bytedance.sdk.openadsdk.core.FtF.LbE().vv(this.iy);
            } else if (TextUtils.equals(this.QM, "rewarded_video")) {
                this.pIU = com.bytedance.sdk.openadsdk.core.FtF.LbE().BOt(this.iy);
            } else if (TextUtils.equals(this.QM, "open_ad")) {
                int kp2 = com.bytedance.sdk.openadsdk.core.FtF.LbE().kp(this.iy);
                this.pIU = kp2;
                if (kp2 < 0) {
                    this.pIU = 5;
                }
            }
        }
        setBackgroundColor(0);
        if (this.jOT.JjF()) {
            this.f10870wb = new zJ(this.jC, this, this.jOT, this.QM);
            return;
        }
        pjf();
        this.qH = new ArrayList();
        FtF();
        com.bytedance.sdk.component.adexpress.tU.pjf pjfVar = this.FBi;
        if (pjfVar != null) {
            this.nvZ = (pIU) pjfVar.tU();
        }
        iy jsObject = getJsObject();
        if (jsObject != null) {
            jsObject.KN(this.QM);
        }
    }

    public int LbE() {
        return 0;
    }

    public void QM() {
        if (this.jOT == null) {
            return;
        }
        this.utO = SystemClock.elapsedRealtime();
        if (this.jOT.JjF()) {
            zJ zJVar = this.f10870wb;
            if (zJVar == null) {
                a_(106);
                return;
            }
            zJVar.Ry((com.bytedance.sdk.component.adexpress.tU.kj) this);
            this.f10870wb.Ry();
            return;
        }
        this.f10867qi.Ry();
        BOt.Ry ry = this.FQj;
        if (ry != null) {
            ry.Ry(this);
        }
        try {
            this.FQj.Ry();
        } catch (Throwable unused) {
        }
    }

    public void QlQ() {
    }

    public void Ry() {
    }

    @Override // com.bytedance.sdk.component.adexpress.tU.kj
    public void a_(int i10) {
        com.bytedance.sdk.component.adexpress.tU.QM qm2 = this.FGr;
        if (qm2 != null) {
            if (!this.Ry) {
                qm2.jC();
            }
            this.FGr.QM();
            ((yN) this.FGr).jOT();
        }
        PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.QlQ;
        if (pAGExpressAdWrapperListener != null) {
            pAGExpressAdWrapperListener.onRenderFail(this, com.bytedance.sdk.openadsdk.core.jC.Ry(i10), i10);
        }
        eJ eJVar = this.MC;
        if (eJVar != null) {
            eJVar.Ry(this.jOT, this.QM);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00b1  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean dispatchTouchEvent(android.view.MotionEvent r13) {
        /*
            r12 = this;
            com.bytedance.sdk.openadsdk.core.jC.jC r0 = r12.KN
            r1 = 0
            if (r0 == 0) goto L1e
            int r2 = r13.getDeviceId()
            r0.tU(r2)
            com.bytedance.sdk.openadsdk.core.jC.jC r0 = r12.KN
            int r2 = r13.getSource()
            r0.Ry(r2)
            com.bytedance.sdk.openadsdk.core.jC.jC r0 = r12.KN
            int r2 = r13.getToolType(r1)
            r0.zJ(r2)
        L1e:
            com.bytedance.sdk.openadsdk.core.jC.QM r0 = r12.ISU
            if (r0 == 0) goto L3b
            int r2 = r13.getDeviceId()
            r0.tU(r2)
            com.bytedance.sdk.openadsdk.core.jC.QM r0 = r12.ISU
            int r2 = r13.getSource()
            r0.Ry(r2)
            com.bytedance.sdk.openadsdk.core.jC.QM r0 = r12.ISU
            int r2 = r13.getToolType(r1)
            r0.zJ(r2)
        L3b:
            int r0 = r13.getActionMasked()
            if (r0 == 0) goto L9a
            r1 = 3
            r2 = 1
            if (r0 == r2) goto L4b
            r3 = 2
            if (r0 == r3) goto L4f
            if (r0 == r1) goto L4d
            r1 = -1
        L4b:
            r5 = r1
            goto Lad
        L4d:
            r1 = 4
            goto L4b
        L4f:
            float r0 = r12.sI
            float r1 = r13.getX()
            float r4 = r12.f10864ka
            float r1 = r1 - r4
            float r1 = java.lang.Math.abs(r1)
            float r0 = r0 + r1
            r12.sI = r0
            float r0 = r12.FKK
            float r1 = r13.getY()
            float r4 = r12.OgT
            float r1 = r1 - r4
            float r1 = java.lang.Math.abs(r1)
            float r0 = r0 + r1
            r12.FKK = r0
            float r0 = r13.getX()
            r12.f10864ka = r0
            float r0 = r13.getY()
            r12.OgT = r0
            long r0 = java.lang.System.currentTimeMillis()
            long r4 = r12.jM
            long r0 = r0 - r4
            r4 = 200(0xc8, double:9.9E-322)
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r0 <= 0) goto L98
            float r0 = r12.sI
            r1 = 1090519040(0x41000000, float:8.0)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 > 0) goto L96
            float r0 = r12.FKK
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L98
        L96:
            r5 = r2
            goto Lad
        L98:
            r5 = r3
            goto Lad
        L9a:
            float r0 = r13.getRawX()
            r12.f10864ka = r0
            float r0 = r13.getRawY()
            r12.OgT = r0
            long r2 = java.lang.System.currentTimeMillis()
            r12.jM = r2
            goto L4b
        Lad:
            android.util.SparseArray<com.bytedance.sdk.openadsdk.core.tU.zJ$Ry> r0 = r12.ZRY
            if (r0 == 0) goto Lcc
            int r1 = r13.getActionMasked()
            com.bytedance.sdk.openadsdk.core.tU.zJ$Ry r2 = new com.bytedance.sdk.openadsdk.core.tU.zJ$Ry
            float r3 = r13.getSize()
            double r6 = (double) r3
            float r3 = r13.getPressure()
            double r8 = (double) r3
            long r10 = java.lang.System.currentTimeMillis()
            r4 = r2
            r4.<init>(r5, r6, r8, r10)
            r0.put(r1, r2)
        Lcc:
            boolean r13 = super.dispatchTouchEvent(r13)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.jC.vv.dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public void fzd() {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.jOT;
        if (vvVar != null && vvVar.Sp() != null && this.jOT.Sp().Ry() != null) {
            this.jOT.Sp().Ry().QlQ(getVideoProgress());
        }
    }

    public com.bytedance.sdk.openadsdk.LbE.ISU getAdShowTime() {
        return this.Gn;
    }

    public zJ getBrandBannerController() {
        return this.f10870wb;
    }

    public jC getClickCreativeListener() {
        return this.KN;
    }

    public QM getClickListener() {
        return this.ISU;
    }

    public String getClosedListenerKey() {
        return this.xD;
    }

    public int getDynamicShowType() {
        com.bytedance.sdk.component.adexpress.tU.LbE<? extends View> lbE = this.f10862bi;
        if (lbE != null) {
            return lbE.zJ();
        }
        return 0;
    }

    public int getExpectExpressHeight() {
        return Float.valueOf(this.kV).intValue();
    }

    public int getExpectExpressWidth() {
        return Float.valueOf(this.gM).intValue();
    }

    public iy getJsObject() {
        pIU piu = this.nvZ;
        if (piu != null) {
            return piu.pjf();
        }
        return null;
    }

    public int getRenderEngineCacheType() {
        BOt kj2;
        com.bytedance.sdk.component.adexpress.tU.LbE<? extends View> lbE = this.f10862bi;
        if ((lbE instanceof pIU) && (kj2 = ((pIU) lbE).kj()) != null) {
            return kj2.Ry();
        }
        return 0;
    }

    protected int getRenderTimeout() {
        return com.bytedance.sdk.openadsdk.core.FtF.LbE().VgX();
    }

    public String getUgenTemplateErrorReason() {
        return this.MSB;
    }

    @Override // com.bytedance.sdk.openadsdk.core.tU.Ry.InterfaceC0248Ry
    public long getVideoProgress() {
        com.bytedance.sdk.openadsdk.core.zJ.ISU isu = this.XXD;
        if (isu != null) {
            return isu.getVideoProgress();
        }
        return 0L;
    }

    public com.bytedance.sdk.component.QM.LbE getWebView() {
        pIU piu = this.nvZ;
        if (piu == null) {
            return null;
        }
        return piu.Ry();
    }

    public void jC() {
        int i10;
        com.bytedance.sdk.component.adexpress.tU.LbE<? extends View> lbE = this.f10862bi;
        if (lbE instanceof pIU) {
            if (lbE == null) {
                return;
            }
            ((pIU) lbE).jC();
            com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.jOT;
            if (vvVar != null) {
                i10 = vvVar.jOT().Ry();
            } else {
                i10 = 5;
            }
            com.bytedance.sdk.component.utils.ISU.tU().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jC.vv.6
                @Override // java.lang.Runnable
                public void run() {
                    vv.this.QlQ(1);
                }
            }, i10 * 1000);
        }
        com.bytedance.sdk.openadsdk.core.model.vv vvVar2 = this.jOT;
        if (vvVar2 != null && vvVar2.Sp() != null && this.jOT.Sp().Ry() != null) {
            this.jOT.Sp().Ry().Ry(0L);
        }
    }

    public void jOT() {
        try {
            zJ zJVar = this.f10870wb;
            if (zJVar != null) {
                zJVar.tU();
            }
            fzd();
            removeAllViews();
            if (getParent() != null) {
                ((ViewGroup) getParent()).removeView(this);
            }
            List<com.bytedance.sdk.component.adexpress.tU.BOt> list = this.qH;
            if (list != null) {
                for (com.bytedance.sdk.component.adexpress.tU.BOt bOt : list) {
                    bOt.Ry();
                }
            }
            com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(this.jOT);
            com.bytedance.sdk.openadsdk.pIU.Ry.zJ.tU(this.jOT);
            this.zJ = null;
            this.LbE = null;
            this.BOt = null;
            this.jOT = null;
            this.QlQ = null;
            this.KN = null;
            this.f10865kj = null;
            this.ISU = null;
        } catch (Throwable th2) {
            com.bytedance.sdk.component.utils.AC.Ry("NativeExpressView", "detach error", th2);
        }
    }

    public boolean kj() {
        return this.f10863cm.get();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        eJ();
        pIU();
        com.bytedance.sdk.component.utils.AC.Ry("webviewpool", "onAttachedToWindow+++");
        getViewTreeObserver().addOnScrollChangedListener(this.cD);
        com.bytedance.sdk.openadsdk.core.QM.tU().Ry(this.xD, this.uV);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnScrollChangedListener(this.cD);
        com.bytedance.sdk.openadsdk.core.QM.tU().KN(this.xD);
        qv();
        com.bytedance.sdk.component.utils.AC.Ry("webviewpool", "onDetachedFromWindow===");
        Ry(8, true, true);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        com.bytedance.sdk.component.utils.AC.Ry("webviewpool", "onFinishTemporaryDetach+++");
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        eJ();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        com.bytedance.sdk.component.utils.AC.Ry("webviewpool", "onStartTemporaryDetach===");
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        int i10;
        super.onWindowFocusChanged(z10);
        if (Build.VERSION.SDK_INT < 28) {
            if (z10) {
                i10 = getVisibility();
            } else {
                i10 = 8;
            }
            onWindowVisibilityChanged(i10);
        }
        eJ();
        com.bytedance.sdk.openadsdk.pIU.Ry.zJ.Ry(this.jOT, z10);
        if (z10) {
            com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(this.jOT, 4);
        } else {
            com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(this.jOT, 8);
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
        Ry(i10, true, false);
    }

    public void setBackupListener(com.bytedance.sdk.component.adexpress.tU.zJ zJVar) {
        this.f10865kj = zJVar;
        com.bytedance.sdk.component.adexpress.tU.KN kn2 = this.pNK;
        if (kn2 != null) {
            kn2.Ry(zJVar);
        }
    }

    public void setBannerClickClosedListener(LbE.Ry ry) {
        this.uV = ry;
    }

    public void setClickCreativeListener(jC jCVar) {
        this.KN = jCVar;
        if (jCVar != null) {
            jCVar.Ry((Ry.InterfaceC0248Ry) this);
        }
    }

    public void setClickListener(QM qm2) {
        this.ISU = qm2;
    }

    public void setClosedListenerKey(String str) {
        this.xD = str;
        zJ zJVar = this.f10870wb;
        if (zJVar != null) {
            zJVar.Ry(str);
        }
    }

    public void setDislike(com.bytedance.sdk.openadsdk.zJ.zJ zJVar) {
        Ry ry;
        com.bytedance.sdk.component.adexpress.tU.LbE<? extends View> lbE = this.f10862bi;
        if (lbE != null && (lbE instanceof ri) && (ry = (Ry) lbE.QlQ()) != null) {
            ry.setDislikeInner(zJVar);
        }
        zJ zJVar2 = this.f10870wb;
        if (zJVar2 != null) {
            zJVar2.Ry(zJVar);
        }
        this.zJ = zJVar;
    }

    public void setExpressInteractionListener(PAGExpressAdWrapperListener pAGExpressAdWrapperListener) {
        this.QlQ = pAGExpressAdWrapperListener;
        zJ zJVar = this.f10870wb;
        if (zJVar != null) {
            zJVar.Ry(pAGExpressAdWrapperListener);
        }
    }

    public void setJsbLandingPageOpenListener(com.bytedance.sdk.openadsdk.core.widget.KN kn2) {
        if (this.nvZ != null && getJsObject() != null) {
            getJsObject().Ry(kn2);
        }
        com.bytedance.sdk.openadsdk.core.jOT.LbE.zJ zJVar = this.fEc;
        if (zJVar != null) {
            zJVar.Ry(kn2);
        }
    }

    public void setOuterDislike(TTDislikeDialogAbstract tTDislikeDialogAbstract) {
        Ry ry;
        com.bytedance.sdk.component.adexpress.tU.LbE<? extends View> lbE = this.f10862bi;
        if (lbE != null && (lbE instanceof ri) && (ry = (Ry) lbE.QlQ()) != null) {
            ry.setDislikeOuter(tTDislikeDialogAbstract);
        }
        zJ zJVar = this.f10870wb;
        if (zJVar != null) {
            zJVar.Ry(tTDislikeDialogAbstract);
        }
        this.LbE = tTDislikeDialogAbstract;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.LbE
    public void setSoundMute(boolean z10) {
        this.f10866kp = z10;
        com.bytedance.sdk.component.adexpress.tU.tU tUVar = this.VgX;
        if (tUVar != null && tUVar.tU() != null) {
            this.VgX.tU().setSoundMute(z10);
        }
        com.bytedance.sdk.component.adexpress.tU.LbE<? extends View> lbE = this.f10862bi;
        if (lbE instanceof com.bytedance.sdk.openadsdk.core.jOT.LbE.zJ) {
            ((com.bytedance.sdk.openadsdk.core.jOT.LbE.zJ) lbE).setSoundMute(z10);
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.LbE
    public void setTime(CharSequence charSequence, int i10, int i11, boolean z10) {
        tU(Integer.parseInt(String.valueOf(charSequence)), i10);
    }

    public void setVastVideoHelper(com.bytedance.sdk.openadsdk.core.zJ.ISU isu) {
        this.XXD = isu;
    }

    public void tU() {
    }

    public boolean yN() {
        com.bytedance.sdk.component.adexpress.tU.LbE<? extends View> lbE = this.f10862bi;
        if (lbE != null && (lbE instanceof ri)) {
            return true;
        }
        return false;
    }

    public long zJ() {
        return 0L;
    }

    public void Ry(int i10) {
    }

    public void tU(int i10) {
    }

    public void QlQ(int i10) {
        if (com.bytedance.sdk.openadsdk.core.model.FtF.zJ(this.jOT)) {
            com.bytedance.sdk.component.adexpress.tU.LbE<? extends View> lbE = this.f10862bi;
            if (lbE instanceof pIU) {
                ((pIU) lbE).tU(i10);
            }
        }
    }

    public void Ry(int i10, com.bytedance.sdk.component.adexpress.tU.fzd fzdVar) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public QlQ.Ry zJ(int i10) {
        return new QlQ.Ry(i10);
    }

    public void Ry(int i10, String str) {
    }

    protected void tU(int i10, int i11) {
        int i12;
        if (TextUtils.equals(this.QM, "banner_ad")) {
            return;
        }
        int i13 = this.pIU;
        int i14 = ((i11 < i13 || i13 < 0 || !(this.qv || TextUtils.equals(this.QM, "open_ad"))) && !((i10 == 0 && TextUtils.equals(this.QM, "open_ad")) || LbE() == 5)) ? 0 : 1;
        if (i11 <= this.pIU) {
            com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.jOT;
            if (vvVar != null && vvVar.Jl() != null) {
                i12 = (int) (Math.min(this.pIU, this.jOT.Jl().h() * this.jOT.Jl().D()) - i11);
            } else {
                i12 = this.pIU - i11;
            }
        } else {
            i12 = 0;
        }
        com.bytedance.sdk.component.adexpress.tU.tU tUVar = this.VgX;
        if (tUVar != null && tUVar.tU() != null) {
            this.VgX.tU().setTime(String.valueOf(i10), i14, i12, false);
        }
        com.bytedance.sdk.component.adexpress.tU.LbE<? extends View> lbE = this.f10862bi;
        if (lbE instanceof com.bytedance.sdk.openadsdk.core.jOT.LbE.zJ) {
            ((com.bytedance.sdk.openadsdk.core.jOT.LbE.zJ) lbE).setTime(String.valueOf(i10), i14, i12, false);
        }
    }

    protected void Ry(yN.Ry ry) {
    }

    public void Ry(String str, JSONObject jSONObject) {
    }

    protected void Ry(JSONObject jSONObject) {
    }

    public void Ry(boolean z10) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean Ry(com.bytedance.sdk.component.adexpress.tU.fzd fzdVar) {
        return true;
    }

    public void Ry(int i10, boolean z10, boolean z11) {
        this.FtF = z10;
        removeCallbacks(this.Fyd);
        removeCallbacks(this.Jl);
        if (i10 == 0) {
            if (z11) {
                this.Jl.run();
            } else {
                postDelayed(this.Jl, 50L);
            }
        } else if (z11) {
            this.Fyd.run();
        } else {
            postDelayed(this.Fyd, 50L);
        }
    }

    public void tU(int i10, String str) {
        iy pjf;
        com.bytedance.sdk.component.adexpress.tU.LbE<? extends View> lbE = this.f10862bi;
        if (lbE == null || !(lbE instanceof pIU) || (pjf = ((pIU) lbE).pjf()) == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("time", i10);
            jSONObject.put("flag", str);
            pjf.Ry("onVideoPaused", jSONObject);
        } catch (JSONException unused) {
        }
    }

    public void Ry(View view, int i10, com.bytedance.sdk.component.adexpress.zJ zJVar) {
        View view2;
        JSONObject jSONObject;
        com.bytedance.sdk.openadsdk.utils.eJ.Ry("ClickCreativeListener", "trigger Class2 method1", Integer.valueOf(i10));
        if (i10 == -1 || zJVar == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        if (com.bytedance.sdk.openadsdk.core.model.pIU.zJ(this.jOT)) {
            hashMap.put("click_scence", 3);
        } else {
            hashMap.put("click_scence", 1);
        }
        com.bytedance.sdk.openadsdk.core.model.fzd fzdVar = (com.bytedance.sdk.openadsdk.core.model.fzd) zJVar;
        if (com.bytedance.sdk.openadsdk.core.model.FtF.zJ(this.jOT)) {
            try {
                JSONObject jSONObject2 = fzdVar.FtF;
                if (jSONObject2 != null) {
                    int optInt = jSONObject2.optInt("click_type", 0);
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("click_type", optInt);
                    hashMap.put("pag_json_data", jSONObject3.toString());
                }
            } catch (Throwable th2) {
                com.bytedance.sdk.component.utils.AC.tU(th2.toString());
            }
        }
        jC jCVar = this.KN;
        if (jCVar != null) {
            jCVar.LbE(getDynamicShowType());
            this.KN.Ry(hashMap);
        }
        QM qm2 = this.ISU;
        if (qm2 != null) {
            qm2.LbE(getDynamicShowType());
            this.ISU.Ry(hashMap);
        }
        float f10 = fzdVar.Ry;
        float f11 = fzdVar.tU;
        float f12 = fzdVar.zJ;
        float f13 = fzdVar.LbE;
        boolean z10 = fzdVar.f10894kj;
        SparseArray<zJ.Ry> sparseArray = fzdVar.fzd;
        if (sparseArray == null || sparseArray.size() == 0) {
            sparseArray = this.ZRY;
        }
        SparseArray<zJ.Ry> sparseArray2 = sparseArray;
        String str = fzdVar.jOT;
        if (view == null) {
            view2 = this;
        } else {
            r5 = view != this ? Ry(view) : null;
            view2 = view;
        }
        fzdVar.AC = i10;
        if (r5 != null && fzdVar.yN == null) {
            fzdVar.yN = r5;
        }
        switch (i10) {
            case 1:
                FrameLayout frameLayout = this.AC;
                if (frameLayout != null) {
                    frameLayout.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                }
                com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.jOT;
                if (vvVar == null || vvVar.ri() != 1 || z10) {
                    QM qm3 = this.ISU;
                    if (qm3 != null) {
                        qm3.Ry(fzdVar);
                        this.ISU.Ry(str);
                        this.ISU.Ry(view2, f10, f11, f12, f13, sparseArray2, z10);
                    }
                    PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.QlQ;
                    if (pAGExpressAdWrapperListener == null || fzdVar.ACI) {
                        return;
                    }
                    pAGExpressAdWrapperListener.onAdClicked();
                    return;
                }
                return;
            case 2:
                if (fzdVar.pjf > 0) {
                    kV.Ry(true);
                }
                jC jCVar2 = this.KN;
                if (jCVar2 != null) {
                    jCVar2.Ry(fzdVar);
                    this.KN.Ry(str);
                    if (com.bytedance.sdk.openadsdk.core.model.FtF.zJ(this.jOT) && (jSONObject = fzdVar.FtF) != null) {
                        this.KN.LbE(jSONObject.optBoolean("is_ceiling_page", false));
                    }
                    this.KN.Ry(view2, f10, f11, f12, f13, sparseArray2, z10);
                }
                PAGExpressAdWrapperListener pAGExpressAdWrapperListener2 = this.QlQ;
                if (pAGExpressAdWrapperListener2 != null && !fzdVar.ACI) {
                    pAGExpressAdWrapperListener2.onAdClicked();
                }
                kV.Ry(false);
                com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(this.jOT, 9);
                return;
            case 3:
                TTDislikeDialogAbstract tTDislikeDialogAbstract = this.LbE;
                if (tTDislikeDialogAbstract != null) {
                    tTDislikeDialogAbstract.show();
                    return;
                }
                com.bytedance.sdk.openadsdk.zJ.zJ zJVar2 = this.zJ;
                if (zJVar2 != null) {
                    zJVar2.Ry();
                    return;
                } else {
                    TTDelegateActivity.Ry(this.jOT, this.xD);
                    return;
                }
            case 4:
                FrameLayout frameLayout2 = this.AC;
                if (frameLayout2 != null) {
                    frameLayout2.dispatchTouchEvent(MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0));
                }
                com.bytedance.sdk.openadsdk.core.model.vv vvVar2 = this.jOT;
                if (vvVar2 == null || vvVar2.ri() != 1 || z10) {
                    xD.zJ(this.jOT);
                    if ("embeded_ad".equals(this.QM) && kp() && !this.yN && xD.zJ(this.jOT)) {
                        jC jCVar3 = this.KN;
                        if (jCVar3 != null) {
                            jCVar3.Ry(fzdVar);
                            this.KN.Ry(str);
                            this.KN.Ry(view2, f10, f11, f12, f13, sparseArray2, z10);
                        }
                    } else {
                        QM qm4 = this.ISU;
                        if (qm4 != null) {
                            qm4.Ry(fzdVar);
                            this.ISU.Ry(str);
                            this.ISU.Ry(view2, f10, f11, f12, f13, sparseArray2, z10);
                        }
                    }
                    PAGExpressAdWrapperListener pAGExpressAdWrapperListener3 = this.QlQ;
                    if (pAGExpressAdWrapperListener3 == null || fzdVar.ACI) {
                        return;
                    }
                    pAGExpressAdWrapperListener3.onAdClicked();
                    return;
                }
                return;
            case 5:
                Ry(!this.f10866kp);
                return;
            case 6:
                Ry();
                return;
            case 7:
                TTWebsiteActivity.Ry(this.jC, this.jOT, this.QM);
                return;
            default:
                return;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.LbE
    public void onvideoComplate() {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.LbE
    public void setTimeUpdate(int i10) {
    }

    public void KN(int i10) {
        com.bytedance.sdk.component.adexpress.tU.LbE<? extends View> lbE = this.f10862bi;
        if (lbE == null || !(lbE instanceof pIU)) {
            return;
        }
        ((pIU) lbE).Ry(i10);
        this.Un = i10;
    }

    public vv(Context context, com.bytedance.sdk.openadsdk.core.model.vv vvVar, AdSlot adSlot, String str, boolean z10, boolean z11) {
        super(context);
        this.Ry = true;
        this.tU = 0;
        this.QM = "embeded_ad";
        this.iy = null;
        this.fzd = false;
        this.pjf = false;
        this.FtF = true;
        this.ACI = -1;
        this.MSB = "";
        this.f10866kp = false;
        this.NpP = true;
        this.pIU = -1;
        this.Gn = new com.bytedance.sdk.openadsdk.LbE.ISU();
        this.utO = 0L;
        this.f10863cm = new AtomicBoolean(false);
        this.cD = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.bytedance.sdk.openadsdk.core.jC.vv.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                vv vvVar2 = vv.this;
                if (!vvVar2.FtF) {
                    return;
                }
                vvVar2.eJ();
                vv vvVar3 = vv.this;
                vvVar3.removeCallbacks(vvVar3.YrO);
                vv vvVar4 = vv.this;
                vvVar4.postDelayed(vvVar4.YrO, 500L);
            }
        };
        this.YrO = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jC.vv.2
            @Override // java.lang.Runnable
            public void run() {
                if (gM.Ry(vv.this, 0, 5)) {
                    vv vvVar2 = vv.this;
                    vvVar2.KN(vvVar2.getVisibility());
                    return;
                }
                vv.this.KN(8);
            }
        };
        this.Jl = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jC.vv.3
            @Override // java.lang.Runnable
            public void run() {
                vv.this.KN(0);
            }
        };
        this.Fyd = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jC.vv.4
            @Override // java.lang.Runnable
            public void run() {
                vv.this.KN(8);
            }
        };
        this.Un = 8;
        this.ZRY = new SparseArray<>();
        this.f10864ka = -1.0f;
        this.OgT = -1.0f;
        this.sI = -1.0f;
        this.FKK = -1.0f;
        this.jM = 0L;
        this.QM = str;
        this.jC = context;
        this.jOT = vvVar;
        this.BOt = adSlot;
        this.f10866kp = z10;
        this.NpP = z11;
        KN();
    }

    public static JSONObject Ry(View view) {
        try {
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", view.getWidth());
            jSONObject.put("height", view.getHeight());
            jSONObject.put("left", iArr[0]);
            jSONObject.put("top", iArr[1]);
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    public void Ry(com.bytedance.sdk.component.adexpress.tU.LbE<? extends View> lbE, com.bytedance.sdk.component.adexpress.tU.fzd fzdVar) {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar;
        this.f10863cm.set(true);
        this.f10862bi = lbE;
        if (this.Un != getWindowVisibility()) {
            KN(getWindowVisibility());
        }
        lbE.zJ();
        if (lbE.zJ() == 3 && (vvVar = this.jOT) != null && vvVar.ACI() == 1) {
            this.jOT.tU(0);
        }
        if (lbE.zJ() != 1) {
            View QlQ = lbE.QlQ();
            if (QlQ.getParent() != null) {
                ((ViewGroup) QlQ.getParent()).removeView(QlQ);
            }
            ArrayList arrayList = new ArrayList();
            for (int i10 = 0; i10 < getChildCount(); i10++) {
                arrayList.add(getChildAt(i10));
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                if (arrayList.get(i11) instanceof com.bytedance.sdk.component.QM.LbE) {
                    removeView((View) arrayList.get(i11));
                }
            }
            if (com.bytedance.sdk.openadsdk.core.model.FtF.zJ(this.jOT)) {
                addView(lbE.QlQ(), new FrameLayout.LayoutParams(-1, -1));
            } else {
                addView(lbE.QlQ());
            }
        }
        com.bytedance.sdk.openadsdk.core.model.vv vvVar2 = this.jOT;
        if (vvVar2 != null) {
            com.bytedance.sdk.openadsdk.fzd.zJ.Ry(vvVar2.zJ(), this.utO, this.QM, lbE.zJ());
        }
        com.bytedance.sdk.component.adexpress.tU.QM qm2 = this.FGr;
        if (qm2 != null) {
            ((yN) qm2).jOT();
        }
        PAGExpressAdWrapperListener pAGExpressAdWrapperListener = this.QlQ;
        if (pAGExpressAdWrapperListener != null) {
            pAGExpressAdWrapperListener.onRenderSuccess(this, (float) fzdVar.LbE(), (float) fzdVar.QlQ());
        }
        if (Ry(fzdVar)) {
            com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(this, this.jOT, zJ(getDynamicShowType()));
        }
        eJ eJVar = this.MC;
        if (eJVar != null) {
            eJVar.Ry(this.jOT, this.QM);
        }
    }

    public JSONObject Ry(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        if (this.f10862bi instanceof pIU) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                int renderEngineCacheType = getRenderEngineCacheType();
                if (vvVar != null) {
                    if (vvVar.cm() != null && vvVar.cm().fzd()) {
                        jSONObject.put("engine_version", vvVar.cm().yN());
                    } else if (vvVar.cD() != null) {
                        jSONObject.put("engine_version", "v3");
                    } else {
                        jSONObject.put("engine_version", "v1");
                    }
                }
                jSONObject.put("engine_type", renderEngineCacheType);
            } catch (Exception e10) {
                e10.getMessage();
            }
            return jSONObject;
        }
        return null;
    }
}
