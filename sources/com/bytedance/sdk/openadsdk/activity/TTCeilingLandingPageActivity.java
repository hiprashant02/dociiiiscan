package com.bytedance.sdk.openadsdk.activity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebView;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.box.androidsdk.content.models.BoxEvent;
import com.bytedance.sdk.openadsdk.LbE.jOT;
import com.bytedance.sdk.openadsdk.core.fzd;
import com.bytedance.sdk.openadsdk.core.iy;
import com.bytedance.sdk.openadsdk.core.model.pjf;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.qv;
import com.bytedance.sdk.openadsdk.core.widget.ISU;
import com.bytedance.sdk.openadsdk.core.widget.Ry.KN;
import com.bytedance.sdk.openadsdk.utils.uV;
import com.bytedance.sdk.openadsdk.utils.xD;
/* loaded from: classes.dex */
public class TTCeilingLandingPageActivity extends TTBaseActivity {
    private com.bytedance.sdk.openadsdk.common.LbE BOt;
    private int KN;
    private String LbE;
    private jOT QM;
    private String QlQ;
    Ry Ry;
    private String jC;
    private com.bytedance.sdk.component.QM.LbE jOT;
    private vv tU;
    private iy zJ;

    /* loaded from: classes.dex */
    public interface Ry {
        void Ry();
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!fzd.QlQ()) {
            finish();
            return;
        }
        Intent intent = getIntent();
        this.jC = intent.getStringExtra("second_url");
        this.KN = intent.getIntExtra(BoxEvent.FIELD_SOURCE, -1);
        this.tU = qv.Ry().tU();
        qv.Ry().KN();
        vv vvVar = this.tU;
        if (vvVar == null) {
            finish();
            return;
        }
        this.LbE = vvVar.FKK();
        this.QlQ = this.tU.Cn();
        int i10 = 7;
        if (this.tU.MSB().getDurationSlotType() != 7) {
            i10 = 5;
        }
        this.KN = i10;
        FrameLayout zJVar = new com.bytedance.sdk.openadsdk.core.QlQ.zJ(this);
        Ry(this, zJVar);
        setContentView(zJVar);
        Ry();
    }

    private void Ry(Context context, FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE;
        this.jOT = new com.bytedance.sdk.component.QM.LbE(context);
        frameLayout.addView(this.jOT, new FrameLayout.LayoutParams(-1, -1));
        View tU = ISU.tU(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 8388661;
        layoutParams.topMargin = uV.zJ(context, 18.0f);
        layoutParams.rightMargin = uV.zJ(context, 18.0f);
        frameLayout.addView(tU, layoutParams);
        final int LbE = this.tU.jOT().LbE();
        if (LbE != 3) {
            lbE = new com.bytedance.sdk.openadsdk.core.QlQ.LbE(context);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(uV.zJ(context, 28.0f), uV.zJ(context, 28.0f));
            layoutParams2.gravity = 8388659;
            layoutParams2.topMargin = uV.zJ(context, 18.0f);
            layoutParams2.leftMargin = uV.zJ(context, 18.0f);
            int zJ = uV.zJ(context, 5.0f);
            lbE.setPadding(zJ, zJ, zJ, zJ);
            lbE.setScaleType(ImageView.ScaleType.FIT_XY);
            lbE.setBackground(com.bytedance.sdk.openadsdk.core.widget.LbE.Ry());
            lbE.setImageDrawable(com.bytedance.sdk.component.utils.vv.zJ(context, "tt_white_lefterbackicon_titlebar"));
            frameLayout.addView(lbE, layoutParams2);
        } else {
            lbE = null;
        }
        com.bytedance.sdk.openadsdk.utils.vv.Ry(this.jOT, this.jC);
        final WebView webView = this.jOT.getWebView();
        tU.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                TTCeilingLandingPageActivity.this.finish();
            }
        });
        jOT jot = new jOT(this.tU, webView, true);
        this.QM = jot;
        jot.Ry("landingpage_split_ceiling");
        final KN.Ry ry = this.QM.Ry;
        if (lbE != null) {
            lbE.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    int i10 = LbE;
                    if (i10 != 1) {
                        if (i10 != 2) {
                            return;
                        }
                    } else {
                        TTCeilingLandingPageActivity.this.finish();
                    }
                    WebView webView2 = webView;
                    if (webView2 != null && webView2.canGoBack()) {
                        webView.goBack();
                        KN.Ry ry2 = ry;
                        if (ry2 != null) {
                            ry2.Ry();
                            return;
                        }
                        return;
                    }
                    TTCeilingLandingPageActivity.this.finish();
                }
            });
        }
        com.bytedance.sdk.openadsdk.common.LbE Ry2 = xD.Ry(this.tU, this.jOT, this, "landingpage_split_ceiling");
        this.BOt = Ry2;
        if (Ry2 != null) {
            Ry2.Ry("landingpage_split_ceiling");
            this.BOt.Ry();
        }
        xD.Ry(this.tU, this.jOT, true);
        this.Ry = new Ry() { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.3
            @Override // com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.Ry
            public void Ry() {
                if (TTCeilingLandingPageActivity.this.tU.jOT().QlQ() == pjf.tU) {
                    TTCeilingLandingPageActivity.this.finish();
                }
            }
        };
        com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ qlQ = new com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ(this, this.zJ, this.LbE, this.BOt, this.QM, true, true, this.Ry) { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.4
            @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.QlQ, android.webkit.WebViewClient
            public void onPageFinished(WebView webView2, String str) {
                super.onPageFinished(webView2, str);
            }
        };
        qlQ.Ry(this.tU);
        com.bytedance.sdk.openadsdk.core.widget.Ry.LbE lbE2 = new com.bytedance.sdk.openadsdk.core.widget.Ry.LbE(this.zJ, this.QM, this.BOt) { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.5
            @Override // com.bytedance.sdk.openadsdk.core.widget.Ry.LbE, android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView2, int i10) {
                super.onProgressChanged(webView2, i10);
            }
        };
        com.bytedance.sdk.component.QM.LbE lbE3 = this.jOT;
        if (lbE3 != null) {
            lbE3.setWebViewClient(qlQ);
            this.jOT.setWebChromeClient(lbE2);
        }
        if (webView != null) {
            webView.setOnTouchListener(new View.OnTouchListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.6
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (TTCeilingLandingPageActivity.this.QM != null) {
                        TTCeilingLandingPageActivity.this.QM.Ry(motionEvent);
                        return false;
                    }
                    return false;
                }
            });
            webView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.bytedance.sdk.openadsdk.activity.TTCeilingLandingPageActivity.7
                @Override // android.view.View.OnScrollChangeListener
                public void onScrollChange(View view, int i10, int i11, int i12, int i13) {
                    if (TTCeilingLandingPageActivity.this.QM != null) {
                        TTCeilingLandingPageActivity.this.QM.tU(i11);
                    }
                }
            });
        }
    }

    private void Ry() {
        iy iyVar = new iy(this);
        this.zJ = iyVar;
        iyVar.tU(this.jOT).zJ(this.LbE).LbE(this.QlQ).Ry(this.tU).tU(this.KN).Ry(this.tU.MC()).QlQ(this.tU.HPA()).Ry(this.jOT).tU("landingpage_split_ceiling");
    }
}
