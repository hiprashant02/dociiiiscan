package com.cv.docscanner.cameraX;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
/* loaded from: classes2.dex */
public class SpiritLevelView extends View {

    /* renamed from: a  reason: collision with root package name */
    private int f11512a;

    /* renamed from: b  reason: collision with root package name */
    private int f11513b;

    /* renamed from: c  reason: collision with root package name */
    private final ArrayList<Float> f11514c;

    /* renamed from: d  reason: collision with root package name */
    private final ArrayList<Float> f11515d;

    /* renamed from: e  reason: collision with root package name */
    private Paint f11516e;

    /* renamed from: f  reason: collision with root package name */
    private Paint f11517f;

    /* renamed from: g  reason: collision with root package name */
    private Paint f11518g;

    /* renamed from: h  reason: collision with root package name */
    private final int f11519h;

    /* renamed from: i  reason: collision with root package name */
    float f11520i;

    /* renamed from: j  reason: collision with root package name */
    float f11521j;

    /* renamed from: k  reason: collision with root package name */
    float f11522k;

    /* renamed from: l  reason: collision with root package name */
    float f11523l;

    public SpiritLevelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f11514c = new ArrayList<>();
        this.f11515d = new ArrayList<>();
        this.f11519h = 5;
        this.f11521j = 5.0f;
        a();
    }

    private void a() {
        try {
            Paint paint = new Paint();
            this.f11517f = paint;
            paint.setAntiAlias(true);
            this.f11517f.setStrokeWidth(2.0f);
            this.f11517f.setStyle(Paint.Style.STROKE);
            this.f11517f.setColor(-1);
            this.f11517f.setAntiAlias(true);
            Paint paint2 = new Paint();
            this.f11518g = paint2;
            paint2.setAntiAlias(true);
            this.f11518g.setStrokeWidth(5.0f);
            this.f11518g.setStyle(Paint.Style.STROKE);
            this.f11518g.setColor(-1);
            this.f11518g.setAntiAlias(true);
            Paint paint3 = new Paint();
            this.f11516e = paint3;
            paint3.setAntiAlias(true);
            this.f11516e.setStrokeWidth(this.f11521j);
            this.f11516e.setStyle(Paint.Style.STROKE);
            this.f11516e.setColor(com.lufick.globalappsmodule.theme.b.f30219c);
            this.f11516e.setAntiAlias(true);
            this.f11520i = rh.b.b(12).a(com.cv.lufick.common.helper.c.d());
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void b(float f10, float f11) {
        try {
            this.f11514c.add(0, Float.valueOf(f10));
            this.f11515d.add(0, Float.valueOf(f11));
            if (this.f11514c.size() > 50) {
                this.f11522k = 0.0f;
                Iterator<Float> it2 = this.f11514c.iterator();
                while (it2.hasNext()) {
                    this.f11522k += it2.next().floatValue();
                }
                this.f11522k /= this.f11514c.size();
                invalidate();
                this.f11514c.remove(50);
            }
            if (this.f11515d.size() > 50) {
                this.f11523l = 0.0f;
                Iterator<Float> it3 = this.f11515d.iterator();
                while (it3.hasNext()) {
                    this.f11523l += it3.next().floatValue();
                }
                this.f11523l /= this.f11515d.size();
                invalidate();
                this.f11515d.remove(50);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        try {
            float f10 = this.f11513b / 2.0f;
            float f11 = this.f11512a / 2.0f;
            float f12 = (this.f11522k / 9.80665f) * f10;
            float f13 = f11 - ((this.f11523l / 9.80665f) * f11);
            if (Math.hypot((f10 - f12) - f10, f13 - f11) <= 8.0d) {
                this.f11518g.setColor(-16711936);
                this.f11516e.setColor(-16711936);
            } else {
                this.f11518g.setColor(-1);
                this.f11516e.setColor(com.lufick.globalappsmodule.theme.b.f30219c);
            }
            canvas.drawCircle(f10, f11, f10 - 5.0f, this.f11518g);
            float f14 = this.f11520i;
            canvas.drawLine(f10, f11 - f14, f10, f11 + f14, this.f11517f);
            float f15 = this.f11520i;
            canvas.drawLine(f10 - f15, f11, f10 + f15, f11, this.f11517f);
            canvas.drawCircle(f10 + f12, f13, this.f11520i, this.f11516e);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        this.f11513b = i10;
        this.f11512a = i11;
    }
}
