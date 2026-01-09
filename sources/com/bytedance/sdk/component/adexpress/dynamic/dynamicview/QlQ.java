package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation;
import com.microsoft.identity.common.java.eststelemetry.SchemaConstants;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public abstract class QlQ extends FrameLayout implements IAnimation, MSB, xD {

    /* renamed from: kp  reason: collision with root package name */
    private static final View.OnTouchListener f10719kp = new View.OnTouchListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ.2
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    };
    private static final View.OnClickListener pIU = new View.OnClickListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ.3
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    };
    protected com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU AC;
    com.bytedance.sdk.component.adexpress.dynamic.animation.view.zJ ACI;
    protected int BOt;
    protected com.bytedance.sdk.component.adexpress.dynamic.animation.Ry.tU FtF;
    protected int ISU;
    protected float KN;
    protected float LbE;
    protected int QM;
    protected float QlQ;
    private float Ry;
    private com.bytedance.sdk.component.utils.ri eJ;
    protected DynamicRootView fzd;
    protected int jC;
    protected Context jOT;

    /* renamed from: kj  reason: collision with root package name */
    protected View f10720kj;
    protected boolean pjf;

    /* renamed from: ri  reason: collision with root package name */
    private float f10721ri;
    private float tU;
    private float vv;
    protected com.bytedance.sdk.component.adexpress.dynamic.LbE.jC yN;
    protected float zJ;

    public QlQ(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar) {
        super(context);
        boolean z10;
        this.jOT = context;
        this.fzd = dynamicRootView;
        this.yN = jCVar;
        this.zJ = jCVar.KN();
        this.LbE = jCVar.ISU();
        this.QlQ = jCVar.jC();
        this.KN = jCVar.QM();
        this.QM = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, this.zJ);
        this.BOt = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, this.LbE);
        this.ISU = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, this.QlQ);
        this.jC = (int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, this.KN);
        com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu = new com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU(jCVar.BOt());
        this.AC = isu;
        if (isu.ACI() > 0) {
            this.ISU += this.AC.ACI() * 2;
            this.jC += this.AC.ACI() * 2;
            this.QM -= this.AC.ACI();
            this.BOt -= this.AC.ACI();
            List<com.bytedance.sdk.component.adexpress.dynamic.LbE.jC> jOT = jCVar.jOT();
            if (jOT != null) {
                for (com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar2 : jOT) {
                    jCVar2.zJ(jCVar2.KN() + com.bytedance.sdk.component.adexpress.LbE.jC.tU(this.jOT, this.AC.ACI()));
                    jCVar2.LbE(jCVar2.ISU() + com.bytedance.sdk.component.adexpress.LbE.jC.tU(this.jOT, this.AC.ACI()));
                    jCVar2.Ry(com.bytedance.sdk.component.adexpress.LbE.jC.tU(this.jOT, this.AC.ACI()));
                    jCVar2.tU(com.bytedance.sdk.component.adexpress.LbE.jC.tU(this.jOT, this.AC.ACI()));
                }
            }
        }
        if (this.AC.fzd() > 0.0d) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.pjf = z10;
        this.ACI = new com.bytedance.sdk.component.adexpress.dynamic.animation.view.zJ();
    }

    public void ISU() {
        if (jC()) {
            return;
        }
        View view = this.f10720kj;
        if (view == null) {
            view = this;
        }
        this.FtF = new com.bytedance.sdk.component.adexpress.dynamic.animation.Ry.tU(view, this.yN.BOt().QlQ().OT());
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.adexpress.dynamic.animation.Ry.tU tUVar = QlQ.this.FtF;
                if (tUVar != null) {
                    tUVar.Ry();
                }
            }
        });
    }

    public void KN() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.ISU, this.jC);
        layoutParams.topMargin = this.BOt;
        int i10 = this.QM;
        layoutParams.leftMargin = i10;
        layoutParams.setMarginStart(i10);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    protected boolean LbE() {
        View.OnTouchListener onTouchListener;
        View.OnClickListener onClickListener;
        View view = this.f10720kj;
        if (view == null) {
            view = this;
        }
        if (QlQ()) {
            onTouchListener = (View.OnTouchListener) getDynamicClickListener();
            onClickListener = (View.OnClickListener) getDynamicClickListener();
        } else {
            onTouchListener = f10719kp;
            onClickListener = pIU;
        }
        if (onTouchListener != null && onClickListener != null) {
            view.setOnTouchListener(onTouchListener);
            view.setOnClickListener(onClickListener);
            int Ry = com.bytedance.sdk.component.adexpress.dynamic.tU.Ry.Ry(this.AC);
            if (Ry != 2 && Ry != 3) {
                view.setOnClickListener(onClickListener);
            } else {
                view.setOnClickListener(pIU);
            }
        }
        Ry(view);
        tU(view);
        return true;
    }

    public boolean QlQ() {
        com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu = this.AC;
        if (isu != null && isu.VgX() != 0) {
            return true;
        }
        return false;
    }

    public void Ry(int i10) {
        com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU isu = this.AC;
        if (isu != null && isu.Ry(i10)) {
            QM();
            int childCount = getChildCount();
            for (int i11 = 0; i11 < childCount; i11++) {
                View childAt = getChildAt(i11);
                if (childAt != null && (getChildAt(i11) instanceof QlQ)) {
                    ((QlQ) childAt).Ry(i10);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Drawable getBackgroundDrawable() {
        return Ry(false, "");
    }

    public boolean getBeginInvisibleAndShow() {
        return this.pjf;
    }

    public int getClickArea() {
        return this.AC.VgX();
    }

    protected GradientDrawable getDrawable() {
        return new GradientDrawable();
    }

    public com.bytedance.sdk.component.adexpress.dynamic.KN.Ry getDynamicClickListener() {
        return this.fzd.getDynamicClickListener();
    }

    public int getDynamicHeight() {
        return this.jC;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.LbE.KN getDynamicLayoutBrickValue() {
        com.bytedance.sdk.component.adexpress.dynamic.LbE.QlQ BOt;
        com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar = this.yN;
        if (jCVar == null || (BOt = jCVar.BOt()) == null) {
            return null;
        }
        return BOt.QlQ();
    }

    public int getDynamicWidth() {
        return this.ISU;
    }

    public String getImageObjectFit() {
        return this.AC.pNK();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getMarqueeValue() {
        return this.vv;
    }

    protected Drawable getMutilBackgroundDrawable() {
        try {
            return new LayerDrawable(Ry(tU(this.AC.uV().replaceAll("/\\*.*\\*/", ""))));
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getRippleValue() {
        return this.Ry;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getShineValue() {
        return this.tU;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getStretchValue() {
        return this.f10721ri;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean jC() {
        com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar = this.yN;
        if (jCVar != null && jCVar.BOt() != null && this.yN.BOt().QlQ() != null && this.yN.BOt().QlQ().OT() != null) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        ISU();
        Ry();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        tU();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.ACI.Ry(canvas, this, this);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        com.bytedance.sdk.component.adexpress.dynamic.animation.view.zJ zJVar = this.ACI;
        View view = this.f10720kj;
        if (view == null) {
            view = this;
        }
        zJVar.Ry(view, i10, i11);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setMarqueeValue(float f10) {
        this.vv = f10;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setRippleValue(float f10) {
        this.Ry = f10;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setShineValue(float f10) {
        this.tU = f10;
        postInvalidate();
    }

    public void setShouldInvisible(boolean z10) {
        this.pjf = z10;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setStretchValue(float f10) {
        this.f10721ri = f10;
        this.ACI.Ry(this, f10);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void tU(View view) {
        com.bytedance.sdk.component.adexpress.dynamic.LbE.KN QlQ;
        com.bytedance.sdk.component.adexpress.dynamic.LbE.jC jCVar = this.yN;
        if (jCVar == null || (QlQ = jCVar.BOt().QlQ()) == null) {
            return;
        }
        view.setTag(2097610716, Boolean.valueOf(QlQ.Dct()));
    }

    public boolean zJ() {
        QM();
        KN();
        LbE();
        return true;
    }

    private List<String> tU(String str) {
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        boolean z10 = false;
        int i11 = 0;
        for (int i12 = 0; i12 < str.length(); i12++) {
            if (str.charAt(i12) == '(') {
                i10++;
                z10 = true;
            } else if (str.charAt(i12) == ')' && i10 - 1 == 0 && z10) {
                int i13 = i12 + 1;
                arrayList.add(str.substring(i11, i13));
                i11 = i13;
                z10 = false;
            }
        }
        return arrayList;
    }

    protected void Ry(View view) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", this.yN.jC());
            jSONObject.put("height", this.yN.QM());
            if (com.bytedance.sdk.component.adexpress.LbE.tU()) {
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.Ry.f10713ri, this.AC.NpP());
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.Ry.eJ, this.yN.BOt().tU());
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.Ry.f10712kp, this.yN.zJ());
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.Ry.pIU, jSONObject.toString());
                return;
            }
            view.setTag(2097610717, this.AC.NpP());
            view.setTag(2097610715, this.yN.BOt().tU());
            view.setTag(2097610714, this.yN.zJ());
            view.setTag(2097610713, jSONObject.toString());
            int Ry = com.bytedance.sdk.component.adexpress.dynamic.tU.Ry.Ry(this.AC);
            if (Ry == 1) {
                view.setTag(2097610707, new Pair(this.AC.Gn(), Long.valueOf(this.AC.utO())));
                view.setTag(2097610708, Integer.valueOf(Ry));
            }
        } catch (JSONException unused) {
        }
    }

    public void tU() {
        com.bytedance.sdk.component.adexpress.dynamic.animation.Ry.tU tUVar = this.FtF;
        if (tUVar != null) {
            tUVar.tU();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Drawable Ry(boolean z10, String str) {
        String[] split;
        int[] iArr;
        int bi2;
        if (!TextUtils.isEmpty(this.AC.uV())) {
            try {
                String uV = this.AC.uV();
                String substring = uV.substring(uV.indexOf("(") + 1, uV.length() - 1);
                if (substring.contains("rgba") && substring.contains("%")) {
                    split = new String[]{substring.substring(0, substring.indexOf(SchemaConstants.SEPARATOR_COMMA)).trim(), substring.substring(substring.indexOf(SchemaConstants.SEPARATOR_COMMA) + 1, substring.indexOf("%") + 1).trim(), substring.substring(substring.indexOf("%") + 2).trim()};
                    iArr = new int[]{com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU.Ry(split[1]), com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU.Ry(split[2])};
                } else {
                    split = substring.split(", ");
                    iArr = new int[]{com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU.Ry(split[1].substring(0, 7)), com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU.Ry(split[2].substring(0, 7))};
                }
                try {
                    double parseDouble = Double.parseDouble(substring.substring(substring.indexOf("linear-gradient(") + 1, substring.indexOf("deg")));
                    if (parseDouble > 225.0d && parseDouble < 315.0d) {
                        int i10 = iArr[1];
                        iArr[1] = iArr[0];
                        iArr[0] = i10;
                    }
                } catch (Exception unused) {
                }
                GradientDrawable Ry = Ry(Ry(split[0]), iArr);
                Ry.setShape(0);
                Ry.setCornerRadius(com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, this.AC.kj()));
                return Ry;
            } catch (Exception unused2) {
                Drawable mutilBackgroundDrawable = getMutilBackgroundDrawable();
                if (mutilBackgroundDrawable != null) {
                    return mutilBackgroundDrawable;
                }
            }
        }
        GradientDrawable drawable = getDrawable();
        drawable.setShape(0);
        float Ry2 = com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, this.AC.kj());
        drawable.setCornerRadius(Ry2);
        if (Ry2 < 1.0f) {
            float Ry3 = com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, this.AC.gM());
            float Ry4 = com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, this.AC.kV());
            float Ry5 = com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, this.AC.qi());
            float Ry6 = com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, this.AC.MSB());
            float[] fArr = new float[8];
            if (Ry3 > 0.0f) {
                fArr[0] = Ry3;
                fArr[1] = Ry3;
            }
            if (Ry4 > 0.0f) {
                fArr[2] = Ry4;
                fArr[3] = Ry4;
            }
            if (Ry5 > 0.0f) {
                fArr[4] = Ry5;
                fArr[5] = Ry5;
            }
            if (Ry6 > 0.0f) {
                fArr[6] = Ry6;
                fArr[7] = Ry6;
            }
            drawable.setCornerRadii(fArr);
        }
        if (z10) {
            bi2 = Color.parseColor(str);
        } else {
            bi2 = this.AC.bi();
        }
        drawable.setColor(bi2);
        if (this.AC.FtF() > 0.0f) {
            drawable.setStroke((int) com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, this.AC.FtF()), this.AC.pjf());
            return drawable;
        } else if (this.AC.ACI() > 0) {
            drawable.setStroke(this.AC.ACI(), this.AC.pjf());
            drawable.setAlpha(50);
            if (TextUtils.equals(this.yN.BOt().tU(), "video-vd")) {
                setLayerType(1, null);
                return new vv((int) Ry2, this.AC.ACI());
            }
            return drawable;
        } else {
            return drawable;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public tU Ry(Bitmap bitmap) {
        return new Ry(bitmap, null);
    }

    private Drawable[] Ry(List<String> list) {
        Drawable[] drawableArr = new Drawable[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            String str = list.get(i10);
            if (str.contains("linear-gradient")) {
                String[] split = str.substring(str.indexOf("(") + 1, str.length() - 1).split(", ");
                int length = split.length - 1;
                int[] iArr = new int[length];
                int i11 = 0;
                while (i11 < length) {
                    int i12 = i11 + 1;
                    iArr[i11] = com.bytedance.sdk.component.adexpress.dynamic.LbE.ISU.Ry(split[i12].substring(0, 7));
                    i11 = i12;
                }
                GradientDrawable Ry = Ry(Ry(split[0]), iArr);
                Ry.setShape(0);
                Ry.setCornerRadius(com.bytedance.sdk.component.adexpress.LbE.jC.Ry(this.jOT, this.AC.kj()));
                drawableArr[(list.size() - 1) - i10] = Ry;
            }
        }
        return drawableArr;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public GradientDrawable Ry(GradientDrawable.Orientation orientation, int[] iArr) {
        if (iArr != null && iArr.length != 0) {
            if (iArr.length == 1) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(iArr[0]);
                return gradientDrawable;
            }
            return new GradientDrawable(orientation, iArr);
        }
        return new GradientDrawable();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public GradientDrawable.Orientation Ry(String str) {
        try {
            int parseFloat = (int) Float.parseFloat(str.substring(0, str.length() - 3));
            if (parseFloat <= 90) {
                return GradientDrawable.Orientation.LEFT_RIGHT;
            }
            if (parseFloat <= 180) {
                return GradientDrawable.Orientation.TOP_BOTTOM;
            }
            if (parseFloat <= 270) {
                return GradientDrawable.Orientation.RIGHT_LEFT;
            }
            return GradientDrawable.Orientation.BOTTOM_TOP;
        } catch (Exception unused) {
            return GradientDrawable.Orientation.LEFT_RIGHT;
        }
    }

    private void Ry() {
        if (isShown()) {
            int Ry = com.bytedance.sdk.component.adexpress.dynamic.tU.Ry.Ry(this.AC);
            if (Ry == 2) {
                if (this.eJ == null) {
                    this.eJ = new com.bytedance.sdk.component.utils.ri(getContext().getApplicationContext(), 1);
                }
                new Object() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ.4
                };
                com.bytedance.sdk.component.adexpress.tU.yN renderRequest = this.fzd.getRenderRequest();
                if (renderRequest != null) {
                    renderRequest.kj();
                    renderRequest.eJ();
                    renderRequest.vv();
                }
            } else if (Ry == 3) {
                if (this.eJ == null) {
                    this.eJ = new com.bytedance.sdk.component.utils.ri(getContext().getApplicationContext(), 2);
                }
                new Object() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.QlQ.5
                };
                com.bytedance.sdk.component.adexpress.tU.yN renderRequest2 = this.fzd.getRenderRequest();
                if (renderRequest2 != null) {
                    renderRequest2.FtF();
                    renderRequest2.kp();
                    renderRequest2.ACI();
                    renderRequest2.ri();
                }
            }
        }
    }
}
