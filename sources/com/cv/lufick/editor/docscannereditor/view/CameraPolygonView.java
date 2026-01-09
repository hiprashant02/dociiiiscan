package com.cv.lufick.editor.docscannereditor.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.b;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import java.util.Map;
/* loaded from: classes2.dex */
public class CameraPolygonView extends FrameLayout {

    /* renamed from: a */
    protected Context f14873a;

    /* renamed from: b */
    private Paint f14874b;

    /* renamed from: c */
    private Paint f14875c;

    /* renamed from: d */
    public float f14876d;

    /* renamed from: e */
    private y7.a f14877e;

    /* renamed from: f */
    private y7.a f14878f;

    /* renamed from: g */
    private y7.a f14879g;

    /* renamed from: h */
    private y7.a f14880h;

    /* renamed from: i */
    int f14881i;

    /* renamed from: j */
    public View f14882j;

    public CameraPolygonView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14876d = 10.0f;
        this.f14873a = context;
        c();
    }

    private y7.a b(int i10, int i11) {
        y7.a aVar = new y7.a(this.f14873a);
        aVar.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        aVar.setImageDrawable(b.getDrawable(this.f14873a, R.drawable.live_edge_circle));
        aVar.setX(i10);
        aVar.setY(i11);
        return aVar;
    }

    private void c() {
        this.f14881i = com.lufick.globalappsmodule.theme.b.f30219c;
        this.f14877e = b(0, 0);
        this.f14878f = b(getWidth(), 0);
        this.f14879g = b(0, getHeight());
        this.f14880h = b(getWidth(), getHeight());
        addView(this.f14877e);
        addView(this.f14878f);
        addView(this.f14879g);
        addView(this.f14880h);
        d();
    }

    private void d() {
        Paint paint = new Paint();
        this.f14874b = paint;
        paint.setColor(q3.b(R.color.crop_line_color));
        this.f14874b.setStyle(Paint.Style.FILL);
        this.f14874b.setAntiAlias(true);
        Paint paint2 = new Paint();
        this.f14875c = paint2;
        paint2.setColor(q3.b(R.color.gray_color));
        this.f14875c.setStyle(Paint.Style.STROKE);
        this.f14875c.setStrokeWidth(this.f14876d);
    }

    public /* synthetic */ void e(Map map) {
        if (map.size() == 4) {
            setPointsCoordinates(map);
        }
    }

    private void f(y7.a aVar, PointF pointF) {
        aVar.c((pointF.x * this.f14882j.getWidth()) + this.f14882j.getLeft(), (pointF.y * this.f14882j.getHeight()) + this.f14882j.getTop());
    }

    private void setPointsCoordinates(Map<Integer, PointF> map) {
        f(this.f14877e, map.get(0));
        f(this.f14878f, map.get(1));
        f(this.f14879g, map.get(2));
        f(this.f14880h, map.get(3));
    }

    @Override // android.view.ViewGroup
    protected void attachViewToParent(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        super.attachViewToParent(view, i10, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
    }

    public void setPoints(Map<Integer, PointF> map) {
        post(new y7.b(this, map));
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
    }
}
