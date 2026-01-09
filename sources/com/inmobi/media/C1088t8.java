package com.inmobi.media;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.animation.LinearInterpolator;
import java.util.concurrent.TimeUnit;
/* renamed from: com.inmobi.media.t8  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1088t8 extends View {

    /* renamed from: a  reason: collision with root package name */
    public Bitmap f22967a;

    /* renamed from: b  reason: collision with root package name */
    public Canvas f22968b;

    /* renamed from: c  reason: collision with root package name */
    public RectF f22969c;

    /* renamed from: d  reason: collision with root package name */
    public RectF f22970d;

    /* renamed from: e  reason: collision with root package name */
    public final Rect f22971e;

    /* renamed from: f  reason: collision with root package name */
    public long f22972f;

    /* renamed from: g  reason: collision with root package name */
    public final Paint f22973g;

    /* renamed from: h  reason: collision with root package name */
    public final Paint f22974h;

    /* renamed from: i  reason: collision with root package name */
    public final Paint f22975i;

    /* renamed from: j  reason: collision with root package name */
    public final Paint f22976j;

    /* renamed from: k  reason: collision with root package name */
    public final Paint f22977k;

    /* renamed from: l  reason: collision with root package name */
    public float f22978l;

    /* renamed from: m  reason: collision with root package name */
    public long f22979m;

    /* renamed from: n  reason: collision with root package name */
    public ValueAnimator f22980n;

    /* renamed from: o  reason: collision with root package name */
    public InterfaceC1074s8 f22981o;

    public C1088t8(Context context) {
        super(context);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(-723724);
        this.f22973g = paint;
        Paint paint2 = new Paint();
        paint2.setAntiAlias(true);
        paint2.setColor(-16777216);
        paint2.setTextAlign(Paint.Align.CENTER);
        paint2.setAntiAlias(true);
        this.f22977k = paint2;
        this.f22971e = new Rect();
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setColor(-16777216);
        this.f22974h = paint3;
        Paint paint4 = new Paint();
        paint4.setAntiAlias(true);
        paint4.setColor(0);
        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        this.f22975i = paint4;
        Paint paint5 = new Paint();
        paint5.setStyle(Paint.Style.STROKE);
        paint5.setAntiAlias(true);
        paint5.setColor(-16777216);
        this.f22976j = paint5;
    }

    public final void a() {
        InterfaceC1074s8 interfaceC1074s8 = this.f22981o;
        if (interfaceC1074s8 != null) {
            C0837c8 c0837c8 = (C0837c8) interfaceC1074s8;
            X7 x72 = c0837c8.f22334a.f22402p;
            if (x72 != null) {
                C1047q8 timerAsset = c0837c8.f22335b;
                kotlin.jvm.internal.r.g(timerAsset, "timerAsset");
                if (timerAsset.f21394j == 1) {
                    x72.f22074b.a();
                }
            }
        }
        ValueAnimator valueAnimator = this.f22980n;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f22980n = null;
    }

    public final void b() {
        ValueAnimator valueAnimator = this.f22980n;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.f22979m = valueAnimator.getCurrentPlayTime();
            valueAnimator.cancel();
        }
    }

    public final void c() {
        ValueAnimator valueAnimator = this.f22980n;
        if (valueAnimator != null && !valueAnimator.isRunning()) {
            valueAnimator.setCurrentPlayTime(this.f22979m);
            valueAnimator.start();
        }
    }

    public final void d() {
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.setDuration(TimeUnit.SECONDS.toMillis(this.f22972f));
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.addUpdateListener(new C1060r8(this));
        this.f22980n = ofFloat;
        ofFloat.start();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        Canvas canvas3;
        Object animatedValue;
        Object animatedValue2;
        kotlin.jvm.internal.r.g(canvas, "canvas");
        Canvas canvas4 = this.f22968b;
        if (canvas4 != null) {
            canvas4.drawColor(0, PorterDuff.Mode.CLEAR);
        }
        int width = getWidth() / 2;
        int height = getHeight() / 2;
        int min = Math.min(width, height);
        O3 o32 = N3.f21744a;
        int b10 = (int) (N3.b() * ((int) (getWidth() * 7.0f * 0.007f)));
        float f10 = width;
        float f11 = height;
        canvas.drawCircle(f10, f11, min, this.f22973g);
        canvas.drawCircle(f10, f11, min - b10, this.f22976j);
        ValueAnimator valueAnimator = this.f22980n;
        if (valueAnimator != null) {
            int currentPlayTime = (int) (this.f22972f - (valueAnimator.getCurrentPlayTime() / 1000));
            kotlin.jvm.internal.r.e(valueAnimator.getAnimatedValue(), "null cannot be cast to non-null type kotlin.Float");
            if (((Float) animatedValue).floatValue() >= 1.0d) {
                currentPlayTime = 0;
            }
            Paint paint = this.f22977k;
            Rect rect = this.f22971e;
            String valueOf = String.valueOf(currentPlayTime);
            paint.getTextBounds(valueOf, 0, valueOf.length(), rect);
            canvas.drawText(valueOf, getWidth() / 2, (getHeight() / 2) + (((paint.descent() - paint.ascent()) / 2) - paint.descent()), paint);
            kotlin.jvm.internal.r.e(valueAnimator.getAnimatedValue(), "null cannot be cast to non-null type kotlin.Float");
            if (((Float) animatedValue2).floatValue() >= 1.0d) {
                a();
            }
        }
        float f12 = this.f22978l;
        if (f12 > 0.0f) {
            RectF rectF = this.f22969c;
            if (rectF != null && (canvas3 = this.f22968b) != null) {
                canvas3.drawArc(rectF, 270.0f, f12, true, this.f22974h);
            }
            RectF rectF2 = this.f22970d;
            if (rectF2 != null && (canvas2 = this.f22968b) != null) {
                canvas2.drawOval(rectF2, this.f22975i);
            }
        }
        Bitmap bitmap = this.f22967a;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i10);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        if (i10 != i12 || i11 != i13) {
            Bitmap createBitmap = Bitmap.createBitmap(i10, i11, Bitmap.Config.ARGB_8888);
            kotlin.jvm.internal.r.f(createBitmap, "createBitmap(...)");
            createBitmap.eraseColor(0);
            this.f22967a = createBitmap;
            this.f22968b = new Canvas(createBitmap);
        }
        super.onSizeChanged(i10, i11, i12, i13);
        O3 o32 = N3.f21744a;
        float b10 = (int) (N3.b() * ((int) (getWidth() * 4.0f * 0.007f)));
        float b11 = N3.b();
        float b12 = (int) (N3.b() * ((int) (getWidth() * 5.0f * 0.007f)));
        float b13 = N3.b();
        RectF rectF = new RectF(b12, b12, getWidth() - b12, getHeight() - b12);
        this.f22969c = rectF;
        this.f22970d = new RectF(rectF.left + b10, rectF.top + b10, rectF.right - b10, rectF.bottom - b10);
        this.f22976j.setStrokeWidth((int) (b13 * ((int) (getWidth() * 1.5f * 0.007f))));
        this.f22977k.setTextSize((int) (b11 * ((int) (getWidth() * 14.0f * 0.007f))));
        invalidate();
    }

    public final void setTimerEventsListener(InterfaceC1074s8 interfaceC1074s8) {
        this.f22981o = interfaceC1074s8;
    }

    public final void setTimerValue(long j10) {
        this.f22972f = j10;
    }
}
