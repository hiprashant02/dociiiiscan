package androidx.constraintlayout.motion.widget;

import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R$styleable;
/* compiled from: MotionHelper.java */
/* loaded from: classes.dex */
public class h extends androidx.constraintlayout.widget.a implements MotionLayout.d {

    /* renamed from: j  reason: collision with root package name */
    private boolean f4092j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f4093k;

    /* renamed from: l  reason: collision with root package name */
    private float f4094l;

    /* renamed from: m  reason: collision with root package name */
    protected View[] f4095m;

    public float getProgress() {
        return this.f4094l;
    }

    @Override // androidx.constraintlayout.widget.a
    protected void m(AttributeSet attributeSet) {
        super.m(attributeSet);
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, R$styleable.MotionHelper);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = obtainStyledAttributes.getIndex(i10);
                if (index == R$styleable.MotionHelper_onShow) {
                    this.f4092j = obtainStyledAttributes.getBoolean(index, this.f4092j);
                } else if (index == R$styleable.MotionHelper_onHide) {
                    this.f4093k = obtainStyledAttributes.getBoolean(index, this.f4093k);
                }
            }
            obtainStyledAttributes.recycle();
        }
    }

    public void setProgress(float f10) {
        this.f4094l = f10;
        int i10 = 0;
        if (this.f4213b > 0) {
            this.f4095m = l((ConstraintLayout) getParent());
            while (i10 < this.f4213b) {
                x(this.f4095m[i10], f10);
                i10++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i10 < childCount) {
            View childAt = viewGroup.getChildAt(i10);
            if (!(childAt instanceof h)) {
                x(childAt, f10);
            }
            i10++;
        }
    }

    public boolean t() {
        return false;
    }

    public boolean u() {
        return this.f4093k;
    }

    public boolean v() {
        return this.f4092j;
    }

    public void w(Canvas canvas) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.d
    public void b(MotionLayout motionLayout, int i10) {
    }

    public void x(View view, float f10) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.d
    public void c(MotionLayout motionLayout, int i10, int i11) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.d
    public void a(MotionLayout motionLayout, int i10, int i11, float f10) {
    }
}
