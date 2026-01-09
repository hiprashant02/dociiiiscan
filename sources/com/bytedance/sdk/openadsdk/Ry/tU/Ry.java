package com.bytedance.sdk.openadsdk.Ry.tU;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.ApmHelper;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGImageItem;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoAdListener;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGVideoMediaView;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.jC.ACI;
import com.bytedance.sdk.openadsdk.core.jC.QM;
import com.bytedance.sdk.openadsdk.core.jC.vv;
import com.bytedance.sdk.openadsdk.core.model.kj;
import com.bytedance.sdk.openadsdk.core.settings.pjf;
import com.bytedance.sdk.openadsdk.core.tU.zJ;
import com.bytedance.sdk.openadsdk.utils.uV;
import java.lang.ref.WeakReference;
import java.util.List;
/* loaded from: classes.dex */
public class Ry {
    private com.bytedance.sdk.openadsdk.core.tU.tU AC;
    private PAGMediaView BOt;
    private com.bytedance.sdk.openadsdk.Ry.tU.Ry.zJ ISU;
    private tU KN;
    private boolean LbE;
    private vv QM;
    private WeakReference<com.bytedance.sdk.openadsdk.core.yN.tU.KN> QlQ;
    protected final com.bytedance.sdk.openadsdk.core.model.vv Ry;
    private WeakReference<com.bytedance.sdk.openadsdk.core.AC.KN> fzd;
    private PAGMediaView jC;
    private com.bytedance.sdk.openadsdk.core.tU.Ry jOT;
    private final Context tU;
    private boolean yN = false;
    private final String zJ;

    public Ry(Context context, com.bytedance.sdk.openadsdk.core.model.vv vvVar, String str) {
        this.tU = context;
        this.Ry = vvVar;
        this.zJ = str;
    }

    private PAGMediaView fzd() {
        if (com.bytedance.sdk.openadsdk.core.model.vv.QlQ(this.Ry)) {
            com.bytedance.sdk.openadsdk.Ry.tU.Ry.zJ zJVar = this.ISU;
            if (zJVar != null && (zJVar instanceof com.bytedance.sdk.openadsdk.Ry.tU.Ry.tU)) {
                ACI aci = (ACI) zJVar.LbE();
                aci.setTag(520093762, Boolean.TRUE);
                if (!this.yN) {
                    this.ISU.QlQ();
                }
                this.yN = true;
                return Ry(aci);
            }
            return null;
        }
        com.bytedance.sdk.openadsdk.Ry.tU.Ry.zJ zJVar2 = this.ISU;
        if (zJVar2 != null) {
            vv LbE = zJVar2.LbE();
            LbE.setTag(520093762, Boolean.TRUE);
            if (!this.yN) {
                this.ISU.QlQ();
            }
            this.yN = true;
            return Ry(LbE);
        }
        return null;
    }

    public void AC() {
        Context context = this.tU;
        if (context != null) {
            TTWebsiteActivity.Ry(context, this.Ry, this.zJ);
        }
    }

    public View BOt() {
        if (FtF.Ry() == null) {
            AC.Ry("TTNativeAdImpl", "getAdLogoView mContext == null");
            return null;
        }
        ImageView imageView = new ImageView(FtF.Ry());
        imageView.setImageResource(com.bytedance.sdk.component.utils.vv.LbE(FtF.Ry(), "tt_ad_logo_new"));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.Ry.tU.Ry.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Ry.this.AC();
            }
        });
        return imageView;
    }

    public PAGMediaView ISU() {
        PAGMediaView QM;
        com.bytedance.sdk.openadsdk.utils.tU.Ry(this.Ry);
        if (this.Ry.qv() == 2) {
            QM = fzd();
            Ry(QM);
        } else {
            QM = QM();
        }
        if (QM != null) {
            QM.setMrcTrackerKey(com.bytedance.sdk.openadsdk.pIU.tU.QlQ.tU(this.Ry));
        } else {
            QM = new PAGMediaView(this.tU) { // from class: com.bytedance.sdk.openadsdk.Ry.tU.Ry.1
                @Override // android.view.ViewGroup, android.view.View
                protected void onAttachedToWindow() {
                    super.onAttachedToWindow();
                    com.bytedance.sdk.openadsdk.utils.zJ.Ry(this, Ry.this.Ry);
                }
            };
        }
        if (QM instanceof PAGVideoMediaView) {
            ((PAGVideoMediaView) QM).setMaterialMeta(this.Ry);
        }
        this.BOt = QM;
        return QM;
    }

    public String KN() {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.Ry;
        if (vvVar != null) {
            return vvVar.sI();
        }
        return null;
    }

    public String LbE() {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.Ry;
        if (vvVar != null) {
            return Ry(vvVar);
        }
        return null;
    }

    public PAGMediaView QM() {
        if (com.bytedance.sdk.openadsdk.core.model.vv.QlQ(this.Ry)) {
            tU tUVar = this.KN;
            if (tUVar != null) {
                View QlQ = tUVar.QlQ();
                if (QlQ != null) {
                    if (QlQ.getParent() instanceof ViewGroup) {
                        ((ViewGroup) QlQ.getParent()).removeView(QlQ);
                    }
                    PAGMediaView pAGMediaView = this.jC;
                    if (pAGMediaView != null) {
                        pAGMediaView.setOnClickListener(null);
                        this.jC.setOnTouchListener(null);
                    }
                    PAGVideoMediaView pAGVideoMediaView = new PAGVideoMediaView(this.tU, QlQ, this);
                    pAGVideoMediaView.setTag(520093762, Boolean.TRUE);
                    if (this.jOT != null && pjf.vIB().LbE(String.valueOf(this.Ry.UMT()))) {
                        pAGVideoMediaView.setOnClickListener(this.jOT);
                        pAGVideoMediaView.setOnTouchListener(this.jOT);
                    } else {
                        com.bytedance.sdk.openadsdk.core.tU.zJ zJVar = new com.bytedance.sdk.openadsdk.core.tU.zJ() { // from class: com.bytedance.sdk.openadsdk.Ry.tU.Ry.2
                            /* JADX INFO: Access modifiers changed from: protected */
                            @Override // com.bytedance.sdk.openadsdk.core.tU.zJ
                            public void Ry(View view, float f10, float f11, float f12, float f13, SparseArray<zJ.Ry> sparseArray, boolean z10) {
                                try {
                                    ((PAGVideoMediaView) view).handleInterruptVideo();
                                } catch (Exception unused) {
                                }
                            }
                        };
                        pAGVideoMediaView.setOnClickListener(zJVar);
                        pAGVideoMediaView.setOnTouchListener(zJVar);
                    }
                    this.jC = pAGVideoMediaView;
                    pAGVideoMediaView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                    return pAGVideoMediaView;
                }
                ApmHelper.reportCustomError("adVideoView null", "getMediaView return null", new RuntimeException());
                return null;
            }
            ApmHelper.reportCustomError("mPAGFeedVideoAdImpl null", "getMediaView return null", new RuntimeException());
            return null;
        }
        List<kj> fEc = this.Ry.fEc();
        if (fEc != null && !fEc.isEmpty()) {
            ImageView imageView = new ImageView(this.tU);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            kj kjVar = fEc.get(0);
            if (kjVar != null) {
                com.bytedance.sdk.openadsdk.QM.LbE.Ry(kjVar).zJ(2).Ry(com.bytedance.sdk.openadsdk.QM.zJ.Ry(this.Ry, kjVar.Ry(), imageView));
            }
            PAGMediaView Ry = Ry(imageView);
            if (this.jOT != null && pjf.vIB().LbE(String.valueOf(this.Ry.UMT()))) {
                Ry.setOnClickListener(this.jOT);
                Ry.setOnTouchListener(this.jOT);
            } else {
                Ry.setOnClickListener(null);
                Ry.setOnTouchListener(null);
            }
            Ry.setTag(520093762, Boolean.TRUE);
            PAGMediaView pAGMediaView2 = this.jC;
            if (pAGMediaView2 != null) {
                pAGMediaView2.setOnClickListener(null);
                this.jC.setOnTouchListener(null);
            }
            this.jC = Ry;
            return Ry;
        }
        ApmHelper.reportCustomError("images empty", "getMediaView return null", new RuntimeException());
        return null;
    }

    public String QlQ() {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.Ry;
        if (vvVar != null) {
            return tU(vvVar);
        }
        return null;
    }

    public void Ry(tU tUVar) {
        this.KN = tUVar;
    }

    public PAGMediaView jC() {
        return this.BOt;
    }

    public View jOT() {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar;
        if (FtF.Ry() != null && (vvVar = this.Ry) != null) {
            if (!vvVar.OT() || !this.Ry.QM()) {
                return null;
            }
            ImageView imageView = new ImageView(FtF.Ry());
            com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry((int) uV.Ry(FtF.Ry(), 14.0f, true), imageView, this.Ry);
            return imageView;
        }
        AC.Ry("TTNativeAdImpl", "getAdChoicesView mContext == null");
        return null;
    }

    public vv tU() {
        return this.QM;
    }

    public void yN() {
        com.bytedance.sdk.openadsdk.core.AC.KN kn2;
        WeakReference<com.bytedance.sdk.openadsdk.core.AC.KN> weakReference = this.fzd;
        if (weakReference != null && (kn2 = weakReference.get()) != null) {
            kn2.Ry(13);
        }
    }

    public PAGImageItem zJ() {
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.Ry;
        if (vvVar != null && vvVar.FBi() != null) {
            return new PAGImageItem(this.Ry.FBi().zJ(), this.Ry.FBi().tU(), this.Ry.FBi().Ry(), (float) this.Ry.FBi().LbE());
        }
        return null;
    }

    private String tU(com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        if (TextUtils.isEmpty(vvVar.ka())) {
            return !TextUtils.isEmpty(vvVar.OgT()) ? vvVar.OgT() : "";
        }
        return vvVar.ka();
    }

    public void Ry(com.bytedance.sdk.openadsdk.Ry.tU.Ry.zJ zJVar) {
        this.ISU = zJVar;
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.yN.tU.KN kn2) {
        this.QlQ = new WeakReference<>(kn2);
    }

    public void Ry(boolean z10) {
        this.LbE = z10;
    }

    public PAGMediaView Ry() {
        return this.jC;
    }

    private zJ tU(final PAGVideoAdListener pAGVideoAdListener) {
        return new zJ() { // from class: com.bytedance.sdk.openadsdk.Ry.tU.Ry.5
            @Override // com.bytedance.sdk.openadsdk.Ry.tU.zJ
            public void Ry(int i10, int i11) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoError();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.Ry.tU.zJ
            public void tU(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPaused();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.Ry.tU.zJ
            public void zJ(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdComplete();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.Ry.tU.zJ
            public void Ry(PAGNativeAd pAGNativeAd) {
                PAGVideoAdListener pAGVideoAdListener2 = pAGVideoAdListener;
                if (pAGVideoAdListener2 != null) {
                    pAGVideoAdListener2.onVideoAdPlay();
                }
            }
        };
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.tU.Ry ry) {
        this.jOT = ry;
    }

    private String Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar) {
        if (vvVar.XXD() != null && !TextUtils.isEmpty(vvVar.XXD().tU())) {
            return vvVar.XXD().tU();
        }
        if (TextUtils.isEmpty(vvVar.Fyd())) {
            return !TextUtils.isEmpty(vvVar.ka()) ? vvVar.ka() : "";
        }
        return vvVar.Fyd();
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.tU.tU tUVar) {
        this.AC = tUVar;
    }

    private void Ry(PAGMediaView pAGMediaView) {
        if (pAGMediaView == null) {
            return;
        }
        try {
            pAGMediaView.setBackgroundColor(-16777216);
        } catch (Exception unused) {
        }
    }

    private PAGMediaView Ry(final View view) {
        int i10;
        if (view == null) {
            return null;
        }
        if (view.getParent() instanceof ViewGroup) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
        vv vvVar = this.QM;
        if (vvVar != null) {
            vvVar.setClickListener(null);
            this.QM.setClickCreativeListener(null);
        }
        com.bytedance.sdk.openadsdk.core.tU.tU tUVar = this.AC;
        if (tUVar != null && (tUVar instanceof QM) && (view instanceof vv)) {
            ((vv) view).setClickListener((QM) tUVar);
        }
        com.bytedance.sdk.openadsdk.core.tU.Ry ry = this.jOT;
        if (ry != null && (ry instanceof com.bytedance.sdk.openadsdk.core.jC.jC) && (view instanceof vv)) {
            ((vv) view).setClickCreativeListener((com.bytedance.sdk.openadsdk.core.jC.jC) ry);
        }
        PAGMediaView pAGMediaView = new PAGMediaView(this.tU) { // from class: com.bytedance.sdk.openadsdk.Ry.tU.Ry.3
            private void Ry(boolean z10) {
                int i11;
                Integer num = this.Ry;
                if (num != null) {
                    com.bytedance.sdk.openadsdk.pIU.tU.tU Ry = com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(num);
                    if (z10) {
                        i11 = 4;
                    } else {
                        i11 = 8;
                    }
                    com.bytedance.sdk.openadsdk.pIU.tU.QlQ.Ry(Ry, i11);
                }
                com.bytedance.sdk.openadsdk.core.model.vv vvVar2 = Ry.this.Ry;
                if (vvVar2 != null) {
                    com.bytedance.sdk.openadsdk.pIU.Ry.zJ.Ry(vvVar2, z10);
                }
            }

            @Override // android.view.ViewGroup, android.view.View
            protected void onAttachedToWindow() {
                super.onAttachedToWindow();
                com.bytedance.sdk.openadsdk.utils.zJ.Ry(this, Ry.this.Ry);
            }

            @Override // android.view.View
            public void onWindowFocusChanged(boolean z10) {
                super.onWindowFocusChanged(z10);
                if (!(view instanceof vv)) {
                    Ry(z10);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView
            public void setVideoAdListener(PAGVideoAdListener pAGVideoAdListener) {
                super.setVideoAdListener(pAGVideoAdListener);
                Ry.this.Ry(pAGVideoAdListener);
            }
        };
        int i11 = -1;
        pAGMediaView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            i11 = layoutParams.width;
            i10 = layoutParams.height;
        } else {
            i10 = -1;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(i11, i10);
        layoutParams2.gravity = 17;
        pAGMediaView.addView(view, layoutParams2);
        if (view instanceof vv) {
            this.QM = (vv) view;
        }
        return pAGMediaView;
    }

    public void Ry(PAGVideoAdListener pAGVideoAdListener) {
        com.bytedance.sdk.openadsdk.Ry.tU.Ry.zJ zJVar;
        if (this.Ry.qv() == 2 && com.bytedance.sdk.openadsdk.core.model.vv.QlQ(this.Ry) && (zJVar = this.ISU) != null && (zJVar instanceof com.bytedance.sdk.openadsdk.Ry.tU.Ry.tU)) {
            ACI aci = (ACI) zJVar.LbE();
            if (aci != null) {
                aci.setVideoAdListener(tU(pAGVideoAdListener));
                return;
            }
            return;
        }
        tU tUVar = this.KN;
        if (tUVar != null) {
            tUVar.Ry(tU(pAGVideoAdListener));
        }
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.AC.KN kn2) {
        this.fzd = new WeakReference<>(kn2);
    }
}
