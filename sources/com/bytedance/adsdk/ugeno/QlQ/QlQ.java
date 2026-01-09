package com.bytedance.adsdk.ugeno.QlQ;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.ISU.ISU;
import com.bytedance.adsdk.ugeno.QlQ.LbE;
import java.util.ArrayList;
import java.util.List;
import okhttp3.internal.http2.Http2Connection;
/* loaded from: classes.dex */
public class QlQ extends ViewGroup implements com.bytedance.adsdk.ugeno.QlQ.Ry {
    private int AC;
    private LbE.Ry ACI;
    private int BOt;
    private com.bytedance.adsdk.ugeno.zJ FtF;
    private Drawable ISU;
    private int KN;
    private int LbE;
    private int QM;
    private int QlQ;
    private int Ry;
    private SparseIntArray fzd;
    private Drawable jC;
    private int jOT;

    /* renamed from: kj  reason: collision with root package name */
    private LbE f10617kj;
    private List<zJ> pjf;
    private int tU;
    private int[] yN;
    private int zJ;

    /* loaded from: classes.dex */
    public static class Ry extends ViewGroup.MarginLayoutParams implements tU {
        public static final Parcelable.Creator<Ry> CREATOR = new Parcelable.Creator<Ry>() { // from class: com.bytedance.adsdk.ugeno.QlQ.QlQ.Ry.1
            @Override // android.os.Parcelable.Creator
            /* renamed from: Ry */
            public Ry createFromParcel(Parcel parcel) {
                return new Ry(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: Ry */
            public Ry[] newArray(int i10) {
                return new Ry[i10];
            }
        };
        private boolean BOt;
        private int ISU;
        private int KN;
        private int LbE;
        private int QM;
        private float QlQ;
        private int Ry;
        private int jC;
        private float tU;
        private float zJ;

        public Ry(Ry ry) {
            super((ViewGroup.MarginLayoutParams) ry);
            this.Ry = 1;
            this.tU = 0.0f;
            this.zJ = 0.0f;
            this.LbE = -1;
            this.QlQ = -1.0f;
            this.KN = -1;
            this.ISU = -1;
            this.jC = 16777215;
            this.QM = 16777215;
            this.Ry = ry.Ry;
            this.tU = ry.tU;
            this.zJ = ry.zJ;
            this.LbE = ry.LbE;
            this.QlQ = ry.QlQ;
            this.KN = ry.KN;
            this.ISU = ry.ISU;
            this.jC = ry.jC;
            this.QM = ry.QM;
            this.BOt = ry.BOt;
        }

        @Override // com.bytedance.adsdk.ugeno.QlQ.tU
        public float AC() {
            return this.QlQ;
        }

        @Override // com.bytedance.adsdk.ugeno.QlQ.tU
        public int BOt() {
            return this.QM;
        }

        @Override // com.bytedance.adsdk.ugeno.QlQ.tU
        public int ISU() {
            return this.KN;
        }

        @Override // com.bytedance.adsdk.ugeno.QlQ.tU
        public int KN() {
            return this.LbE;
        }

        @Override // com.bytedance.adsdk.ugeno.QlQ.tU
        public float LbE() {
            return this.tU;
        }

        @Override // com.bytedance.adsdk.ugeno.QlQ.tU
        public int QM() {
            return this.jC;
        }

        @Override // com.bytedance.adsdk.ugeno.QlQ.tU
        public float QlQ() {
            return this.zJ;
        }

        @Override // com.bytedance.adsdk.ugeno.QlQ.tU
        public int Ry() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.bytedance.adsdk.ugeno.QlQ.tU
        public int fzd() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.QlQ.tU
        public int jC() {
            return this.ISU;
        }

        @Override // com.bytedance.adsdk.ugeno.QlQ.tU
        public boolean jOT() {
            return this.BOt;
        }

        @Override // com.bytedance.adsdk.ugeno.QlQ.tU
        public int kj() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.QlQ.tU
        public int pjf() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.QlQ.tU
        public int tU() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeInt(this.Ry);
            parcel.writeFloat(this.tU);
            parcel.writeFloat(this.zJ);
            parcel.writeInt(this.LbE);
            parcel.writeFloat(this.QlQ);
            parcel.writeInt(this.KN);
            parcel.writeInt(this.ISU);
            parcel.writeInt(this.jC);
            parcel.writeInt(this.QM);
            parcel.writeByte(this.BOt ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.bytedance.adsdk.ugeno.QlQ.tU
        public int yN() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.QlQ.tU
        public int zJ() {
            return this.Ry;
        }

        public void LbE(int i10) {
            this.LbE = i10;
        }

        public void Ry(float f10) {
            this.tU = f10;
        }

        public void tU(float f10) {
            this.zJ = f10;
        }

        public void zJ(int i10) {
            this.Ry = i10;
        }

        @Override // com.bytedance.adsdk.ugeno.QlQ.tU
        public void Ry(int i10) {
            this.KN = i10;
        }

        @Override // com.bytedance.adsdk.ugeno.QlQ.tU
        public void tU(int i10) {
            this.ISU = i10;
        }

        public void zJ(float f10) {
            this.QlQ = f10;
        }

        public Ry(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.Ry = 1;
            this.tU = 0.0f;
            this.zJ = 0.0f;
            this.LbE = -1;
            this.QlQ = -1.0f;
            this.KN = -1;
            this.ISU = -1;
            this.jC = 16777215;
            this.QM = 16777215;
        }

        public Ry(int i10, int i11) {
            super(new ViewGroup.LayoutParams(i10, i11));
            this.Ry = 1;
            this.tU = 0.0f;
            this.zJ = 0.0f;
            this.LbE = -1;
            this.QlQ = -1.0f;
            this.KN = -1;
            this.ISU = -1;
            this.jC = 16777215;
            this.QM = 16777215;
        }

        public Ry(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.Ry = 1;
            this.tU = 0.0f;
            this.zJ = 0.0f;
            this.LbE = -1;
            this.QlQ = -1.0f;
            this.KN = -1;
            this.ISU = -1;
            this.jC = 16777215;
            this.QM = 16777215;
        }

        protected Ry(Parcel parcel) {
            super(0, 0);
            this.Ry = 1;
            this.tU = 0.0f;
            this.zJ = 0.0f;
            this.LbE = -1;
            this.QlQ = -1.0f;
            this.KN = -1;
            this.ISU = -1;
            this.jC = 16777215;
            this.QM = 16777215;
            this.Ry = parcel.readInt();
            this.tU = parcel.readFloat();
            this.zJ = parcel.readFloat();
            this.LbE = parcel.readInt();
            this.QlQ = parcel.readFloat();
            this.KN = parcel.readInt();
            this.ISU = parcel.readInt();
            this.jC = parcel.readInt();
            this.QM = parcel.readInt();
            this.BOt = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    public QlQ(Context context) {
        super(context, null);
        this.KN = -1;
        this.f10617kj = new LbE(this);
        this.pjf = new ArrayList();
        this.ACI = new LbE.Ry();
    }

    private boolean KN(int i10) {
        if (i10 >= 0 && i10 < this.pjf.size()) {
            for (int i11 = i10 + 1; i11 < this.pjf.size(); i11++) {
                if (this.pjf.get(i11).tU() > 0) {
                    return false;
                }
            }
            if (Ry()) {
                if ((this.QM & 4) == 0) {
                    return false;
                }
                return true;
            } else if ((this.BOt & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    private boolean LbE(int i10, int i11) {
        return QlQ(i10, i11) ? Ry() ? (this.BOt & 1) != 0 : (this.QM & 1) != 0 : Ry() ? (this.BOt & 2) != 0 : (this.QM & 2) != 0;
    }

    private boolean QlQ(int i10, int i11) {
        for (int i12 = 1; i12 <= i11; i12++) {
            View zJ = zJ(i10 - i12);
            if (zJ != null && zJ.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.adsdk.ugeno.QlQ.Ry
    public int Ry(View view) {
        return 0;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (this.fzd == null) {
            this.fzd = new SparseIntArray(getChildCount());
        }
        this.yN = this.f10617kj.Ry(view, i10, layoutParams, this.fzd);
        super.addView(view, i10, layoutParams);
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof Ry;
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof Ry) {
            return new Ry((Ry) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new Ry((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new Ry(layoutParams);
    }

    @Override // com.bytedance.adsdk.ugeno.QlQ.Ry
    public int getAlignContent() {
        return this.QlQ;
    }

    @Override // com.bytedance.adsdk.ugeno.QlQ.Ry
    public int getAlignItems() {
        return this.LbE;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.ISU;
    }

    public Drawable getDividerDrawableVertical() {
        return this.jC;
    }

    @Override // com.bytedance.adsdk.ugeno.QlQ.Ry
    public int getFlexDirection() {
        return this.Ry;
    }

    @Override // com.bytedance.adsdk.ugeno.QlQ.Ry
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<zJ> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.pjf.size());
        for (zJ zJVar : this.pjf) {
            if (zJVar.tU() != 0) {
                arrayList.add(zJVar);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.adsdk.ugeno.QlQ.Ry
    public List<zJ> getFlexLinesInternal() {
        return this.pjf;
    }

    @Override // com.bytedance.adsdk.ugeno.QlQ.Ry
    public int getFlexWrap() {
        return this.tU;
    }

    public int getJustifyContent() {
        return this.zJ;
    }

    @Override // com.bytedance.adsdk.ugeno.QlQ.Ry
    public int getLargestMainSize() {
        int i10 = Integer.MIN_VALUE;
        for (zJ zJVar : this.pjf) {
            i10 = Math.max(i10, zJVar.QlQ);
        }
        return i10;
    }

    @Override // com.bytedance.adsdk.ugeno.QlQ.Ry
    public int getMaxLine() {
        return this.KN;
    }

    public int getShowDividerHorizontal() {
        return this.QM;
    }

    public int getShowDividerVertical() {
        return this.BOt;
    }

    @Override // com.bytedance.adsdk.ugeno.QlQ.Ry
    public int getSumOfCrossSize() {
        int i10;
        int i11;
        int size = this.pjf.size();
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            zJ zJVar = this.pjf.get(i13);
            if (LbE(i13)) {
                if (Ry()) {
                    i11 = this.jOT;
                } else {
                    i11 = this.AC;
                }
                i12 += i11;
            }
            if (KN(i13)) {
                if (Ry()) {
                    i10 = this.jOT;
                } else {
                    i10 = this.AC;
                }
                i12 += i10;
            }
            i12 += zJVar.ISU;
        }
        return i12;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.adsdk.ugeno.zJ zJVar = this.FtF;
        if (zJVar != null) {
            zJVar.ISU();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.ugeno.zJ zJVar = this.FtF;
        if (zJVar != null) {
            zJVar.jC();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        boolean z10;
        boolean z11;
        if (this.jC == null && this.ISU == null) {
            return;
        }
        if (this.QM == 0 && this.BOt == 0) {
            return;
        }
        int Ry2 = ISU.Ry(this);
        int i10 = this.Ry;
        boolean z12 = false;
        boolean z13 = true;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        if (Ry2 == 1) {
                            z12 = true;
                        }
                        if (this.tU == 2) {
                            z12 = !z12;
                        }
                        tU(canvas, z12, true);
                        return;
                    }
                    return;
                }
                if (Ry2 != 1) {
                    z13 = false;
                }
                if (this.tU == 2) {
                    z13 = !z13;
                }
                tU(canvas, z13, false);
                return;
            }
            if (Ry2 != 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (this.tU == 2) {
                z12 = true;
            }
            Ry(canvas, z11, z12);
            return;
        }
        if (Ry2 == 1) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (this.tU == 2) {
            z12 = true;
        }
        Ry(canvas, z10, z12);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        com.bytedance.adsdk.ugeno.zJ zJVar = this.FtF;
        if (zJVar != null) {
            zJVar.KN();
        }
        int Ry2 = ISU.Ry(this);
        int i14 = this.Ry;
        boolean z15 = false;
        if (i14 != 0) {
            if (i14 != 1) {
                if (i14 != 2) {
                    if (i14 == 3) {
                        if (Ry2 == 1) {
                            z15 = true;
                        }
                        if (this.tU == 2) {
                            z14 = !z15;
                        } else {
                            z14 = z15;
                        }
                        Ry(z14, true, i10, i11, i12, i13);
                    } else {
                        throw new IllegalStateException("Invalid flex direction is set: " + this.Ry);
                    }
                } else {
                    if (Ry2 == 1) {
                        z15 = true;
                    }
                    if (this.tU == 2) {
                        z13 = !z15;
                    } else {
                        z13 = z15;
                    }
                    Ry(z13, false, i10, i11, i12, i13);
                }
            } else {
                if (Ry2 != 1) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                Ry(z12, i10, i11, i12, i13);
            }
        } else {
            if (Ry2 == 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            Ry(z11, i10, i11, i12, i13);
        }
        com.bytedance.adsdk.ugeno.zJ zJVar2 = this.FtF;
        if (zJVar2 != null) {
            zJVar2.Ry(i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        com.bytedance.adsdk.ugeno.zJ zJVar = this.FtF;
        if (zJVar != null) {
            int[] Ry2 = zJVar.Ry(i10, i11);
            Ry(Ry2[0], Ry2[1]);
        } else {
            Ry(i10, i11);
        }
        com.bytedance.adsdk.ugeno.zJ zJVar2 = this.FtF;
        if (zJVar2 != null) {
            zJVar2.QlQ();
        }
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        com.bytedance.adsdk.ugeno.zJ zJVar = this.FtF;
        if (zJVar != null) {
            zJVar.tU(i10, i11, i12, i13);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
    }

    public void setAlignContent(int i10) {
        if (this.QlQ != i10) {
            this.QlQ = i10;
            requestLayout();
        }
    }

    public void setAlignItems(int i10) {
        if (this.LbE != i10) {
            this.LbE = i10;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.ISU) {
            return;
        }
        this.ISU = drawable;
        if (drawable != null) {
            this.jOT = drawable.getIntrinsicHeight();
        } else {
            this.jOT = 0;
        }
        tU();
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.jC) {
            return;
        }
        this.jC = drawable;
        if (drawable != null) {
            this.AC = drawable.getIntrinsicWidth();
        } else {
            this.AC = 0;
        }
        tU();
        requestLayout();
    }

    public void setFlexDirection(int i10) {
        if (this.Ry != i10) {
            this.Ry = i10;
            requestLayout();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.QlQ.Ry
    public void setFlexLines(List<zJ> list) {
        this.pjf = list;
    }

    public void setFlexWrap(int i10) {
        if (this.tU != i10) {
            this.tU = i10;
            requestLayout();
        }
    }

    public void setJustifyContent(int i10) {
        if (this.zJ != i10) {
            this.zJ = i10;
            requestLayout();
        }
    }

    public void setMaxLine(int i10) {
        if (this.KN != i10) {
            this.KN = i10;
            requestLayout();
        }
    }

    public void setShowDivider(int i10) {
        setShowDividerVertical(i10);
        setShowDividerHorizontal(i10);
    }

    public void setShowDividerHorizontal(int i10) {
        if (i10 != this.QM) {
            this.QM = i10;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i10) {
        if (i10 != this.BOt) {
            this.BOt = i10;
            requestLayout();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.QlQ.Ry
    public View tU(int i10) {
        return zJ(i10);
    }

    public View zJ(int i10) {
        if (i10 >= 0) {
            int[] iArr = this.yN;
            if (i10 >= iArr.length) {
                return null;
            }
            return getChildAt(iArr[i10]);
        }
        return null;
    }

    private void Ry(int i10, int i11) {
        if (this.fzd == null) {
            this.fzd = new SparseIntArray(getChildCount());
        }
        if (this.f10617kj.tU(this.fzd)) {
            this.yN = this.f10617kj.Ry(this.fzd);
        }
        int i12 = this.Ry;
        if (i12 == 0 || i12 == 1) {
            tU(i10, i11);
        } else if (i12 != 2 && i12 != 3) {
            throw new IllegalStateException("Invalid value for the flex direction is set: " + this.Ry);
        } else {
            zJ(i10, i11);
        }
    }

    private void tU(int i10, int i11) {
        this.pjf.clear();
        this.ACI.Ry();
        this.f10617kj.Ry(this.ACI, i10, i11);
        this.pjf = this.ACI.Ry;
        this.f10617kj.Ry(i10, i11);
        if (this.LbE == 3) {
            for (zJ zJVar : this.pjf) {
                int i12 = Integer.MIN_VALUE;
                for (int i13 = 0; i13 < zJVar.jC; i13++) {
                    View zJ = zJ(zJVar.f10618kj + i13);
                    if (zJ != null && zJ.getVisibility() != 8) {
                        Ry ry = (Ry) zJ.getLayoutParams();
                        if (this.tU != 2) {
                            i12 = Math.max(i12, zJ.getMeasuredHeight() + Math.max(zJVar.AC - zJ.getBaseline(), ((ViewGroup.MarginLayoutParams) ry).topMargin) + ((ViewGroup.MarginLayoutParams) ry).bottomMargin);
                        } else {
                            i12 = Math.max(i12, zJ.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) ry).topMargin + Math.max((zJVar.AC - zJ.getMeasuredHeight()) + zJ.getBaseline(), ((ViewGroup.MarginLayoutParams) ry).bottomMargin));
                        }
                    }
                }
                zJVar.ISU = i12;
            }
        }
        this.f10617kj.tU(i10, i11, getPaddingTop() + getPaddingBottom());
        this.f10617kj.Ry();
        Ry(this.Ry, i10, i11, this.ACI.tU);
    }

    private boolean QlQ(int i10) {
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.pjf.get(i11).tU() > 0) {
                return false;
            }
        }
        return true;
    }

    private void zJ(int i10, int i11) {
        this.pjf.clear();
        this.ACI.Ry();
        this.f10617kj.tU(this.ACI, i10, i11);
        this.pjf = this.ACI.Ry;
        this.f10617kj.Ry(i10, i11);
        this.f10617kj.tU(i10, i11, getPaddingLeft() + getPaddingRight());
        this.f10617kj.Ry();
        Ry(this.Ry, i10, i11, this.ACI.tU);
    }

    private boolean LbE(int i10) {
        if (i10 >= 0 && i10 < this.pjf.size()) {
            if (QlQ(i10)) {
                return Ry() ? (this.QM & 1) != 0 : (this.BOt & 1) != 0;
            } else if (Ry()) {
                return (this.QM & 2) != 0;
            } else if ((this.BOt & 2) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.adsdk.ugeno.QlQ.Ry
    public View Ry(int i10) {
        return getChildAt(i10);
    }

    private void Ry(int i10, int i11, int i12, int i13) {
        int sumOfCrossSize;
        int largestMainSize;
        int resolveSizeAndState;
        int resolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        if (i10 == 0 || i10 == 1) {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        } else if (i10 != 2 && i10 != 3) {
            throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(i10)));
        } else {
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i13 = View.combineMeasuredStates(i13, Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE);
            } else {
                size = largestMainSize;
            }
            resolveSizeAndState = View.resolveSizeAndState(size, i11, i13);
        } else if (mode == 0) {
            resolveSizeAndState = View.resolveSizeAndState(largestMainSize, i11, i13);
        } else if (mode == 1073741824) {
            if (size < largestMainSize) {
                i13 = View.combineMeasuredStates(i13, Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE);
            }
            resolveSizeAndState = View.resolveSizeAndState(size, i11, i13);
        } else {
            throw new IllegalStateException("Unknown width mode is set: ".concat(String.valueOf(mode)));
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < sumOfCrossSize) {
                i13 = View.combineMeasuredStates(i13, 256);
            } else {
                size2 = sumOfCrossSize;
            }
            resolveSizeAndState2 = View.resolveSizeAndState(size2, i12, i13);
        } else if (mode2 == 0) {
            resolveSizeAndState2 = View.resolveSizeAndState(sumOfCrossSize, i12, i13);
        } else if (mode2 == 1073741824) {
            if (size2 < sumOfCrossSize) {
                i13 = View.combineMeasuredStates(i13, 256);
            }
            resolveSizeAndState2 = View.resolveSizeAndState(size2, i12, i13);
        } else {
            throw new IllegalStateException("Unknown height mode is set: ".concat(String.valueOf(mode2)));
        }
        setMeasuredDimension(resolveSizeAndState, resolveSizeAndState2);
    }

    private void tU(Canvas canvas, boolean z10, boolean z11) {
        int i10;
        int i11;
        int bottom;
        int top;
        int paddingTop = getPaddingTop();
        int max = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.pjf.size();
        for (int i12 = 0; i12 < size; i12++) {
            zJ zJVar = this.pjf.get(i12);
            for (int i13 = 0; i13 < zJVar.jC; i13++) {
                int i14 = zJVar.f10618kj + i13;
                View zJ = zJ(i14);
                if (zJ != null && zJ.getVisibility() != 8) {
                    Ry ry = (Ry) zJ.getLayoutParams();
                    if (LbE(i14, i13)) {
                        if (z11) {
                            top = zJ.getBottom() + ((ViewGroup.MarginLayoutParams) ry).bottomMargin;
                        } else {
                            top = (zJ.getTop() - ((ViewGroup.MarginLayoutParams) ry).topMargin) - this.jOT;
                        }
                        tU(canvas, zJVar.Ry, top, zJVar.ISU);
                    }
                    if (i13 == zJVar.jC - 1 && (this.QM & 4) > 0) {
                        if (z11) {
                            bottom = (zJ.getTop() - ((ViewGroup.MarginLayoutParams) ry).topMargin) - this.jOT;
                        } else {
                            bottom = zJ.getBottom() + ((ViewGroup.MarginLayoutParams) ry).bottomMargin;
                        }
                        tU(canvas, zJVar.Ry, bottom, zJVar.ISU);
                    }
                }
            }
            if (LbE(i12)) {
                if (z10) {
                    i11 = zJVar.zJ;
                } else {
                    i11 = zJVar.Ry - this.AC;
                }
                Ry(canvas, i11, paddingTop, max);
            }
            if (KN(i12) && (this.BOt & 4) > 0) {
                if (z10) {
                    i10 = zJVar.Ry - this.AC;
                } else {
                    i10 = zJVar.zJ;
                }
                Ry(canvas, i10, paddingTop, max);
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.QlQ.Ry
    public boolean Ry() {
        int i10 = this.Ry;
        return i10 == 0 || i10 == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void Ry(boolean r29, int r30, int r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.QlQ.QlQ.Ry(boolean, int, int, int, int):void");
    }

    private void tU(Canvas canvas, int i10, int i11, int i12) {
        Drawable drawable = this.ISU;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i10, i11, i12 + i10, this.jOT + i11);
        this.ISU.draw(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.QlQ.Ry
    public int tU(int i10, int i11, int i12) {
        return ViewGroup.getChildMeasureSpec(i10, i11, i12);
    }

    private void tU() {
        if (this.ISU == null && this.jC == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void Ry(boolean r30, boolean r31, int r32, int r33, int r34, int r35) {
        /*
            Method dump skipped, instructions count: 536
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.QlQ.QlQ.Ry(boolean, boolean, int, int, int, int):void");
    }

    private void Ry(Canvas canvas, boolean z10, boolean z11) {
        int i10;
        int i11;
        int right;
        int left;
        int paddingLeft = getPaddingLeft();
        int max = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.pjf.size();
        for (int i12 = 0; i12 < size; i12++) {
            zJ zJVar = this.pjf.get(i12);
            for (int i13 = 0; i13 < zJVar.jC; i13++) {
                int i14 = zJVar.f10618kj + i13;
                View zJ = zJ(i14);
                if (zJ != null && zJ.getVisibility() != 8) {
                    Ry ry = (Ry) zJ.getLayoutParams();
                    if (LbE(i14, i13)) {
                        if (z10) {
                            left = zJ.getRight() + ((ViewGroup.MarginLayoutParams) ry).rightMargin;
                        } else {
                            left = (zJ.getLeft() - ((ViewGroup.MarginLayoutParams) ry).leftMargin) - this.AC;
                        }
                        Ry(canvas, left, zJVar.tU, zJVar.ISU);
                    }
                    if (i13 == zJVar.jC - 1 && (this.BOt & 4) > 0) {
                        if (z10) {
                            right = (zJ.getLeft() - ((ViewGroup.MarginLayoutParams) ry).leftMargin) - this.AC;
                        } else {
                            right = zJ.getRight() + ((ViewGroup.MarginLayoutParams) ry).rightMargin;
                        }
                        Ry(canvas, right, zJVar.tU, zJVar.ISU);
                    }
                }
            }
            if (LbE(i12)) {
                if (z11) {
                    i11 = zJVar.LbE;
                } else {
                    i11 = zJVar.tU - this.jOT;
                }
                tU(canvas, paddingLeft, i11, max);
            }
            if (KN(i12) && (this.QM & 4) > 0) {
                if (z11) {
                    i10 = zJVar.tU - this.jOT;
                } else {
                    i10 = zJVar.LbE;
                }
                tU(canvas, paddingLeft, i10, max);
            }
        }
    }

    private void Ry(Canvas canvas, int i10, int i11, int i12) {
        Drawable drawable = this.jC;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i10, i11, this.AC + i10, i12 + i11);
        this.jC.draw(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.QlQ.Ry
    public int Ry(View view, int i10, int i11) {
        int i12;
        int i13;
        if (Ry()) {
            i12 = LbE(i10, i11) ? 0 + this.AC : 0;
            if ((this.BOt & 4) <= 0) {
                return i12;
            }
            i13 = this.AC;
        } else {
            i12 = LbE(i10, i11) ? 0 + this.jOT : 0;
            if ((this.QM & 4) <= 0) {
                return i12;
            }
            i13 = this.jOT;
        }
        return i12 + i13;
    }

    @Override // com.bytedance.adsdk.ugeno.QlQ.Ry
    public void Ry(zJ zJVar) {
        if (Ry()) {
            if ((this.BOt & 4) > 0) {
                int i10 = zJVar.QlQ;
                int i11 = this.AC;
                zJVar.QlQ = i10 + i11;
                zJVar.KN += i11;
            }
        } else if ((this.QM & 4) > 0) {
            int i12 = zJVar.QlQ;
            int i13 = this.jOT;
            zJVar.QlQ = i12 + i13;
            zJVar.KN += i13;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.QlQ.Ry
    public int Ry(int i10, int i11, int i12) {
        return ViewGroup.getChildMeasureSpec(i10, i11, i12);
    }

    @Override // com.bytedance.adsdk.ugeno.QlQ.Ry
    public void Ry(View view, int i10, int i11, zJ zJVar) {
        if (LbE(i10, i11)) {
            if (Ry()) {
                int i12 = zJVar.QlQ;
                int i13 = this.AC;
                zJVar.QlQ = i12 + i13;
                zJVar.KN += i13;
                return;
            }
            int i14 = zJVar.QlQ;
            int i15 = this.jOT;
            zJVar.QlQ = i14 + i15;
            zJVar.KN += i15;
        }
    }

    public void Ry(com.bytedance.adsdk.ugeno.tU.zJ zJVar) {
        this.FtF = zJVar;
    }
}
