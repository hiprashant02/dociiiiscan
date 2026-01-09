package com.bytedance.sdk.openadsdk.zJ;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class Ry extends com.bytedance.sdk.openadsdk.core.QlQ.jC {
    private int LbE;
    private Paint Ry;
    private float tU;
    private boolean zJ;

    public Ry(Context context) {
        super(context);
        Ry();
    }

    private void Ry() {
        this.tU = uV.Ry(getContext(), 8.0f);
        this.Ry = new Paint();
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Ry(getText().toString(), getWidth());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.openadsdk.core.QlQ.jC, android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        this.LbE = getMeasuredHeight();
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-2, this.LbE);
        } else {
            layoutParams.height = this.LbE;
        }
        setLayoutParams(layoutParams);
    }

    @Override // com.bytedance.sdk.openadsdk.core.QlQ.jC, android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        super.setLayoutParams(layoutParams);
        int i10 = this.LbE;
        if (i10 != 0 && layoutParams != null) {
            layoutParams.height = i10;
        }
    }

    public void setMinTextSize(float f10) {
        if (f10 <= 0.0f) {
            return;
        }
        this.tU = f10;
    }

    private void Ry(String str, int i10) {
        if (!this.zJ && i10 > 0) {
            float textSize = getTextSize();
            this.Ry.set(getPaint());
            int paddingLeft = (i10 - getPaddingLeft()) - getPaddingRight();
            float Ry = Ry(textSize, str);
            while (Ry > paddingLeft) {
                textSize -= 1.0f;
                this.Ry.setTextSize(textSize);
                if (textSize <= this.tU) {
                    break;
                }
                Ry = Ry(textSize, str);
            }
            setTextSize(0, textSize);
            this.zJ = true;
        }
    }

    private float Ry(float f10, String str) {
        this.Ry.setTextSize(f10);
        return this.Ry.measureText(str);
    }
}
