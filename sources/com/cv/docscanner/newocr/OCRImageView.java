package com.cv.docscanner.newocr;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes2.dex */
public class OCRImageView extends AppCompatImageView {

    /* renamed from: a  reason: collision with root package name */
    ArrayList<Rect> f12233a;

    /* renamed from: b  reason: collision with root package name */
    Paint f12234b;

    /* renamed from: c  reason: collision with root package name */
    Paint f12235c;

    /* renamed from: d  reason: collision with root package name */
    private float f12236d;

    /* renamed from: e  reason: collision with root package name */
    private float f12237e;

    public OCRImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f12234b = new Paint();
        this.f12235c = new Paint();
        d();
    }

    private void d() {
        this.f12234b.setAntiAlias(true);
        this.f12234b.setStyle(Paint.Style.FILL);
        this.f12234b.setAlpha(10);
        this.f12234b.setColor(q3.b(R.color.transparent_color));
        this.f12235c.setColor(q3.b(R.color.red_900));
    }

    public void c(Canvas canvas) {
        float f10 = this.f12236d;
        float f11 = this.f12237e;
        float width = getWidth() / f10;
        float height = getHeight() / f11;
        Iterator<Rect> it2 = this.f12233a.iterator();
        while (it2.hasNext()) {
            Rect next = it2.next();
            canvas.drawRect(new Rect((int) (next.left * width), (int) (next.top * height), (int) (next.right * width), (int) (next.bottom * height)), this.f12234b);
        }
    }

    @Override // android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f12233a == null) {
            return;
        }
        c(canvas);
    }

    public void setDrawRect(ArrayList<Rect> arrayList) {
        this.f12233a = arrayList;
    }

    public void setFinalBitmapHeight(float f10) {
        this.f12237e = f10;
    }

    public void setFinalBitmapWidth(float f10) {
        this.f12236d = f10;
    }
}
