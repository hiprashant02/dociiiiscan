package com.bytedance.sdk.openadsdk.core.zJ;

import android.content.Context;
import android.graphics.Color;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.jC.jC;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdInteractionListener;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.ISU;
import com.bytedance.sdk.openadsdk.core.jC.ACI;
import com.bytedance.sdk.openadsdk.core.jC.QM;
import com.bytedance.sdk.openadsdk.core.jC.vv;
import com.bytedance.sdk.openadsdk.core.tU.tU;
import com.bytedance.sdk.openadsdk.oem.IPMiBroadcastReceiver;
import com.bytedance.sdk.openadsdk.utils.NpP;
import com.bytedance.sdk.openadsdk.utils.bi;
import com.bytedance.sdk.openadsdk.utils.pIU;
import com.bytedance.sdk.openadsdk.utils.qi;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.utils.xD;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class LbE extends PAGBannerAd {
    private boolean AC;
    private final boolean ISU;
    protected AdSlot LbE;
    private com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN QM;
    TTDislikeDialogAbstract QlQ;
    protected zJ Ry;
    private vv fzd;
    private PAGBannerAdWrapperListener jC;
    private boolean jOT;
    private boolean pjf;
    protected final Context tU;
    protected com.bytedance.sdk.openadsdk.core.model.vv zJ;
    private final Queue<Long> BOt = new LinkedList();
    private String yN = "banner_ad";

    /* renamed from: kj  reason: collision with root package name */
    private final AtomicBoolean f10965kj = new AtomicBoolean(false);
    protected final View.OnAttachStateChangeListener KN = new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.core.zJ.LbE.1
        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            if (!LbE.this.pjf) {
                LbE lbE = LbE.this;
                lbE.Ry(lbE.Ry.getCurView(), LbE.this.zJ);
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            LbE.this.Ry.zJ();
        }
    };

    /* loaded from: classes.dex */
    public interface Ry {
        void Ry();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class tU extends jC {
        boolean Ry;
        com.bytedance.sdk.openadsdk.core.model.vv tU;
        WeakReference<LbE> zJ;

        tU(boolean z10, com.bytedance.sdk.openadsdk.core.model.vv vvVar, LbE lbE) {
            super("ReportWindowFocusChangedAdShow");
            this.Ry = z10;
            this.tU = vvVar;
            this.zJ = new WeakReference<>(lbE);
        }

        @Override // java.lang.Runnable
        public void run() {
            WeakReference<LbE> weakReference = this.zJ;
            if (weakReference != null && weakReference.get() != null) {
                this.zJ.get().tU(this.Ry, this.tU);
            }
        }
    }

    public LbE(Context context, com.bytedance.sdk.openadsdk.core.model.vv vvVar, AdSlot adSlot) {
        this.tU = context;
        this.zJ = vvVar;
        this.LbE = adSlot;
        Ry(context, vvVar, adSlot);
        this.ISU = false;
        this.pjf = false;
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void destroy() {
        zJ zJVar = this.Ry;
        if (zJVar != null) {
            try {
                zJVar.zJ();
                this.Ry.removeOnAttachStateChangeListener(this.KN);
            } catch (Throwable unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public View getBannerView() {
        com.bytedance.sdk.openadsdk.utils.tU.Ry(this.zJ);
        IPMiBroadcastReceiver.Ry(this.tU, this.zJ);
        return this.Ry;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.zJ;
        if (vvVar != null && vvVar.Cps() != null) {
            try {
                return this.zJ.Cps().get(str);
            } catch (Throwable th2) {
                AC.Ry("PAGBannerAdImpl", th2.getMessage());
                return null;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.zJ;
        if (vvVar != null) {
            return vvVar.Cps();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d10, String str, String str2) {
        if (!this.AC) {
            bi.Ry(this.zJ, d10, str, str2);
            this.AC = true;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void setAdInteractionCallback(PAGBannerAdInteractionCallback pAGBannerAdInteractionCallback) {
        QlQ qlQ = new QlQ(pAGBannerAdInteractionCallback);
        this.jC = qlQ;
        this.Ry.setExpressInteractionListener(qlQ);
    }

    @Override // com.bytedance.sdk.openadsdk.api.banner.PAGBannerAd
    public void setAdInteractionListener(PAGBannerAdInteractionListener pAGBannerAdInteractionListener) {
        QlQ qlQ = new QlQ(pAGBannerAdInteractionListener);
        this.jC = qlQ;
        this.Ry.setExpressInteractionListener(qlQ);
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d10) {
        if (!this.jOT) {
            bi.Ry(this.zJ, d10);
            this.jOT = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zJ() {
        tU();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(boolean z10, com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        Long poll;
        try {
            if (z10) {
                this.BOt.offer(Long.valueOf(System.currentTimeMillis()));
            } else if (this.BOt.size() <= 0 || this.fzd == null || (poll = this.BOt.poll()) == null) {
            } else {
                com.bytedance.sdk.openadsdk.LbE.zJ.Ry(String.valueOf(System.currentTimeMillis() - poll.longValue()), vvVar, this.yN, this.fzd.getAdShowTime());
            }
        } catch (Exception e10) {
            AC.Ry("PAGBannerAdImpl", e10.getMessage());
        }
    }

    public void Ry(Context context, com.bytedance.sdk.openadsdk.core.model.vv vvVar, AdSlot adSlot) {
        zJ zJVar = new zJ(context, vvVar, adSlot);
        this.Ry = zJVar;
        zJVar.addOnAttachStateChangeListener(this.KN);
    }

    protected void Ry(final vv vvVar, final com.bytedance.sdk.openadsdk.core.model.vv vvVar2) {
        final com.bytedance.sdk.openadsdk.core.ISU isu;
        if (vvVar == null || vvVar2 == null) {
            return;
        }
        this.zJ = vvVar2;
        this.QM = Ry(vvVar2);
        this.fzd = vvVar;
        final String Ry2 = pIU.Ry();
        final Ry Ry3 = Ry();
        vvVar.setClosedListenerKey(Ry2);
        vvVar.setBannerClickClosedListener(Ry3);
        vvVar.setBackupListener(new com.bytedance.sdk.component.adexpress.tU.zJ() { // from class: com.bytedance.sdk.openadsdk.core.zJ.LbE.2
            @Override // com.bytedance.sdk.component.adexpress.tU.zJ
            public boolean Ry(ViewGroup viewGroup, int i10) {
                try {
                    vvVar.AC();
                    if (LbE.this.zJ.OT()) {
                        ISU isu2 = new ISU(vvVar.getContext());
                        isu2.setClosedListenerKey(Ry2);
                        LbE lbE = LbE.this;
                        isu2.Ry(lbE.zJ, vvVar, lbE.QM);
                        isu2.setDislikeOuter(LbE.this.QlQ);
                        isu2.setAdInteractionListener(LbE.this.jC);
                        vvVar.setVastVideoHelper(isu2);
                        return true;
                    }
                    com.bytedance.sdk.openadsdk.core.zJ.Ry ry = new com.bytedance.sdk.openadsdk.core.zJ.Ry(vvVar.getContext());
                    ry.setClosedListenerKey(Ry2);
                    LbE lbE2 = LbE.this;
                    ry.Ry(lbE2.zJ, vvVar, lbE2.QM);
                    ry.setDislikeOuter(LbE.this.QlQ);
                    ry.setAdInteractionListener(LbE.this.jC);
                    return true;
                } catch (Exception unused) {
                    return false;
                }
            }
        });
        if (!this.ISU) {
            com.bytedance.sdk.openadsdk.core.ISU Ry4 = Ry(vvVar);
            if (Ry4 == null) {
                Ry4 = new com.bytedance.sdk.openadsdk.core.ISU(this.tU, vvVar);
                vvVar.addView(Ry4);
            }
            isu = Ry4;
            isu.setCallback(new ISU.Ry() { // from class: com.bytedance.sdk.openadsdk.core.zJ.LbE.3
                @Override // com.bytedance.sdk.openadsdk.core.ISU.Ry
                public void Ry(boolean z10) {
                    LbE.this.Ry(z10, vvVar2);
                }

                @Override // com.bytedance.sdk.openadsdk.core.ISU.Ry
                public void tU() {
                    LbE.this.Ry(isu, false, vvVar2);
                }

                @Override // com.bytedance.sdk.openadsdk.core.ISU.Ry
                public void Ry() {
                    LbE.this.zJ();
                }

                @Override // com.bytedance.sdk.openadsdk.core.ISU.Ry
                public void Ry(View view) {
                    if (LbE.this.f10965kj.compareAndSet(false, true)) {
                        LbE.this.Ry(view, vvVar, vvVar2, Ry2, Ry3);
                    }
                }
            });
        } else {
            NpP.Ry(vvVar, true, 1, new NpP.tU() { // from class: com.bytedance.sdk.openadsdk.core.zJ.LbE.4
                @Override // com.bytedance.sdk.openadsdk.utils.NpP.tU
                public void Ry(boolean z10) {
                    LbE.this.Ry(z10, vvVar2);
                }

                @Override // com.bytedance.sdk.openadsdk.utils.NpP.tU
                public void tU() {
                    LbE.this.Ry((com.bytedance.sdk.openadsdk.core.ISU) null, true, vvVar2);
                }

                @Override // com.bytedance.sdk.openadsdk.utils.NpP.tU
                public void Ry() {
                    LbE.this.zJ();
                }

                @Override // com.bytedance.sdk.openadsdk.utils.NpP.tU
                public void Ry(View view, boolean z10) {
                    if (!z10) {
                        com.bytedance.sdk.openadsdk.pIU.Ry.zJ.Ry(LbE.this.zJ, 8);
                        return;
                    }
                    com.bytedance.sdk.openadsdk.pIU.Ry.zJ.Ry(LbE.this.zJ, 4);
                    if (LbE.this.f10965kj.compareAndSet(false, true)) {
                        LbE.this.Ry(view, vvVar, vvVar2, Ry2, Ry3);
                    }
                }
            }, null);
            isu = null;
        }
        Context Ry5 = com.bytedance.sdk.component.utils.tU.Ry(vvVar);
        if (Ry5 == null) {
            Ry5 = this.tU;
        }
        QM qm2 = new QM(Ry5, vvVar2, this.yN, 2);
        qm2.Ry(vvVar);
        qm2.Ry(this);
        qm2.Ry(this.QM);
        qm2.Ry(new tU.Ry() { // from class: com.bytedance.sdk.openadsdk.core.zJ.LbE.5
            @Override // com.bytedance.sdk.openadsdk.core.tU.tU.Ry
            public void Ry(View view, int i10) {
                if (LbE.this.jC != null) {
                    LbE.this.jC.onAdClicked();
                }
            }
        });
        vvVar.setClickListener(qm2);
        com.bytedance.sdk.openadsdk.core.jC.jC jCVar = new com.bytedance.sdk.openadsdk.core.jC.jC(this.tU, vvVar2, this.yN, 2);
        jCVar.Ry((View) vvVar);
        jCVar.Ry(this);
        jCVar.Ry(new tU.Ry() { // from class: com.bytedance.sdk.openadsdk.core.zJ.LbE.6
            @Override // com.bytedance.sdk.openadsdk.core.tU.tU.Ry
            public void Ry(View view, int i10) {
                if (LbE.this.jC != null) {
                    LbE.this.jC.onAdClicked();
                }
            }
        });
        vv vvVar3 = this.fzd;
        if (vvVar3 instanceof ACI) {
            jCVar.Ry(((ACI) vvVar3).getVideoController());
        }
        jCVar.Ry(this.QM);
        vvVar.setClickCreativeListener(jCVar);
        if (this.ISU) {
            return;
        }
        isu.setNeedCheckingShow(true);
    }

    private void tU(com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        Queue<Long> queue = this.BOt;
        if (queue == null || queue.size() <= 0 || vvVar == null) {
            return;
        }
        try {
            long longValue = this.BOt.poll().longValue();
            if (longValue <= 0 || this.fzd == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(String.valueOf(System.currentTimeMillis() - longValue), vvVar, this.yN, this.fzd.getAdShowTime());
        } catch (Exception e10) {
            AC.Ry("PAGBannerAdImpl", e10.getMessage());
        }
    }

    public void tU() {
        this.zJ.Ry(SystemClock.elapsedRealtime());
        this.Ry.tU();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(boolean z10, com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        if (z10 && this.zJ.gf() && !this.zJ.mG()) {
            this.zJ.ISU(true);
            com.bytedance.sdk.openadsdk.core.model.vv vvVar2 = this.zJ;
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar2, this.yN, vvVar2.iVw());
        }
        qi.tU(new tU(z10, vvVar, this), 10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(com.bytedance.sdk.openadsdk.core.ISU isu, boolean z10, com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        tU(vvVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(View view, vv vvVar, com.bytedance.sdk.openadsdk.core.model.vv vvVar2, String str, Ry ry) {
        com.bytedance.sdk.openadsdk.core.QM.tU().Ry(str, ry);
        Queue<Long> queue = this.BOt;
        if (queue != null) {
            queue.offer(Long.valueOf(System.currentTimeMillis()));
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (vvVar != null) {
                jSONObject.put("dynamic_show_type", vvVar.getDynamicShowType());
                vvVar.Ry(jSONObject, vvVar2);
            }
            if (view != null) {
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("width", view.getWidth());
                    jSONObject2.put("height", view.getHeight());
                    jSONObject2.put("alpha", view.getAlpha());
                } catch (Throwable unused) {
                }
                jSONObject.put("root_view", jSONObject2.toString());
            }
            com.bytedance.sdk.openadsdk.LbE.zJ.Ry(vvVar2, this.yN, jSONObject);
            com.bytedance.sdk.openadsdk.pIU.Ry.zJ.Ry(vvVar2);
        } catch (JSONException unused2) {
            AC.Ry("PAGBannerAdImpl", "onShowFun json error");
        }
        PAGBannerAdWrapperListener pAGBannerAdWrapperListener = this.jC;
        if (pAGBannerAdWrapperListener != null) {
            pAGBannerAdWrapperListener.onAdShow(view, vvVar2.HVo());
        }
        if (vvVar2.fS()) {
            xD.Ry(vvVar2, view);
        }
        zJ zJVar = this.Ry;
        if (zJVar == null || zJVar.getCurView() == null) {
            return;
        }
        this.Ry.getCurView().BOt();
        this.Ry.getCurView().jC();
    }

    private com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        if (vvVar.HVo() == 4) {
            return com.bytedance.sdk.openadsdk.ACI.Ry.Ry.ISU.Ry(this.tU, vvVar, this.yN);
        }
        return null;
    }

    private com.bytedance.sdk.openadsdk.core.ISU Ry(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return null;
        }
        for (int i10 = 0; i10 < viewGroup.getChildCount(); i10++) {
            try {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt instanceof com.bytedance.sdk.openadsdk.core.ISU) {
                    return (com.bytedance.sdk.openadsdk.core.ISU) childAt;
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public Ry Ry() {
        return new Ry() { // from class: com.bytedance.sdk.openadsdk.core.zJ.LbE.7
            @Override // com.bytedance.sdk.openadsdk.core.zJ.LbE.Ry
            public void Ry() {
                int width = LbE.this.fzd.getWidth();
                int height = LbE.this.fzd.getHeight();
                View Ry2 = Ry(((double) height) >= Math.floor((((double) width) * 450.0d) / 600.0d));
                LbE.this.fzd.fzd();
                LbE.this.fzd.removeAllViews();
                LbE.this.fzd.addView(Ry2, new ViewGroup.LayoutParams(width, height));
                LbE.this.fzd.setClickCreativeListener(null);
                LbE.this.fzd.setClickListener(null);
                if (LbE.this.jC != null) {
                    LbE.this.jC.onAdDismissed();
                }
                LbE.this.pjf = true;
            }

            private View Ry(boolean z10) {
                com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(LbE.this.tU);
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                zJVar.setBackgroundColor(-1);
                zJVar.setLayoutParams(layoutParams);
                View view = new View(LbE.this.tU);
                ViewGroup.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                view.setAlpha(0.3f);
                view.setBackgroundColor(Color.parseColor("#F3F7F8"));
                zJVar.addView(view, layoutParams2);
                com.bytedance.sdk.openadsdk.core.QlQ.zJ zJVar2 = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(LbE.this.tU);
                ViewGroup.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-1, -1);
                if (z10) {
                    zJVar2.setBackground(com.bytedance.sdk.component.utils.vv.zJ(LbE.this.tU, "tt_ad_closed_background_300_250"));
                } else {
                    zJVar2.setBackground(com.bytedance.sdk.component.utils.vv.zJ(LbE.this.tU, "tt_ad_closed_background_320_50"));
                }
                zJVar.addView(zJVar2, layoutParams3);
                com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(LbE.this.tU);
                lbE.setId(520093739);
                FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
                if (z10) {
                    int zJ = uV.zJ(LbE.this.tU, 16.0f);
                    layoutParams4.width = uV.zJ(LbE.this.tU, 77.0f);
                    layoutParams4.height = uV.zJ(LbE.this.tU, 14.0f);
                    layoutParams4.leftMargin = zJ;
                    layoutParams4.topMargin = zJ;
                } else {
                    int zJ2 = uV.zJ(LbE.this.tU, 8.0f);
                    layoutParams4.width = uV.zJ(LbE.this.tU, 45.0f);
                    layoutParams4.height = uV.zJ(LbE.this.tU, 8.18f);
                    layoutParams4.leftMargin = zJ2;
                    layoutParams4.topMargin = zJ2;
                }
                lbE.setImageResource(com.bytedance.sdk.component.utils.vv.LbE(LbE.this.tU, "tt_ad_closed_logo_red"));
                zJVar2.addView(lbE, layoutParams4);
                com.bytedance.sdk.openadsdk.core.QlQ.jC jCVar = new com.bytedance.sdk.openadsdk.core.QlQ.jC(LbE.this.tU);
                FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
                layoutParams5.gravity = 17;
                jCVar.setAlpha(0.5f);
                jCVar.setLines(1);
                jCVar.setText(com.bytedance.sdk.component.utils.vv.Ry(LbE.this.tU, "tt_ad_is_closed"));
                if (z10) {
                    jCVar.setTextSize(18.0f);
                } else {
                    jCVar.setTextSize(12.0f);
                }
                zJVar2.addView(jCVar, layoutParams5);
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.zJ.LbE.7.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        LbE lbE2 = LbE.this;
                        TTWebsiteActivity.Ry(lbE2.tU, lbE2.zJ, lbE2.yN);
                    }
                };
                lbE.setOnClickListener(onClickListener);
                jCVar.setOnClickListener(onClickListener);
                return zJVar;
            }
        };
    }
}
