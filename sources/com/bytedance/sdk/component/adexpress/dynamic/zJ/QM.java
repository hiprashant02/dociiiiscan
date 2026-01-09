package com.bytedance.sdk.component.adexpress.dynamic.zJ;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.KN.utO;
import com.ironsource.io;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.identity.common.java.eststelemetry.PublicApiId;
/* loaded from: classes.dex */
public class QM extends FrameLayout implements jC {
    private com.bytedance.sdk.component.adexpress.tU.yN AC;
    private boolean BOt;
    private com.bytedance.sdk.component.adexpress.KN.ACI ISU;
    private String KN;
    private View LbE;
    private int QM;
    private ISU QlQ;
    private Context Ry;
    private View.OnTouchListener jC;
    private com.bytedance.sdk.component.adexpress.dynamic.LbE.BOt jOT;
    private com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ tU;
    private com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU zJ;

    public QM(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ qlQ, com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu) {
        super(context);
        this.Ry = context;
        this.tU = qlQ;
        this.zJ = isu;
        ISU();
    }

    private void ISU() {
        setBackgroundColor(0);
        setClipChildren(false);
        setClipToPadding(false);
        this.KN = this.zJ.cD();
        this.QM = this.zJ.Fyd();
        this.BOt = this.zJ.fEc();
        ISU Ry = BOt.Ry(this.Ry, this.tU, this.zJ, this.jOT, this.AC);
        this.QlQ = Ry;
        if (Ry != null) {
            this.LbE = Ry.zJ();
            if (this.zJ.YrO()) {
                setBackgroundColor(Color.parseColor("#50000000"));
            }
            if (TextUtils.equals(this.KN, "6")) {
                if (this.zJ.FGr() && !TextUtils.isEmpty(this.zJ.WI())) {
                    this.ISU = new com.bytedance.sdk.component.adexpress.KN.ACI(this.Ry, com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU.Ry(this.zJ.WI()));
                } else {
                    this.ISU = new com.bytedance.sdk.component.adexpress.KN.ACI(this.Ry, Color.parseColor("#99000000"));
                }
                FrameLayout frameLayout = new FrameLayout(this.Ry);
                frameLayout.addView(this.ISU, new FrameLayout.LayoutParams(-1, -1));
                frameLayout.setClipChildren(true);
                addView(frameLayout, new FrameLayout.LayoutParams(-1, -1));
                post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.zJ.QM.1
                    @Override // java.lang.Runnable
                    public void run() {
                        QM.this.ISU.tU();
                    }
                });
            }
            if (Ry(this.KN) && com.bytedance.sdk.component.adexpress.LbE.tU()) {
                int parseColor = Color.parseColor("#99000000");
                if (this.zJ.FGr() && !TextUtils.isEmpty(this.zJ.WI())) {
                    try {
                        parseColor = com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU.Ry(this.zJ.WI());
                    } catch (Exception unused) {
                    }
                }
                View view = new View(this.Ry);
                view.setBackgroundColor(parseColor);
                addView(view, new FrameLayout.LayoutParams(-1, -1));
            }
            addView(this.QlQ.zJ());
            Ry(this.QlQ.zJ());
            setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void QM() {
        if (this.jC != null) {
            setOnClickListener((View.OnClickListener) this.tU.getDynamicClickListener());
            performClick();
            if (!this.zJ.SaP()) {
                setVisibility(8);
            }
        }
    }

    private boolean jC() {
        if (this.zJ.fEc() || TextUtils.equals("9", this.KN) || TextUtils.equals("16", this.KN) || TextUtils.equals("17", this.KN) || TextUtils.equals("18", this.KN) || TextUtils.equals("20", this.KN) || TextUtils.equals(PublicApiId.BROKER_ACQUIRE_TOKEN_SILENT_WITH_PARAMETERS_CALLBACK, this.KN) || TextUtils.equals("10", this.KN)) {
            return false;
        }
        return true;
    }

    public void KN() {
        if (this.LbE != null && TextUtils.equals(this.KN, "2")) {
            View view = this.LbE;
            if (view instanceof com.bytedance.sdk.component.adexpress.KN.zJ) {
                ((com.bytedance.sdk.component.adexpress.KN.zJ) view).LbE();
            }
        }
    }

    public void LbE() {
        ISU isu = this.QlQ;
        if (isu != null) {
            isu.tU();
        }
    }

    public void QlQ() {
        if (this.LbE != null && TextUtils.equals(this.KN, "2")) {
            View view = this.LbE;
            if (view instanceof com.bytedance.sdk.component.adexpress.KN.zJ) {
                ((com.bytedance.sdk.component.adexpress.KN.zJ) view).zJ();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            ISU isu = this.QlQ;
            if (isu != null) {
                isu.tU();
            }
        } catch (Exception e10) {
            com.bytedance.sdk.component.utils.AC.tU(e10.getMessage());
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.jC instanceof com.bytedance.sdk.component.adexpress.dynamic.zJ.Ry.zJ) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public void zJ() {
        ISU isu = this.QlQ;
        if (isu != null) {
            isu.Ry();
        }
    }

    private boolean Ry(String str) {
        return TextUtils.equals(str, PublicApiId.SINGLE_ACCOUNT_PCA_ACQUIRE_TOKEN_SILENT_ASYNC_WITH_PARAMETERS) || TextUtils.equals(str, PublicApiId.SINGLE_ACCOUNT_PCA_ACQUIRE_TOKEN_SILENT_WITH_PARAMETERS) || TextUtils.equals(str, PublicApiId.SINGLE_ACCOUNT_PCA_ACQUIRE_TOKEN_SILENT_WITH_SCOPES_AUTHORITY) || TextUtils.equals(str, PublicApiId.PCA_ACQUIRE_TOKEN_SILENT_ASYNC_WITH_PARAMETERS) || TextUtils.equals(str, "1");
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.jC
    public void tU() {
        if (jC()) {
            setOnClickListener((View.OnClickListener) this.tU.getDynamicClickListener());
            performClick();
            if (this.zJ.SaP()) {
                return;
            }
            setVisibility(8);
        }
    }

    public QM(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ qlQ, com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu, com.bytedance.sdk.component.adexpress.dynamic.LbE.BOt bOt, com.bytedance.sdk.component.adexpress.tU.yN yNVar) {
        super(context);
        this.Ry = context;
        this.tU = qlQ;
        this.zJ = isu;
        this.jOT = bOt;
        this.AC = yNVar;
        ISU();
    }

    private void Ry(ViewGroup viewGroup) {
        if (this.LbE == null) {
            return;
        }
        String str = this.KN;
        str.hashCode();
        char c10 = 65535;
        switch (str.hashCode()) {
            case 48:
                if (str.equals("0")) {
                    c10 = 0;
                    break;
                }
                break;
            case 49:
                if (str.equals("1")) {
                    c10 = 1;
                    break;
                }
                break;
            case 50:
                if (str.equals("2")) {
                    c10 = 2;
                    break;
                }
                break;
            case 53:
                if (str.equals("5")) {
                    c10 = 3;
                    break;
                }
                break;
            case 54:
                if (str.equals("6")) {
                    c10 = 4;
                    break;
                }
                break;
            case 55:
                if (str.equals(io.f24811e)) {
                    c10 = 5;
                    break;
                }
                break;
            case 56:
                if (str.equals("8")) {
                    c10 = 6;
                    break;
                }
                break;
            case 57:
                if (str.equals("9")) {
                    c10 = 7;
                    break;
                }
                break;
            case 1567:
                if (str.equals("10")) {
                    c10 = '\b';
                    break;
                }
                break;
            case 1568:
                if (str.equals("11")) {
                    c10 = '\t';
                    break;
                }
                break;
            case 1569:
                if (str.equals("12")) {
                    c10 = '\n';
                    break;
                }
                break;
            case 1570:
                if (str.equals("13")) {
                    c10 = 11;
                    break;
                }
                break;
            case 1571:
                if (str.equals("14")) {
                    c10 = '\f';
                    break;
                }
                break;
            case 1573:
                if (str.equals("16")) {
                    c10 = '\r';
                    break;
                }
                break;
            case 1574:
                if (str.equals("17")) {
                    c10 = 14;
                    break;
                }
                break;
            case 1575:
                if (str.equals("18")) {
                    c10 = 15;
                    break;
                }
                break;
            case 1598:
                if (str.equals("20")) {
                    c10 = 16;
                    break;
                }
                break;
            case IronSourceConstants.RV_OPERATIONAL_LOAD_AD /* 1600 */:
                if (str.equals(PublicApiId.PCA_ACQUIRE_TOKEN_SILENT_ASYNC_WITH_PARAMETERS)) {
                    c10 = 17;
                    break;
                }
                break;
            case IronSourceConstants.RV_OPERATIONAL_LOAD_SUCCESS /* 1601 */:
                if (str.equals(PublicApiId.SINGLE_ACCOUNT_PCA_ACQUIRE_TOKEN_SILENT_WITH_PARAMETERS)) {
                    c10 = 18;
                    break;
                }
                break;
            case IronSourceConstants.RV_OPERATIONAL_LOAD_FAILED /* 1602 */:
                if (str.equals(PublicApiId.SINGLE_ACCOUNT_PCA_ACQUIRE_TOKEN_SILENT_ASYNC_WITH_PARAMETERS)) {
                    c10 = 19;
                    break;
                }
                break;
            case 1603:
                if (str.equals(PublicApiId.SINGLE_ACCOUNT_PCA_ACQUIRE_TOKEN_SILENT_WITH_SCOPES_AUTHORITY)) {
                    c10 = 20;
                    break;
                }
                break;
            case 1607:
                if (str.equals(PublicApiId.BROKER_ACQUIRE_TOKEN_SILENT_WITH_PARAMETERS_CALLBACK)) {
                    c10 = 21;
                    break;
                }
                break;
        }
        switch (c10) {
            case 0:
                this.jC = new com.bytedance.sdk.component.adexpress.dynamic.zJ.Ry.QlQ(this, this.QM);
                setBackgroundColor(Color.parseColor("#80000000"));
                break;
            case 1:
            case 4:
                if (!this.zJ.FGr() || TextUtils.isEmpty(this.zJ.WI())) {
                    setBackgroundColor(Color.parseColor("#80000000"));
                }
                this.jC = new com.bytedance.sdk.component.adexpress.dynamic.zJ.Ry.KN(this);
                break;
            case 2:
            case 5:
                setBackgroundColor(Color.parseColor("#80000000"));
                this.jC = new com.bytedance.sdk.component.adexpress.dynamic.zJ.Ry.tU(this, this);
                break;
            case 3:
                if (this.zJ.FGr() && !TextUtils.isEmpty(this.zJ.WI())) {
                    setBackgroundColor(com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU.Ry(this.zJ.WI()));
                } else {
                    setBackgroundColor(Color.parseColor("#80000000"));
                }
                this.jC = new com.bytedance.sdk.component.adexpress.dynamic.zJ.Ry.zJ(this);
                this.LbE.setTag(2);
                break;
            case 6:
            case '\t':
                this.tU.setClipChildren(false);
                this.tU.setClipChildren(false);
                ViewGroup viewGroup2 = (ViewGroup) this.tU.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.setClipChildren(false);
                    viewGroup2.setClipToPadding(false);
                }
                this.jC = new com.bytedance.sdk.component.adexpress.dynamic.zJ.Ry.KN(this);
                break;
            case 7:
            case 14:
                this.LbE.setTag(2);
                break;
            case '\b':
                this.jC = new com.bytedance.sdk.component.adexpress.dynamic.zJ.Ry.LbE(this, this.QM, this.BOt);
                break;
            case '\n':
                this.jC = new com.bytedance.sdk.component.adexpress.dynamic.zJ.Ry.zJ(this);
                this.LbE.setTag(2);
                break;
            case 11:
            case 19:
                if (this.KN.equals(PublicApiId.SINGLE_ACCOUNT_PCA_ACQUIRE_TOKEN_SILENT_ASYNC_WITH_PARAMETERS) && com.bytedance.sdk.component.adexpress.LbE.tU()) {
                    this.tU.setClipChildren(false);
                    this.jC = new com.bytedance.sdk.component.adexpress.dynamic.zJ.Ry.KN(this);
                    break;
                } else {
                    this.jC = new com.bytedance.sdk.component.adexpress.dynamic.zJ.Ry.QlQ(this, this.QM);
                    break;
                }
            case '\f':
                this.jC = new com.bytedance.sdk.component.adexpress.dynamic.zJ.Ry.tU(this, this);
                break;
            case '\r':
                View view = this.LbE;
                if (view != null && (view instanceof com.bytedance.sdk.component.adexpress.KN.vv) && ((com.bytedance.sdk.component.adexpress.KN.vv) view).getShakeLayout() != null) {
                    ((com.bytedance.sdk.component.adexpress.KN.vv) this.LbE).getShakeLayout().setTag(2);
                }
                this.LbE.setTag(2);
                break;
            case 15:
                View view2 = this.LbE;
                if (view2 != null && (view2 instanceof utO) && ((utO) view2).getWriggleLayout() != null) {
                    ((utO) this.LbE).getWriggleLayout().setTag(2);
                }
                this.LbE.setTag(2);
                break;
            case 16:
                this.jC = new com.bytedance.sdk.component.adexpress.dynamic.zJ.Ry.Ry(this, this.QM, viewGroup);
                break;
            case 17:
                if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
                    this.jC = new com.bytedance.sdk.component.adexpress.dynamic.zJ.Ry.jC(this, this.BOt);
                    break;
                } else {
                    this.jC = new com.bytedance.sdk.component.adexpress.dynamic.zJ.Ry.ISU(this, this.QM, viewGroup);
                    break;
                }
            case 18:
                if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
                    this.jC = new com.bytedance.sdk.component.adexpress.dynamic.zJ.Ry.KN(this);
                    break;
                }
                break;
            case 20:
                if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
                    this.jC = new com.bytedance.sdk.component.adexpress.dynamic.zJ.Ry.jC(this, this.BOt);
                    break;
                }
                break;
            case 21:
                View view3 = this.LbE;
                if (view3 != null && (view3 instanceof com.bytedance.sdk.component.adexpress.KN.KN) && ((com.bytedance.sdk.component.adexpress.KN.KN) view3).getShakeView() != null) {
                    ((com.bytedance.sdk.component.adexpress.KN.KN) this.LbE).getShakeView().setTag(2);
                }
                this.jC = new com.bytedance.sdk.component.adexpress.dynamic.zJ.Ry.QlQ(this, this.QM);
                break;
        }
        View.OnTouchListener onTouchListener = this.jC;
        if (onTouchListener != null) {
            setOnTouchListener(onTouchListener);
        }
        if (jC()) {
            this.LbE.setTag(2);
            setOnClickListener((View.OnClickListener) this.tU.getDynamicClickListener());
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.zJ.jC
    public void Ry() {
        if (TextUtils.equals(this.KN, "6")) {
            com.bytedance.sdk.component.adexpress.KN.ACI aci = this.ISU;
            if (aci != null) {
                aci.zJ();
                postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.zJ.QM.2
                    @Override // java.lang.Runnable
                    public void run() {
                        QM.this.QM();
                    }
                }, 300L);
            }
        } else if (TextUtils.equals(this.KN, "20")) {
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.zJ.QM.3
                @Override // java.lang.Runnable
                public void run() {
                    QM.this.QM();
                }
            }, 400L);
        } else {
            QM();
        }
    }
}
