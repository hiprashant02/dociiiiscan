package com.bytedance.sdk.openadsdk.component;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.bytedance.sdk.component.utils.AC;
import com.bytedance.sdk.openadsdk.activity.TTWebsiteActivity;
import com.bytedance.sdk.openadsdk.component.KN;
import com.bytedance.sdk.openadsdk.component.QM.QlQ;
import com.bytedance.sdk.openadsdk.core.QlQ.jC;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.core.tU.tU;
import com.bytedance.sdk.openadsdk.core.widget.FtF;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.pjf;
import com.bytedance.sdk.openadsdk.utils.kj;
import com.bytedance.sdk.openadsdk.utils.uV;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class zJ {
    private RelativeLayout AC;
    private jC ACI;
    protected com.bytedance.sdk.openadsdk.core.QlQ.LbE BOt;
    private FtF FtF;
    private com.bytedance.sdk.openadsdk.core.QlQ.LbE Gn;
    protected int ISU;
    protected final int KN;
    protected final FrameLayout LbE;
    protected View QM;
    protected final com.bytedance.sdk.openadsdk.component.Ry QlQ;
    protected final Activity Ry;
    private View VgX;
    private float eJ;
    private PAGLogoView fzd;
    protected FrameLayout jC;
    protected final com.bytedance.sdk.openadsdk.component.jC.Ry jOT;

    /* renamed from: kj  reason: collision with root package name */
    private jC f10842kj;

    /* renamed from: kp  reason: collision with root package name */
    private final com.bytedance.sdk.openadsdk.component.QM.jC f10843kp = new com.bytedance.sdk.openadsdk.component.QM.jC();
    private com.bytedance.sdk.openadsdk.component.jC.zJ pIU;
    private ImageView pjf;
    private jC qv;

    /* renamed from: ri  reason: collision with root package name */
    private float f10844ri;
    protected final vv tU;
    private pjf utO;
    private jC vv;
    private ImageView yN;
    protected final boolean zJ;

    /* loaded from: classes.dex */
    public class Ry implements KN.LbE {
        WeakReference<Activity> Ry;

        Ry(Activity activity) {
            this.Ry = new WeakReference<>(activity);
        }

        @Override // com.bytedance.sdk.openadsdk.component.KN.LbE
        public void Ry(Bitmap bitmap) {
            if (this.Ry.get() != null && !this.Ry.get().isFinishing()) {
                zJ.this.Ry(bitmap);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class tU implements kj.Ry {
        private final WeakReference<zJ> Ry;

        public tU(zJ zJVar) {
            this.Ry = new WeakReference<>(zJVar);
        }

        @Override // com.bytedance.sdk.openadsdk.utils.kj.Ry
        public void Ry() {
        }

        @Override // com.bytedance.sdk.openadsdk.utils.kj.Ry
        public void Ry(com.bytedance.sdk.openadsdk.FtF.Ry.tU tUVar) {
            zJ zJVar;
            if (!tUVar.LbE() || (zJVar = this.Ry.get()) == null) {
                return;
            }
            zJVar.Ry(tUVar);
            if (tUVar.tU() != null) {
                zJVar.Ry(tUVar.Ry());
            }
        }
    }

    public zJ(Activity activity, vv vvVar, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.Ry ry, int i10, boolean z10, com.bytedance.sdk.openadsdk.component.jC.Ry ry2) {
        this.Ry = activity;
        this.tU = vvVar;
        this.LbE = frameLayout;
        this.ISU = i10;
        this.zJ = z10;
        this.QlQ = ry;
        this.KN = vvVar.UMT();
        this.jOT = ry2;
    }

    private void BOt() {
        String ISU;
        com.bytedance.sdk.openadsdk.core.model.kj kjVar = this.tU.fEc().get(0);
        if (TextUtils.isEmpty(kjVar.ISU())) {
            ISU = com.bytedance.sdk.component.utils.QlQ.Ry(kjVar.Ry());
        } else {
            ISU = kjVar.ISU();
        }
        kj.Ry(new com.bytedance.sdk.openadsdk.FtF.Ry(kjVar.Ry(), kjVar.ISU()), kjVar.tU(), kjVar.zJ(), new tU(this), com.bytedance.sdk.openadsdk.component.ISU.Ry.tU(ISU).getParent(), 25);
    }

    private void QM() {
        if (this.ACI != null) {
            if (this.tU.XXD() != null && !TextUtils.isEmpty(this.tU.XXD().tU())) {
                this.ACI.setText(this.tU.XXD().tU());
            } else if (!TextUtils.isEmpty(this.tU.Fyd())) {
                this.ACI.setText(this.tU.Fyd());
            } else {
                this.ACI.setVisibility(8);
            }
        }
        if (this.vv != null) {
            if (!TextUtils.isEmpty(this.tU.ka())) {
                this.vv.setText(this.tU.ka());
            } else {
                this.vv.setVisibility(8);
            }
        }
        if (this.FtF != null && this.tU.FBi() != null && !TextUtils.isEmpty(this.tU.FBi().Ry())) {
            com.bytedance.sdk.openadsdk.FtF.zJ.Ry().Ry(this.tU.FBi().Ry(), this.tU.FBi().tU(), this.tU.FBi().zJ(), this.FtF, this.tU);
        }
        this.QlQ.zJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:42:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void jC() {
        /*
            r8 = this;
            com.bytedance.sdk.openadsdk.component.QM.jC r0 = r8.f10843kp
            r0.Ry()
            com.bytedance.sdk.openadsdk.core.QlQ.jC r0 = r8.f10842kj
            com.bytedance.sdk.openadsdk.core.model.vv r1 = r8.tU
            java.lang.String r1 = r1.sI()
            r0.setText(r1)
            com.bytedance.sdk.openadsdk.core.model.vv r0 = r8.tU
            boolean r0 = r0.AK()
            if (r0 == 0) goto L1c
            r8.QM()
            return
        L1c:
            boolean r0 = r8.zJ
            r1 = 0
            r2 = 8
            if (r0 == 0) goto L4b
            r8.tU(r1)
            r8.Ry(r2)
            android.widget.FrameLayout r0 = r8.jC
            boolean r0 = r8.Ry(r0)
            if (r0 == 0) goto L37
            com.bytedance.sdk.openadsdk.component.Ry r0 = r8.QlQ
            r0.zJ()
            goto L3c
        L37:
            com.bytedance.sdk.openadsdk.component.Ry r0 = r8.QlQ
            r0.LbE()
        L3c:
            com.bytedance.sdk.openadsdk.core.model.vv r0 = r8.tU
            com.bytedance.sdk.openadsdk.component.zJ$Ry r3 = new com.bytedance.sdk.openadsdk.component.zJ$Ry
            android.app.Activity r4 = r8.Ry
            r3.<init>(r4)
            r4 = 25
            com.bytedance.sdk.openadsdk.component.KN.Ry(r0, r3, r4)
            goto L59
        L4b:
            r8.tU(r2)
            r8.Ry(r1)
            r8.BOt()
            com.bytedance.sdk.openadsdk.component.Ry r0 = r8.QlQ
            r0.zJ()
        L59:
            com.bytedance.sdk.openadsdk.core.QlQ.jC r0 = r8.qv
            r3 = 1
            if (r0 == 0) goto L8f
            com.bytedance.sdk.openadsdk.core.model.vv r0 = r8.tU
            java.lang.String r0 = r0.Fyd()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L77
            com.bytedance.sdk.openadsdk.core.QlQ.jC r0 = r8.qv
            com.bytedance.sdk.openadsdk.core.model.vv r4 = r8.tU
            java.lang.String r4 = r4.Fyd()
            r0.setText(r4)
        L75:
            r0 = r3
            goto L90
        L77:
            com.bytedance.sdk.openadsdk.core.model.vv r0 = r8.tU
            com.bytedance.sdk.openadsdk.core.model.zJ r0 = r0.XXD()
            if (r0 == 0) goto L8f
            com.bytedance.sdk.openadsdk.core.QlQ.jC r0 = r8.qv
            com.bytedance.sdk.openadsdk.core.model.vv r4 = r8.tU
            com.bytedance.sdk.openadsdk.core.model.zJ r4 = r4.XXD()
            java.lang.String r4 = r4.tU()
            r0.setText(r4)
            goto L75
        L8f:
            r0 = r1
        L90:
            com.bytedance.sdk.openadsdk.core.QlQ.LbE r4 = r8.Gn
            if (r4 == 0) goto La5
            com.bytedance.sdk.openadsdk.FtF.zJ r4 = com.bytedance.sdk.openadsdk.FtF.zJ.Ry()
            com.bytedance.sdk.openadsdk.core.model.vv r5 = r8.tU
            com.bytedance.sdk.openadsdk.core.model.kj r5 = r5.FBi()
            com.bytedance.sdk.openadsdk.core.QlQ.LbE r6 = r8.Gn
            com.bytedance.sdk.openadsdk.core.model.vv r7 = r8.tU
            r4.Ry(r5, r6, r7)
        La5:
            com.bytedance.sdk.openadsdk.core.widget.pjf r4 = r8.utO
            if (r4 == 0) goto Lcc
            r5 = 0
            com.bytedance.sdk.openadsdk.core.model.vv r6 = r8.tU
            com.bytedance.sdk.openadsdk.utils.uV.Ry(r5, r4, r6)
            com.bytedance.sdk.openadsdk.core.model.vv r4 = r8.tU
            com.bytedance.sdk.openadsdk.core.model.zJ r4 = r4.XXD()
            if (r4 == 0) goto Lc7
            com.bytedance.sdk.openadsdk.core.model.vv r4 = r8.tU
            com.bytedance.sdk.openadsdk.core.model.zJ r4 = r4.XXD()
            double r4 = r4.LbE()
            r6 = 0
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 >= 0) goto Lcd
        Lc7:
            com.bytedance.sdk.openadsdk.core.widget.pjf r3 = r8.utO
            r3.setVisibility(r2)
        Lcc:
            r3 = r0
        Lcd:
            android.view.View r0 = r8.VgX
            if (r0 == 0) goto Ld8
            if (r3 == 0) goto Ld4
            goto Ld5
        Ld4:
            r1 = r2
        Ld5:
            r0.setVisibility(r1)
        Ld8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.component.zJ.jC():void");
    }

    public com.bytedance.sdk.openadsdk.component.jC.zJ ISU() {
        return this.pIU;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void KN() {
        this.QM.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.zJ.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                com.bytedance.sdk.openadsdk.component.Ry ry = zJ.this.QlQ;
                if (ry != null) {
                    ry.tU(view);
                }
            }
        });
        this.BOt.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.zJ.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                com.bytedance.sdk.openadsdk.component.Ry ry = zJ.this.QlQ;
                if (ry != null) {
                    ry.Ry(view);
                }
            }
        });
    }

    public int LbE() {
        return -1;
    }

    public JSONObject Ry(JSONObject jSONObject) {
        return null;
    }

    public void tU() {
        if (!this.tU.JjF()) {
            jC();
        } else {
            this.QlQ.zJ();
        }
    }

    public void zJ() {
        com.bytedance.sdk.openadsdk.component.jC.zJ zJVar = this.pIU;
        if (zJVar != null) {
            zJVar.jOT();
        }
    }

    public void Ry(ViewGroup viewGroup) {
        com.bytedance.sdk.openadsdk.component.QM.zJ lbE = new com.bytedance.sdk.openadsdk.component.QM.LbE(this.Ry);
        int kj2 = this.tU.kj();
        if (kj2 == 5) {
            lbE = new com.bytedance.sdk.openadsdk.component.QM.KN(this.Ry);
        } else if (kj2 == 4) {
            lbE = new com.bytedance.sdk.openadsdk.component.QM.QlQ(this.Ry, this.tU);
        }
        this.AC = lbE;
        viewGroup.addView(lbE);
        this.pjf = lbE.getBackImage();
        this.jC = lbE.getVideoContainer();
        this.yN = lbE.getImageView();
        this.f10842kj = lbE.getClickButton();
        this.fzd = lbE.getAdLogo();
        this.qv = lbE.getAdTitleTextView();
        this.Gn = lbE.getAdIconView();
        this.utO = lbE.getScoreBar();
        this.VgX = lbE.getOverlayLayout();
        if (this.tU.AK()) {
            this.FtF = lbE.getIconOnlyView();
            this.ACI = lbE.getTitle();
            this.vv = lbE.getContent();
        }
        if (lbE.getDspAdChoice() != null) {
            lbE.getDspAdChoice().Ry(14, this.tU);
        }
        if (!this.tU.JjF()) {
            this.f10843kp.Ry(lbE, this.tU, this.eJ, this.f10844ri, this.zJ);
        }
        this.QM = lbE.getTopDisLike();
        this.BOt = lbE.getTopSkip();
        if (lbE instanceof com.bytedance.sdk.openadsdk.component.QM.QlQ) {
            ((com.bytedance.sdk.openadsdk.component.QM.QlQ) lbE).setRenderListener(new QlQ.Ry() { // from class: com.bytedance.sdk.openadsdk.component.zJ.1
                @Override // com.bytedance.sdk.openadsdk.component.QM.QlQ.Ry
                public void Ry(View view, int i10) {
                    zJ.this.QlQ.QlQ();
                }
            });
        }
    }

    private void tU(int i10) {
        uV.Ry((View) this.jC, i10);
    }

    public void QlQ() {
    }

    public void Ry() {
        this.fzd.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.zJ.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                try {
                    zJ zJVar = zJ.this;
                    TTWebsiteActivity.Ry(zJVar.Ry, zJVar.tU, "open_ad");
                } catch (Throwable th2) {
                    AC.Ry("AppOpenAdNativeManager", th2.getMessage());
                }
            }
        });
        KN();
        if (this.tU.JjF()) {
            return;
        }
        com.bytedance.sdk.openadsdk.component.Ry.Ry Ry2 = com.bytedance.sdk.openadsdk.component.Ry.tU.Ry(this.tU, this.Ry, this.jOT);
        Ry2.Ry(new tU.Ry() { // from class: com.bytedance.sdk.openadsdk.component.zJ.3
            @Override // com.bytedance.sdk.openadsdk.core.tU.tU.Ry
            public void Ry(View view, int i10) {
                zJ.this.QlQ.QlQ();
            }
        });
        Ry2.Ry(this.pIU);
        if (this.tU.fzd() == 1) {
            this.AC.setOnClickListener(Ry2);
            this.AC.setOnTouchListener(Ry2);
        }
        this.f10842kj.setOnClickListener(Ry2);
        this.f10842kj.setOnTouchListener(Ry2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean Ry(FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.component.jC.zJ zJVar = new com.bytedance.sdk.openadsdk.component.jC.zJ(this.Ry);
        this.pIU = zJVar;
        return zJVar.Ry(frameLayout, this.QlQ, this.tU);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(Bitmap bitmap) {
        if (bitmap != null) {
            try {
                this.pjf.setImageDrawable(new BitmapDrawable(com.bytedance.sdk.openadsdk.core.FtF.Ry().getResources(), bitmap));
            } catch (Throwable unused) {
                AC.Ry("AppOpenAdNativeManager", "open_ad", "bindBackGroundImage error");
            }
        }
    }

    void Ry(com.bytedance.sdk.openadsdk.FtF.Ry.tU tUVar) {
        if (tUVar.tU() != null) {
            this.yN.setImageBitmap(tUVar.tU());
        } else if (this.tU.fEc() == null || this.tU.fEc().get(0) == null) {
        } else {
            Drawable Ry2 = kj.Ry(tUVar.zJ(), this.tU.fEc().get(0).tU());
            this.yN.setScaleType(ImageView.ScaleType.FIT_CENTER);
            this.yN.setImageDrawable(Ry2);
        }
    }

    void Ry(int i10) {
        uV.Ry((View) this.yN, i10);
    }

    public void Ry(float f10, float f11) {
        this.eJ = f10;
        this.f10844ri = f11;
    }

    public void Ry(int i10, int i11, boolean z10) {
        com.bytedance.sdk.openadsdk.core.QlQ.LbE lbE = this.BOt;
        if (lbE == null) {
            return;
        }
        int i12 = z10 ? 0 : 8;
        if (lbE.getVisibility() != i12) {
            this.BOt.setVisibility(i12);
        }
    }
}
