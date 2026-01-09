package com.cv.docscanner.cameraX;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
/* loaded from: classes2.dex */
public class CameraGridLines extends AppCompatImageView {

    /* renamed from: a  reason: collision with root package name */
    Paint f11482a;

    /* renamed from: b  reason: collision with root package name */
    Context f11483b;

    public CameraGridLines(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11482a = new Paint();
        this.f11483b = context;
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        Paint paint = this.f11482a;
        if (paint != null) {
            paint.setAntiAlias(true);
            this.f11482a.setStrokeWidth(2.0f);
            this.f11482a.setStyle(Paint.Style.STROKE);
            this.f11482a.setColor(q3.b(R.color.white_50));
            this.f11482a.setAlpha(SubsamplingScaleImageView.ORIENTATION_180);
            int width = getWidth();
            int height = getHeight();
            int i10 = width / 3;
            float f10 = i10 * 2;
            float f11 = height;
            canvas.drawLine(f10, 0.0f, f10, f11, this.f11482a);
            float f12 = i10;
            canvas.drawLine(f12, 0.0f, f12, f11, this.f11482a);
            int i11 = height / 3;
            float f13 = i11 * 2;
            float f14 = width;
            canvas.drawLine(0.0f, f13, f14, f13, this.f11482a);
            float f15 = i11;
            canvas.drawLine(0.0f, f15, f14, f15, this.f11482a);
        }
    }
}
