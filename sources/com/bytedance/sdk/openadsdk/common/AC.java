package com.bytedance.sdk.openadsdk.common;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.utils.utO;
import com.bytedance.sdk.openadsdk.utils.xD;
import i4.a;
/* loaded from: classes.dex */
public class AC extends com.bytedance.sdk.openadsdk.core.QlQ.zJ {
    private com.bytedance.sdk.openadsdk.core.QlQ.LbE ISU;
    private Runnable KN;
    private long LbE;
    private Runnable QlQ;
    protected jOT Ry;
    private int jC;
    protected boolean tU;
    private int zJ;

    public AC(Context context) {
        super(context);
        this.LbE = 10L;
        this.tU = true;
        this.jC = 1;
        zJ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tU(int i10) {
        jOT jot = this.Ry;
        if (jot != null) {
            jot.Ry(i10);
        }
        if (i10 == 100 && this.tU) {
            tU();
        }
    }

    private void zJ() {
        setBackgroundColor(Color.parseColor("#2E2E2E"));
        setVisibility(8);
    }

    public jOT getLoadingStyle() {
        return this.Ry;
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        zJ(configuration.orientation);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.QlQ;
        if (runnable != null) {
            removeCallbacks(runnable);
            this.QlQ = null;
        }
    }

    private void zJ(int i10) {
        if (this.jC != i10) {
            this.jC = i10;
            com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE = this.ISU;
            if (lbE != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) lbE.getLayoutParams();
                if (this.jC == 1) {
                    marginLayoutParams.width = uV.zJ(getContext(), 64.0f);
                    marginLayoutParams.height = uV.zJ(getContext(), 24.0f);
                    marginLayoutParams.bottomMargin = uV.zJ(getContext(), 60.0f);
                } else {
                    marginLayoutParams.width = uV.zJ(getContext(), 41.0f);
                    marginLayoutParams.height = uV.zJ(getContext(), 15.0f);
                    marginLayoutParams.bottomMargin = uV.zJ(getContext(), 24.0f);
                }
                this.ISU.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public void Ry(final vv vvVar) {
        com.bytedance.sdk.openadsdk.core.model.ACI BOt;
        if (vvVar != null && (BOt = vvVar.BOt()) != null) {
            this.LbE = BOt.Ry();
        }
        jOT jot = new jOT(getContext());
        this.Ry = jot;
        View Ry = jot.Ry();
        if (Ry.getParent() instanceof ViewGroup) {
            ((ViewGroup) Ry.getParent()).removeView(Ry);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        Ry.setLayoutParams(layoutParams);
        if (vvVar != null) {
            boolean FQj = vvVar.FQj();
            com.bytedance.sdk.openadsdk.core.widget.FtF tU = this.Ry.tU();
            if (tU != null) {
                if (FQj) {
                    tU.setVisibility(8);
                } else {
                    com.bytedance.sdk.openadsdk.core.model.kj FBi = (vvVar.FBi() == null || TextUtils.isEmpty(vvVar.FBi().Ry())) ? null : vvVar.FBi();
                    if (FBi != null && !TextUtils.isEmpty(FBi.Ry())) {
                        try {
                            com.bytedance.sdk.openadsdk.QM.LbE.Ry(FBi).Ry(new com.bytedance.sdk.openadsdk.QM.tU(vvVar, FBi.Ry(), new utO(tU)));
                        } catch (Throwable unused) {
                        }
                    }
                    tU.setVisibility(8);
                }
            }
            com.bytedance.sdk.openadsdk.core.QlQ.jC zJ = this.Ry.zJ();
            if (zJ != null) {
                if (FQj) {
                    zJ.setText("Loading");
                } else if (!TextUtils.isEmpty(vvVar.ka())) {
                    zJ.setText(vvVar.ka());
                } else {
                    zJ.setVisibility(8);
                }
            }
        }
        addView(Ry);
        com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(getContext());
        this.ISU = lbE;
        lbE.setImageDrawable(com.bytedance.sdk.component.utils.vv.zJ(getContext(), "tt_ad_logo_big"));
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(uV.zJ(getContext(), 64.0f), uV.zJ(getContext(), 24.0f));
        layoutParams2.bottomMargin = uV.zJ(getContext(), 60.0f);
        layoutParams2.gravity = 81;
        this.ISU.setLayoutParams(layoutParams2);
        addView(this.ISU);
        this.ISU.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.common.AC.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Context context = AC.this.getContext();
                vv vvVar2 = vvVar;
                TTWebsiteActivity.Ry(context, vvVar2, xD.Ry(vvVar2));
            }
        });
        zJ(getResources().getConfiguration().orientation);
    }

    public void tU() {
        this.zJ = 0;
        jOT jot = this.Ry;
        if (jot != null) {
            removeView(jot.Ry);
            this.Ry.LbE();
        }
        setVisibility(8);
        this.Ry = null;
        Runnable runnable = this.QlQ;
        if (runnable != null) {
            removeCallbacks(runnable);
        }
        Runnable runnable2 = this.KN;
        if (runnable2 != null) {
            removeCallbacks(runnable2);
        }
        this.KN = null;
        this.QlQ = null;
    }

    public void Ry() {
        post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.AC.2
            @Override // java.lang.Runnable
            public void run() {
                AC ac2 = AC.this;
                if (ac2.Ry != null) {
                    ac2.setVisibility(0);
                }
            }
        });
        if (this.QlQ == null) {
            this.QlQ = new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.AC.3
                @Override // java.lang.Runnable
                public void run() {
                    AC.this.tU();
                }
            };
        }
        postDelayed(this.QlQ, this.LbE * 1000);
    }

    public void Ry(int i10) {
        if (i10 == 100 || Math.abs(i10 - this.zJ) >= 7) {
            this.zJ = i10;
            if (a.a()) {
                tU(this.zJ);
                return;
            }
            if (this.KN == null) {
                this.KN = new Runnable() { // from class: com.bytedance.sdk.openadsdk.common.AC.4
                    @Override // java.lang.Runnable
                    public void run() {
                        AC ac2 = AC.this;
                        ac2.tU(ac2.zJ);
                    }
                };
            }
            post(this.KN);
        }
    }
}
