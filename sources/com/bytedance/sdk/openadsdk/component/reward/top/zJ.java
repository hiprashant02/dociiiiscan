package com.bytedance.sdk.openadsdk.component.reward.top;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.sdk.openadsdk.core.model.vv;
import com.bytedance.sdk.openadsdk.utils.fzd;
/* loaded from: classes.dex */
public class zJ extends View implements Ry<zJ> {
    private Ry<zJ> Ry;

    public zJ(Context context) {
        this(context, null);
    }

    public zJ Ry(vv vvVar) {
        if (this.Ry != null) {
            return this;
        }
        TopLayoutDislike2 load = new TopLayoutDislike2(getContext()).load(vvVar);
        this.Ry = load;
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            Ry(load, (ViewGroup) parent);
        }
        return this;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void clickSkip() {
        Ry<zJ> ry = this.Ry;
        if (ry != null) {
            ry.clickSkip();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void clickSound() {
        Ry<zJ> ry = this.Ry;
        if (ry != null) {
            ry.clickSound();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public View getCloseButton() {
        Ry<zJ> ry = this.Ry;
        if (ry != null) {
            return ry.getCloseButton();
        }
        return null;
    }

    public View getITopLayout() {
        Ry<zJ> ry = this.Ry;
        if (!(ry instanceof View)) {
            return null;
        }
        return (View) ry;
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        setMeasuredDimension(0, 0);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void setListener(tU tUVar) {
        Ry<zJ> ry = this.Ry;
        if (ry != null) {
            ry.setListener(tUVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void setShowDislike(boolean z10) {
        Ry<zJ> ry = this.Ry;
        if (ry != null) {
            ry.setShowDislike(z10);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void setShowSkip(boolean z10) {
        Ry<zJ> ry = this.Ry;
        if (ry != null) {
            ry.setShowSkip(z10);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void setShowSound(boolean z10) {
        Ry<zJ> ry = this.Ry;
        if (ry != null) {
            ry.setShowSound(z10);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void setSkipEnable(boolean z10) {
        Ry<zJ> ry = this.Ry;
        if (ry != null) {
            ry.setSkipEnable(z10);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void setSkipInvisiable() {
        Ry<zJ> ry = this.Ry;
        if (ry != null) {
            ry.setSkipInvisiable();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void setSkipText(CharSequence charSequence) {
        Ry<zJ> ry = this.Ry;
        if (ry != null) {
            ry.setSkipText(charSequence);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void setSoundMute(boolean z10) {
        Ry<zJ> ry = this.Ry;
        if (ry != null) {
            ry.setSoundMute(z10);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void setTime(CharSequence charSequence, CharSequence charSequence2) {
        Ry<zJ> ry = this.Ry;
        if (ry != null) {
            ry.setTime(charSequence, charSequence2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void showCloseButton() {
        Ry<zJ> ry = this.Ry;
        if (ry != null) {
            ry.showCloseButton();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void showCountDownText() {
        Ry<zJ> ry = this.Ry;
        if (ry != null) {
            ry.showCountDownText();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.top.Ry
    public void showSkipButton() {
        Ry<zJ> ry = this.Ry;
        if (ry != null) {
            ry.showSkipButton();
        }
    }

    public zJ(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public zJ(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        setVisibility(8);
        setWillNotDraw(true);
    }

    private void Ry(View view, ViewGroup viewGroup) {
        int indexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, indexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, indexOfChild);
        }
        if (view != null) {
            view.setId(fzd.rEZ);
        }
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
    }
}
