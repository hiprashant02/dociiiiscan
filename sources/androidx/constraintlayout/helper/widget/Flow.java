package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.e;
import androidx.constraintlayout.widget.R$styleable;
import androidx.constraintlayout.widget.h;
/* loaded from: classes.dex */
public class Flow extends h {

    /* renamed from: l  reason: collision with root package name */
    private e f4022l;

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.h, androidx.constraintlayout.widget.a
    public void m(AttributeSet attributeSet) {
        super.m(attributeSet);
        this.f4022l = new e();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.ConstraintLayout_Layout_android_orientation) {
                    this.f4022l.D2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_android_padding) {
                    this.f4022l.I1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingStart) {
                    this.f4022l.N1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingEnd) {
                    this.f4022l.K1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingLeft) {
                    this.f4022l.L1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingTop) {
                    this.f4022l.O1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingRight) {
                    this.f4022l.M1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_android_paddingBottom) {
                    this.f4022l.J1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_wrapMode) {
                    this.f4022l.I2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_horizontalStyle) {
                    this.f4022l.x2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_verticalStyle) {
                    this.f4022l.H2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_firstHorizontalStyle) {
                    this.f4022l.r2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_lastHorizontalStyle) {
                    this.f4022l.z2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_firstVerticalStyle) {
                    this.f4022l.t2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_lastVerticalStyle) {
                    this.f4022l.B2(obtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_horizontalBias) {
                    this.f4022l.v2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_firstHorizontalBias) {
                    this.f4022l.q2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_lastHorizontalBias) {
                    this.f4022l.y2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_firstVerticalBias) {
                    this.f4022l.s2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_lastVerticalBias) {
                    this.f4022l.A2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_verticalBias) {
                    this.f4022l.F2(obtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_horizontalAlign) {
                    this.f4022l.u2(obtainStyledAttributes.getInt(index, 2));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_verticalAlign) {
                    this.f4022l.E2(obtainStyledAttributes.getInt(index, 2));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_horizontalGap) {
                    this.f4022l.w2(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_verticalGap) {
                    this.f4022l.G2(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_flow_maxElementsWrap) {
                    this.f4022l.C2(obtainStyledAttributes.getInt(index, -1));
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f4215d = this.f4022l;
        s();
    }

    @Override // androidx.constraintlayout.widget.a
    public void n(ConstraintWidget constraintWidget, boolean z10) {
        this.f4022l.t1(z10);
    }

    @Override // androidx.constraintlayout.widget.a, android.view.View
    protected void onMeasure(int i10, int i11) {
        t(this.f4022l, i10, i11);
    }

    public void setFirstHorizontalBias(float f10) {
        this.f4022l.q2(f10);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i10) {
        this.f4022l.r2(i10);
        requestLayout();
    }

    public void setFirstVerticalBias(float f10) {
        this.f4022l.s2(f10);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i10) {
        this.f4022l.t2(i10);
        requestLayout();
    }

    public void setHorizontalAlign(int i10) {
        this.f4022l.u2(i10);
        requestLayout();
    }

    public void setHorizontalBias(float f10) {
        this.f4022l.v2(f10);
        requestLayout();
    }

    public void setHorizontalGap(int i10) {
        this.f4022l.w2(i10);
        requestLayout();
    }

    public void setHorizontalStyle(int i10) {
        this.f4022l.x2(i10);
        requestLayout();
    }

    public void setLastHorizontalBias(float f10) {
        this.f4022l.y2(f10);
        requestLayout();
    }

    public void setLastHorizontalStyle(int i10) {
        this.f4022l.z2(i10);
        requestLayout();
    }

    public void setLastVerticalBias(float f10) {
        this.f4022l.A2(f10);
        requestLayout();
    }

    public void setLastVerticalStyle(int i10) {
        this.f4022l.B2(i10);
        requestLayout();
    }

    public void setMaxElementsWrap(int i10) {
        this.f4022l.C2(i10);
        requestLayout();
    }

    public void setOrientation(int i10) {
        this.f4022l.D2(i10);
        requestLayout();
    }

    public void setPadding(int i10) {
        this.f4022l.I1(i10);
        requestLayout();
    }

    public void setPaddingBottom(int i10) {
        this.f4022l.J1(i10);
        requestLayout();
    }

    public void setPaddingLeft(int i10) {
        this.f4022l.L1(i10);
        requestLayout();
    }

    public void setPaddingRight(int i10) {
        this.f4022l.M1(i10);
        requestLayout();
    }

    public void setPaddingTop(int i10) {
        this.f4022l.O1(i10);
        requestLayout();
    }

    public void setVerticalAlign(int i10) {
        this.f4022l.E2(i10);
        requestLayout();
    }

    public void setVerticalBias(float f10) {
        this.f4022l.F2(f10);
        requestLayout();
    }

    public void setVerticalGap(int i10) {
        this.f4022l.G2(i10);
        requestLayout();
    }

    public void setVerticalStyle(int i10) {
        this.f4022l.H2(i10);
        requestLayout();
    }

    public void setWrapMode(int i10) {
        this.f4022l.I2(i10);
        requestLayout();
    }

    @Override // androidx.constraintlayout.widget.h
    public void t(androidx.constraintlayout.core.widgets.h hVar, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (hVar != null) {
            hVar.C1(mode, size, mode2, size2);
            setMeasuredDimension(hVar.x1(), hVar.w1());
            return;
        }
        setMeasuredDimension(0, 0);
    }
}
