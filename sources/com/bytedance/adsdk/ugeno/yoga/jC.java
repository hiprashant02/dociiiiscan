package com.bytedance.adsdk.ugeno.yoga;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class jC extends ViewGroup implements com.bytedance.adsdk.ugeno.Ry.QlQ, com.bytedance.adsdk.ugeno.tU.tU {
    private com.bytedance.adsdk.ugeno.Ry.KN LbE;
    private final Map<View, AC> Ry;
    private final AC tU;
    private com.bytedance.adsdk.ugeno.zJ zJ;

    public jC(Context context) {
        this(context, null, 0);
    }

    public void LbE(View view, int i10) {
        int Ry2;
        view.setVisibility(i10);
        try {
            AC ac2 = this.Ry.get(view);
            Object tag = view.getTag(151060224);
            if (i10 == 0) {
                if (tag != null && this.tU.Ry(ac2) == -1) {
                    int intValue = ((Integer) tag).intValue();
                    if (intValue < this.tU.Ry()) {
                        this.tU.Ry(this.Ry.get(view), intValue);
                    } else {
                        this.tU.Ry(this.Ry.get(view), this.tU.Ry());
                    }
                    Ry(this.tU);
                }
            } else if (i10 == 8 && (Ry2 = this.tU.Ry(ac2)) != -1) {
                this.tU.tU(Ry2);
                view.setTag(151060224, Integer.valueOf(Ry2));
                Ry(this.tU);
            }
        } catch (Throwable unused) {
        }
    }

    public AC Ry(View view) {
        return this.Ry.get(view);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        AC Ry2;
        this.tU.Ry((QM) null);
        if (!(view instanceof com.bytedance.adsdk.ugeno.yoga.Ry)) {
            super.addView(view, i10, layoutParams);
            if (this.Ry.containsKey(view)) {
                return;
            }
            if (view instanceof jC) {
                Ry2 = ((jC) view).getYogaNode();
            } else {
                if (this.Ry.containsKey(view)) {
                    Ry2 = this.Ry.get(view);
                } else {
                    Ry2 = yN.Ry();
                }
                Ry2.Ry(view);
                Ry2.Ry((QM) new tU());
            }
            Ry((Ry) view.getLayoutParams(), Ry2, view);
            this.Ry.put(view, Ry2);
            if (view.getVisibility() == 8) {
                view.setTag(151060224, Integer.valueOf(this.tU.Ry()));
                return;
            }
            AC ac2 = this.tU;
            ac2.Ry(Ry2, ac2.Ry());
            return;
        }
        throw null;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof Ry;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new Ry(-1, -1);
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new Ry(layoutParams);
    }

    public float getBorderRadius() {
        return this.LbE.Ry();
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.QlQ, com.bytedance.adsdk.ugeno.core.IAnimation
    public float getRipple() {
        return this.LbE.getRipple();
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.QlQ
    public float getRubIn() {
        return this.LbE.getRubIn();
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.QlQ
    public float getShine() {
        return this.LbE.getShine();
    }

    @Override // com.bytedance.adsdk.ugeno.Ry.QlQ
    public float getStretch() {
        return this.LbE.getStretch();
    }

    public AC getYogaNode() {
        return this.tU;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.adsdk.ugeno.zJ zJVar = this.zJ;
        if (zJVar != null) {
            zJVar.ISU();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.ugeno.zJ zJVar = this.zJ;
        if (zJVar != null) {
            zJVar.jC();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        com.bytedance.adsdk.ugeno.zJ zJVar = this.zJ;
        if (zJVar != null) {
            zJVar.Ry(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        com.bytedance.adsdk.ugeno.zJ zJVar = this.zJ;
        if (zJVar != null) {
            zJVar.KN();
        }
        if (!(getParent() instanceof jC)) {
            Ry(View.MeasureSpec.makeMeasureSpec(i12 - i10, 1073741824), View.MeasureSpec.makeMeasureSpec(i13 - i11, 1073741824));
        }
        Ry(this.tU, 0.0f, 0.0f);
        com.bytedance.adsdk.ugeno.zJ zJVar2 = this.zJ;
        if (zJVar2 != null) {
            zJVar2.Ry(i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        if (!(getParent() instanceof jC)) {
            Ry(i10, i11);
        }
        com.bytedance.adsdk.ugeno.zJ zJVar = this.zJ;
        if (zJVar != null) {
            int[] Ry2 = zJVar.Ry(i10, i11);
            setMeasuredDimension(Ry2[0], Ry2[1]);
        } else {
            setMeasuredDimension(Math.round(this.tU.ISU()), Math.round(this.tU.jC()));
        }
        com.bytedance.adsdk.ugeno.zJ zJVar2 = this.zJ;
        if (zJVar2 != null) {
            zJVar2.QlQ();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        com.bytedance.adsdk.ugeno.zJ zJVar = this.zJ;
        if (zJVar != null) {
            zJVar.tU(i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            Ry(getChildAt(i10), false);
        }
        super.removeAllViews();
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        int childCount = getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            Ry(getChildAt(i10), true);
        }
        super.removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        Ry(view, false);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i10) {
        Ry(getChildAt(i10), false);
        super.removeViewAt(i10);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        Ry(view, true);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i10, int i11) {
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            Ry(getChildAt(i12), false);
        }
        super.removeViews(i10, i11);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i10, int i11) {
        for (int i12 = i10; i12 < i10 + i11; i12++) {
            Ry(getChildAt(i12), true);
        }
        super.removeViewsInLayout(i10, i11);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        this.LbE.Ry(i10);
    }

    public void setBorderRadius(float f10) {
        this.LbE.Ry(f10);
    }

    public void setRipple(float f10) {
        com.bytedance.adsdk.ugeno.Ry.KN kn2 = this.LbE;
        if (kn2 != null) {
            kn2.tU(f10);
        }
    }

    public void setRubIn(float f10) {
        com.bytedance.adsdk.ugeno.Ry.KN kn2 = this.LbE;
        if (kn2 != null) {
            kn2.QlQ(f10);
        }
    }

    public void setShine(float f10) {
        com.bytedance.adsdk.ugeno.Ry.KN kn2 = this.LbE;
        if (kn2 != null) {
            kn2.zJ(f10);
        }
    }

    public void setStretch(float f10) {
        com.bytedance.adsdk.ugeno.Ry.KN kn2 = this.LbE;
        if (kn2 != null) {
            kn2.LbE(f10);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.tU.tU
    public void tU(int i10) {
        AC ac2 = this.tU;
        if (ac2 != null) {
            tU(ac2, i10);
            requestLayout();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.tU.tU
    public void zJ(View view, int i10) {
        LbE(view, i10);
    }

    public jC(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.LbE = new com.bytedance.adsdk.ugeno.Ry.KN(this);
        AC Ry2 = yN.Ry();
        this.tU = Ry2;
        this.Ry = new HashMap();
        Ry2.Ry(this);
        Ry2.Ry((QM) new tU());
        Ry((Ry) generateDefaultLayoutParams(), Ry2, this);
    }

    @Override // com.bytedance.adsdk.ugeno.tU.tU
    public void Ry(int i10) {
        AC ac2 = this.tU;
        if (ac2 != null) {
            Ry(ac2, i10);
            requestLayout();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.tU.tU
    public void tU(View view, int i10) {
        AC Ry2;
        if (view == null || (Ry2 = Ry(view)) == null) {
            return;
        }
        tU(Ry2, i10);
        view.requestLayout();
    }

    @Override // com.bytedance.adsdk.ugeno.tU.tU
    public void Ry(View view, int i10) {
        AC Ry2;
        if (view == null || (Ry2 = Ry(view)) == null) {
            return;
        }
        Ry(Ry2, i10);
        view.requestLayout();
    }

    private void tU(AC ac2, int i10) {
        if (i10 == -1) {
            ac2.ISU(100.0f);
        } else if (i10 == -2) {
            ac2.LbE();
        } else {
            ac2.KN(i10);
        }
    }

    private void Ry(AC ac2, int i10) {
        if (i10 == -1) {
            ac2.QlQ(100.0f);
        } else if (i10 == -2) {
            ac2.zJ();
        } else {
            ac2.LbE(i10);
        }
    }

    /* loaded from: classes.dex */
    public static class tU implements QM {
        @Override // com.bytedance.adsdk.ugeno.yoga.QM
        public long Ry(AC ac2, float f10, BOt bOt, float f11, BOt bOt2) {
            View view = (View) ac2.QM();
            if (view != null && !(view instanceof jC)) {
                view.measure(View.MeasureSpec.makeMeasureSpec((int) f10, Ry(bOt)), View.MeasureSpec.makeMeasureSpec((int) f11, Ry(bOt2)));
                return jOT.Ry(view.getMeasuredWidth(), view.getMeasuredHeight());
            }
            return jOT.Ry(0, 0);
        }

        private int Ry(BOt bOt) {
            if (bOt == BOt.AT_MOST) {
                return Integer.MIN_VALUE;
            }
            return bOt == BOt.EXACTLY ? 1073741824 : 0;
        }
    }

    /* loaded from: classes.dex */
    public static class Ry extends ViewGroup.LayoutParams {
        private float AC;
        private float ACI;
        private float BOt;
        private float FtF;
        private float ISU;
        private float KN;
        private float LbE;
        private float QM;
        private float QlQ;
        SparseArray<Float> Ry;
        private float fzd;
        private float jC;
        private float jOT;

        /* renamed from: kj  reason: collision with root package name */
        private float f10652kj;
        private float pjf;
        SparseArray<String> tU;
        private float vv;
        private float yN;
        private float zJ;

        public Ry(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            if (layoutParams instanceof Ry) {
                Ry ry = (Ry) layoutParams;
                this.Ry = ry.Ry.clone();
                this.tU = ry.tU.clone();
                return;
            }
            this.Ry = new SparseArray<>();
            this.tU = new SparseArray<>();
            if (layoutParams.width >= 0) {
                this.Ry.put(15, Float.valueOf(((ViewGroup.LayoutParams) this).width));
            }
            if (layoutParams.height >= 0) {
                this.Ry.put(16, Float.valueOf(((ViewGroup.LayoutParams) this).height));
            }
        }

        public void AC(float f10) {
            this.LbE = f10;
            this.Ry.put(18, Float.valueOf(f10));
        }

        public void BOt(float f10) {
            this.pjf = f10;
            this.Ry.put(13, Float.valueOf(f10));
        }

        public void FtF(float f10) {
            this.vv = f10;
            this.Ry.put(28, Float.valueOf(f10));
        }

        public void ISU(float f10) {
            this.yN = f10;
            this.Ry.put(10, Float.valueOf(f10));
        }

        public void KN(float f10) {
            this.AC = f10;
            this.Ry.put(14, Float.valueOf(f10));
        }

        public void LbE(float f10) {
            this.BOt = f10;
            this.Ry.put(8, Float.valueOf(f10));
        }

        public void QM(float f10) {
            this.f10652kj = f10;
            this.Ry.put(12, Float.valueOf(f10));
        }

        public void QlQ(float f10) {
            this.jOT = f10;
            this.Ry.put(9, Float.valueOf(f10));
        }

        public void Ry(float f10) {
            this.ISU = f10;
            this.Ry.put(5, Float.valueOf(f10));
        }

        public void fzd(float f10) {
            this.KN = f10;
            this.Ry.put(20, Float.valueOf(f10));
        }

        public void jC(float f10) {
            this.fzd = f10;
            this.Ry.put(11, Float.valueOf(f10));
        }

        public void jOT(float f10) {
            this.zJ = f10;
            this.Ry.put(17, Float.valueOf(f10));
        }

        public void kj(float f10) {
            this.FtF = f10;
            this.Ry.put(25, Float.valueOf(f10));
        }

        public void pjf(float f10) {
            this.ACI = f10;
            this.Ry.put(27, Float.valueOf(f10));
        }

        public void tU(float f10) {
            this.jC = f10;
            this.Ry.put(6, Float.valueOf(f10));
        }

        public void yN(float f10) {
            this.QlQ = f10;
            this.Ry.put(19, Float.valueOf(f10));
        }

        public void zJ(float f10) {
            this.QM = f10;
            this.Ry.put(7, Float.valueOf(f10));
        }

        public Ry(int i10, int i11) {
            super(i10, i11);
            this.Ry = new SparseArray<>();
            this.tU = new SparseArray<>();
            if (i10 == -2 || i10 == -1 || i10 >= 0) {
                this.Ry.put(15, Float.valueOf(i10));
            }
            if (i11 == -2 || i11 == -1 || i11 >= 0) {
                this.Ry.put(16, Float.valueOf(i11));
            }
        }
    }

    private void Ry(AC ac2) {
        if (ac2.tU() != null) {
            Ry(ac2.tU());
        } else {
            ac2.Ry(Float.NaN, Float.NaN);
        }
    }

    private void Ry(View view, boolean z10) {
        AC ac2 = this.Ry.get(view);
        if (ac2 == null) {
            return;
        }
        AC tU2 = ac2.tU();
        int i10 = 0;
        while (true) {
            if (i10 >= tU2.Ry()) {
                break;
            } else if (tU2.Ry(i10).equals(ac2)) {
                tU2.tU(i10);
                break;
            } else {
                i10++;
            }
        }
        ac2.Ry((Object) null);
        this.Ry.remove(view);
        if (z10) {
            this.tU.Ry(Float.NaN, Float.NaN);
        }
    }

    private void Ry(AC ac2, float f10, float f11) {
        View view = (View) ac2.QM();
        if (view != null && view != this) {
            if (view.getVisibility() == 8) {
                return;
            }
            int round = Math.round(ac2.QlQ() + f10);
            int round2 = Math.round(ac2.KN() + f11);
            view.measure(View.MeasureSpec.makeMeasureSpec(Math.round(ac2.ISU()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.round(ac2.jC()), 1073741824));
            view.layout(round, round2, view.getMeasuredWidth() + round, view.getMeasuredHeight() + round2);
        }
        int Ry2 = ac2.Ry();
        for (int i10 = 0; i10 < Ry2; i10++) {
            if (equals(view)) {
                Ry(ac2.Ry(i10), f10, f11);
            } else if (!(view instanceof jC)) {
                Ry(ac2.Ry(i10), ac2.QlQ() + f10, ac2.KN() + f11);
            }
        }
    }

    private void Ry(int i10, int i11) {
        int size = View.MeasureSpec.getSize(i10);
        int size2 = View.MeasureSpec.getSize(i11);
        int mode = View.MeasureSpec.getMode(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        if (mode2 == 1073741824) {
            this.tU.KN(size2);
        }
        if (mode == 1073741824) {
            this.tU.LbE(size);
        }
        if (mode2 == Integer.MIN_VALUE) {
            this.tU.jOT(size2);
        }
        if (mode == Integer.MIN_VALUE) {
            this.tU.BOt(size);
        }
        this.tU.Ry(Float.NaN, Float.NaN);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static void Ry(Ry ry, AC ac2, View view) {
        if (view.getResources().getConfiguration().getLayoutDirection() == 1) {
            ac2.Ry(LbE.RTL);
        }
        Drawable background = view.getBackground();
        if (background != null) {
            Rect rect = new Rect();
            if (background.getPadding(rect)) {
                ac2.tU(QlQ.LEFT, rect.left);
                ac2.tU(QlQ.TOP, rect.top);
                ac2.tU(QlQ.RIGHT, rect.right);
                ac2.tU(QlQ.BOTTOM, rect.bottom);
            }
        }
        for (int i10 = 0; i10 < ry.Ry.size(); i10++) {
            int keyAt = ry.Ry.keyAt(i10);
            float floatValue = ry.Ry.valueAt(i10).floatValue();
            if (keyAt == 4) {
                ac2.zJ(com.bytedance.adsdk.ugeno.yoga.tU.Ry(Math.round(floatValue)));
            } else if (keyAt == 0) {
                ac2.Ry(com.bytedance.adsdk.ugeno.yoga.tU.Ry(Math.round(floatValue)));
            } else if (keyAt == 9) {
                ac2.tU(com.bytedance.adsdk.ugeno.yoga.tU.Ry(Math.round(floatValue)));
            } else if (keyAt == 25) {
                ac2.AC(floatValue);
            } else if (keyAt == 8) {
                ac2.zJ(floatValue);
            } else if (keyAt == 1) {
                ac2.Ry(KN.Ry(Math.round(floatValue)));
            } else if (keyAt == 6) {
                ac2.Ry(floatValue);
            } else if (keyAt == 7) {
                ac2.tU(floatValue);
            } else if (keyAt == 16) {
                if (floatValue == -1.0f) {
                    ac2.ISU(100.0f);
                } else if (floatValue == -2.0f) {
                    ac2.LbE();
                } else {
                    ac2.KN(floatValue);
                }
            } else if (keyAt == 18) {
                ac2.Ry(QlQ.LEFT, floatValue);
            } else if (keyAt == 3) {
                ac2.Ry(ISU.Ry(Math.round(floatValue)));
            } else if (keyAt == 17) {
                ac2.Ry(QlQ.TOP, floatValue);
            } else if (keyAt == 20) {
                ac2.Ry(QlQ.RIGHT, floatValue);
            } else if (keyAt == 19) {
                ac2.Ry(QlQ.BOTTOM, floatValue);
            } else if (keyAt == 28) {
                ac2.QM(floatValue);
            } else if (keyAt == 27) {
                ac2.jC(floatValue);
            } else if (keyAt == 22) {
                ac2.tU(QlQ.LEFT, floatValue);
            } else if (keyAt == 21) {
                ac2.tU(QlQ.TOP, floatValue);
            } else if (keyAt == 24) {
                ac2.tU(QlQ.RIGHT, floatValue);
            } else if (keyAt == 23) {
                ac2.tU(QlQ.BOTTOM, floatValue);
            } else if (keyAt == 11) {
                ac2.zJ(QlQ.LEFT, floatValue);
            } else if (keyAt == 10) {
                ac2.zJ(QlQ.TOP, floatValue);
            } else if (keyAt == 13) {
                ac2.zJ(QlQ.RIGHT, floatValue);
            } else if (keyAt == 12) {
                ac2.zJ(QlQ.BOTTOM, floatValue);
            } else if (keyAt == 14) {
                ac2.Ry(kj.Ry(Math.round(floatValue)));
            } else if (keyAt == 15) {
                if (floatValue == -1.0f) {
                    ac2.QlQ(100.0f);
                } else if (floatValue == -2.0f) {
                    ac2.zJ();
                } else {
                    ac2.LbE(floatValue);
                }
            } else if (keyAt == 2) {
                ac2.Ry(pjf.Ry(Math.round(floatValue)));
            }
        }
    }

    public void Ry(com.bytedance.adsdk.ugeno.tU.zJ zJVar) {
        this.zJ = zJVar;
    }
}
