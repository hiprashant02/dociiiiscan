package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
/* loaded from: classes.dex */
public class Barrier extends a {

    /* renamed from: j  reason: collision with root package name */
    private int f4115j;

    /* renamed from: k  reason: collision with root package name */
    private int f4116k;

    /* renamed from: l  reason: collision with root package name */
    private androidx.constraintlayout.core.widgets.a f4117l;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    private void t(ConstraintWidget constraintWidget, int i10, boolean z10) {
        this.f4116k = i10;
        if (z10) {
            int i11 = this.f4115j;
            if (i11 == 5) {
                this.f4116k = 1;
            } else if (i11 == 6) {
                this.f4116k = 0;
            }
        } else {
            int i12 = this.f4115j;
            if (i12 == 5) {
                this.f4116k = 0;
            } else if (i12 == 6) {
                this.f4116k = 1;
            }
        }
        if (constraintWidget instanceof androidx.constraintlayout.core.widgets.a) {
            ((androidx.constraintlayout.core.widgets.a) constraintWidget).A1(this.f4116k);
        }
    }

    public boolean getAllowsGoneWidget() {
        return this.f4117l.u1();
    }

    public int getMargin() {
        return this.f4117l.w1();
    }

    public int getType() {
        return this.f4115j;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.constraintlayout.widget.a
    public void m(AttributeSet attributeSet) {
        super.m(attributeSet);
        this.f4117l = new androidx.constraintlayout.core.widgets.a();
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.ConstraintLayout_Layout);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.ConstraintLayout_Layout_barrierDirection) {
                    setType(obtainStyledAttributes.getInt(index, 0));
                } else if (index == R$styleable.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.f4117l.z1(obtainStyledAttributes.getBoolean(index, true));
                } else if (index == R$styleable.ConstraintLayout_Layout_barrierMargin) {
                    this.f4117l.B1(obtainStyledAttributes.getDimensionPixelSize(index, 0));
                }
            }
            obtainStyledAttributes.recycle();
        }
        this.f4215d = this.f4117l;
        s();
    }

    @Override // androidx.constraintlayout.widget.a
    public void n(ConstraintWidget constraintWidget, boolean z10) {
        t(constraintWidget, this.f4115j, z10);
    }

    public void setAllowsGoneWidget(boolean z10) {
        this.f4117l.z1(z10);
    }

    public void setDpMargin(int i10) {
        androidx.constraintlayout.core.widgets.a aVar = this.f4117l;
        aVar.B1((int) ((i10 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i10) {
        this.f4117l.B1(i10);
    }

    public void setType(int i10) {
        this.f4115j = i10;
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }
}
