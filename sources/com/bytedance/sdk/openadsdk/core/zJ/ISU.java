package com.bytedance.sdk.openadsdk.core.zJ;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.TTDislikeDialogAbstract;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.api.banner.PAGBannerAdWrapperListener;
import com.bytedance.sdk.openadsdk.core.jC.FtF;
import com.bytedance.sdk.openadsdk.core.jC.vv;
import com.bytedance.sdk.openadsdk.core.model.fzd;
import com.bytedance.sdk.openadsdk.core.widget.AC;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.yN.tU.KN;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.ArrayList;
import y3.c;
/* loaded from: classes.dex */
public class ISU extends com.bytedance.sdk.openadsdk.core.jC.Ry implements c.a, c.d {
    private long ACI;
    private String FtF;
    public boolean Ry;
    private com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN fzd;

    /* renamed from: kj  reason: collision with root package name */
    private com.bytedance.sdk.openadsdk.core.yN.tU.KN f10964kj;
    private ImageView pjf;
    private PAGBannerAdWrapperListener vv;
    private vv yN;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class Ry {
        public com.bytedance.sdk.openadsdk.core.QlQ.LbE KN;
        public com.bytedance.sdk.openadsdk.core.QlQ.LbE LbE;
        public PAGLogoView QlQ;
        public FrameLayout Ry;
        public AC tU;
        public com.bytedance.sdk.openadsdk.core.QlQ.LbE zJ;

        private Ry() {
        }
    }

    public ISU(Context context) {
        super(context);
        this.Ry = true;
        this.tU = context;
    }

    public long getVideoProgress() {
        return this.ACI;
    }

    @Override // y3.c.d
    public void i_() {
        ImageView imageView = this.pjf;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    public void setAdInteractionListener(PAGBannerAdWrapperListener pAGBannerAdWrapperListener) {
        this.vv = pAGBannerAdWrapperListener;
    }

    public void setClosedListenerKey(String str) {
        this.FtF = str;
    }

    private void QlQ() {
        FtF Ry2 = com.bytedance.sdk.openadsdk.core.zJ.Ry.Ry(this.yN.getExpectExpressWidth(), this.yN.getExpectExpressHeight());
        if (this.yN.getExpectExpressWidth() > 0 && this.yN.getExpectExpressHeight() > 0) {
            this.ISU = uV.zJ(this.tU, this.yN.getExpectExpressWidth());
            this.jC = uV.zJ(this.tU, this.yN.getExpectExpressHeight());
        } else {
            int zJ = uV.zJ(this.tU);
            this.ISU = zJ;
            this.jC = Float.valueOf(zJ / Ry2.tU).intValue();
        }
        int i10 = this.ISU;
        if (i10 > 0 && i10 > uV.zJ(this.tU)) {
            float zJ2 = uV.zJ(this.tU) / this.ISU;
            this.ISU = uV.zJ(this.tU);
            this.jC = Float.valueOf(this.jC * zJ2).intValue();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(this.ISU, this.jC);
        }
        layoutParams.width = this.ISU;
        layoutParams.height = this.jC;
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            ((FrameLayout.LayoutParams) layoutParams).gravity = 17;
        }
        setLayoutParams(layoutParams);
        Ry(Ry2);
    }

    private Ry tU(FtF ftF) {
        Ry ry = new Ry();
        ry.Ry = new FrameLayout(this.tU);
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
        layoutParams.width = -1;
        layoutParams.height = -1;
        ry.Ry.setLayoutParams(layoutParams);
        ry.tU = new AC(this.tU);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -1);
        layoutParams2.gravity = 17;
        ry.tU.setLayoutParams(layoutParams2);
        ry.Ry.addView(ry.tU);
        int zJ = uV.zJ(this.tU, 28.0f);
        int zJ2 = uV.zJ(this.tU, 12.0f);
        int zJ3 = uV.zJ(this.tU, 2.25f);
        int zJ4 = uV.zJ(this.tU, 5.0f);
        if (ftF != null && ftF.Ry == 1) {
            zJ = zJ2;
        }
        if (ftF == null || ftF.Ry != 1) {
            zJ3 = zJ4;
        }
        com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(getContext());
        ry.zJ = lbE;
        lbE.setPadding(zJ3, zJ3, zJ3, zJ3);
        ry.zJ.setBackground(com.bytedance.sdk.openadsdk.core.widget.LbE.Ry());
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(zJ, zJ);
        layoutParams3.setMargins(zJ4, zJ4, zJ4, zJ4);
        ry.zJ.setScaleType(ImageView.ScaleType.FIT_CENTER);
        ry.zJ.setImageDrawable(com.bytedance.sdk.component.utils.vv.zJ(getContext(), "tt_reward_full_mute"));
        ry.zJ.setLayoutParams(layoutParams3);
        ry.Ry.addView(ry.zJ);
        if (ftF != null && ftF.Ry == 1) {
            ry.LbE = com.bytedance.sdk.openadsdk.core.widget.ISU.Ry(getContext());
        } else {
            ry.LbE = com.bytedance.sdk.openadsdk.core.widget.ISU.tU(getContext());
        }
        ry.LbE.setId(520093697);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams4.gravity = 8388613;
        layoutParams4.setMargins(zJ4, zJ4, zJ4, zJ4);
        ry.LbE.setLayoutParams(layoutParams4);
        ry.Ry.addView(ry.LbE);
        ry.QlQ = new PAGLogoView(this.tU);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams5.gravity = 8388691;
        layoutParams5.setMargins(zJ4, zJ4, zJ4, zJ4);
        ry.QlQ.setLayoutParams(layoutParams5);
        ry.Ry.addView(ry.QlQ);
        ry.KN = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(this.tU);
        int zJ5 = uV.zJ(this.tU, 11.0f);
        FrameLayout.LayoutParams layoutParams6 = new FrameLayout.LayoutParams(zJ5, zJ5);
        layoutParams6.gravity = 8388693;
        layoutParams6.rightMargin = zJ4;
        layoutParams6.bottomMargin = zJ4;
        ry.KN.setVisibility(8);
        ry.KN.setScaleType(ImageView.ScaleType.FIT_CENTER);
        ry.KN.setLayoutParams(layoutParams6);
        ry.Ry.addView(ry.KN);
        return ry;
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.Ry
    protected void Ry(View view, int i10, fzd fzdVar) {
        vv vvVar = this.yN;
        if (vvVar != null) {
            vvVar.Ry(view, i10, fzdVar);
            com.bytedance.sdk.openadsdk.core.yN.tU.KN kn2 = this.f10964kj;
            if (kn2 == null || !(kn2.getNativeVideoController() instanceof com.bytedance.sdk.openadsdk.core.yN.tU.zJ)) {
                return;
            }
            ((com.bytedance.sdk.openadsdk.core.yN.tU.zJ) this.f10964kj.getNativeVideoController()).MSB();
        }
    }

    public void Ry(com.bytedance.sdk.openadsdk.core.model.vv vvVar, vv vvVar2, com.bytedance.sdk.openadsdk.ACI.Ry.Ry.KN kn2) {
        setBackgroundColor(-16777216);
        this.zJ = vvVar;
        this.yN = vvVar2;
        this.fzd = kn2;
        this.KN = "banner_ad";
        vvVar2.addView(this, new ViewGroup.LayoutParams(-2, -2));
        QlQ();
    }

    private void Ry(FtF ftF) {
        View view;
        com.bytedance.sdk.openadsdk.core.model.vv vvVar = this.zJ;
        if (vvVar != null) {
            int wJ = vvVar.wJ();
            Ry tU = tU(ftF);
            if (tU == null || (view = tU.Ry) == null) {
                return;
            }
            addView(view);
            com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE = tU.LbE;
            PAGLogoView pAGLogoView = tU.QlQ;
            com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE2 = tU.KN;
            if (lbE2 != null && this.zJ.QM()) {
                uV.Ry((View) lbE2, 0);
                com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry((int) uV.Ry(com.bytedance.sdk.openadsdk.core.FtF.Ry(), 11.0f, true), lbE2, this.zJ);
            }
            this.pjf = tU.zJ;
            com.bytedance.sdk.openadsdk.core.yN.tU.KN videoView = getVideoView();
            if (videoView instanceof com.bytedance.sdk.openadsdk.core.yN.tU.KN) {
                this.f10964kj = videoView;
                videoView.setVideoAdLoadListener(this);
                this.f10964kj.setVideoAdInteractionListener(this);
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Pair(lbE, FriendlyObstructionPurpose.CLOSE_AD));
                FriendlyObstructionPurpose friendlyObstructionPurpose = FriendlyObstructionPurpose.OTHER;
                arrayList.add(new Pair(pAGLogoView, friendlyObstructionPurpose));
                arrayList.add(new Pair(lbE2, friendlyObstructionPurpose));
                arrayList.add(new Pair(this.pjf, FriendlyObstructionPurpose.VIDEO_CONTROLS));
                this.f10964kj.Ry(arrayList);
                this.f10964kj.setAdCreativeClickListener(new KN.Ry() { // from class: com.bytedance.sdk.openadsdk.core.zJ.ISU.1
                    @Override // com.bytedance.sdk.openadsdk.core.yN.tU.KN.Ry
                    public void Ry(View view2, int i10) {
                        if (ISU.this.vv != null) {
                            ISU.this.vv.onAdClicked();
                        }
                    }
                });
            }
            if (pAGLogoView != null) {
                pAGLogoView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.zJ.ISU.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        TTWebsiteActivity.Ry(((com.bytedance.sdk.openadsdk.core.jC.Ry) ISU.this).tU, ((com.bytedance.sdk.openadsdk.core.jC.Ry) ISU.this).zJ, ((com.bytedance.sdk.openadsdk.core.jC.Ry) ISU.this).KN);
                    }
                });
            }
            if (lbE != null) {
                lbE.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.zJ.ISU.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        ISU.this.Ry();
                    }
                });
                vv vvVar2 = this.yN;
                if (vvVar2 != null) {
                    if (vvVar2.getClickListener() != null) {
                        this.yN.getClickListener().tU(lbE);
                    }
                    if (this.yN.getClickCreativeListener() != null) {
                        this.yN.getClickCreativeListener().tU(lbE);
                    }
                }
            }
            ImageView imageView = this.pjf;
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.zJ.ISU.4
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view2) {
                        Drawable zJ;
                        if (ISU.this.f10964kj != null) {
                            boolean z10 = !ISU.this.f10964kj.QM();
                            ISU isu = ISU.this;
                            if (z10) {
                                zJ = com.bytedance.sdk.component.utils.vv.zJ(isu.getContext(), "tt_reward_full_mute");
                            } else {
                                zJ = com.bytedance.sdk.component.utils.vv.zJ(isu.getContext(), "tt_reward_full_unmute");
                            }
                            ISU.this.f10964kj.setIsQuiet(z10);
                            ISU.this.pjf.setImageDrawable(zJ);
                            if (((com.bytedance.sdk.openadsdk.core.jC.Ry) ISU.this).zJ != null && ((com.bytedance.sdk.openadsdk.core.jC.Ry) ISU.this).zJ.Sp() != null && ((com.bytedance.sdk.openadsdk.core.jC.Ry) ISU.this).zJ.Sp().Ry() != null) {
                                if (z10) {
                                    ((com.bytedance.sdk.openadsdk.core.jC.Ry) ISU.this).zJ.Sp().Ry().jC(ISU.this.ACI);
                                } else {
                                    ((com.bytedance.sdk.openadsdk.core.jC.Ry) ISU.this).zJ.Sp().Ry().QM(ISU.this.ACI);
                                }
                            }
                        }
                    }
                });
            }
            AC ac2 = tU.tU;
            com.bytedance.sdk.openadsdk.core.model.vv vvVar3 = this.zJ;
            if (vvVar3 != null && vvVar3.Sp() != null && ac2 != null) {
                int AC = this.zJ.Sp().AC();
                float yN = this.zJ.Sp().yN();
                if (AC > 0 && yN > 0.0f) {
                    ac2.setRatio(AC / yN);
                } else if (wJ == 15) {
                    ac2.setRatio(0.5625f);
                } else if (wJ == 5) {
                    ac2.setRatio(1.7777778f);
                } else {
                    ac2.setRatio(1.0f);
                }
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            if (videoView != null && ac2 != null) {
                ac2.addView(videoView, layoutParams);
                videoView.setTag(520093762, Boolean.TRUE);
            }
            Ry((View) videoView, true);
            Ry((View) this, true);
            Ry(ac2);
        }
    }

    @Override // y3.c.d
    public void d_() {
    }

    @Override // y3.c.d
    public void g_() {
    }

    @Override // y3.c.d
    public void h_() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.jC.Ry
    public void Ry() {
        TTDislikeDialogAbstract tTDislikeDialogAbstract = this.QlQ;
        if (tTDislikeDialogAbstract != null) {
            tTDislikeDialogAbstract.show();
            return;
        }
        com.bytedance.sdk.openadsdk.zJ.zJ zJVar = this.LbE;
        if (zJVar != null) {
            zJVar.Ry();
        } else {
            TTDelegateActivity.Ry(this.zJ, this.FtF);
        }
    }

    @Override // y3.c.a
    public void Ry(int i10, int i11) {
        ImageView imageView = this.pjf;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }

    @Override // y3.c.d
    public void Ry(long j10, long j11) {
        this.ACI = j10;
    }
}
