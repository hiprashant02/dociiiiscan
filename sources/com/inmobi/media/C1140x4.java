package com.inmobi.media;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.ImageView;
/* renamed from: com.inmobi.media.x4  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1140x4 extends ImageView {

    /* renamed from: a  reason: collision with root package name */
    public InterfaceC1112v4 f23102a;

    /* renamed from: b  reason: collision with root package name */
    public float f23103b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f23104c;

    /* renamed from: d  reason: collision with root package name */
    public String f23105d;

    public C1140x4(Context context) {
        super(context, null);
        this.f23103b = 1.0f;
        this.f23104c = true;
        this.f23105d = "unspecified";
        setLayerType(1, null);
    }

    private final int getDensity() {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (getContext() instanceof Activity) {
            Context context = getContext();
            kotlin.jvm.internal.r.e(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            return displayMetrics.densityDpi;
        }
        return 240;
    }

    private final float getScale() {
        float density = getContext().getResources().getDisplayMetrics().densityDpi / getDensity();
        this.f23103b = density;
        if (density < 0.1f) {
            this.f23103b = 0.1f;
        }
        if (this.f23103b > 5.0f) {
            this.f23103b = 5.0f;
        }
        return this.f23103b;
    }

    public final void a(Canvas canvas) {
        int i10;
        float f10;
        float f11;
        canvas.save();
        float f12 = this.f23103b;
        canvas.scale(f12, f12);
        float width = getWidth();
        float height = getHeight();
        InterfaceC1112v4 interfaceC1112v4 = this.f23102a;
        int i11 = 0;
        if (interfaceC1112v4 != null) {
            i10 = interfaceC1112v4.d();
        } else {
            i10 = 0;
        }
        float f13 = i10 * this.f23103b;
        InterfaceC1112v4 interfaceC1112v42 = this.f23102a;
        if (interfaceC1112v42 != null) {
            i11 = interfaceC1112v42.a();
        }
        float f14 = i11 * this.f23103b;
        String str = this.f23105d;
        if (kotlin.jvm.internal.r.b(str, "aspectFill")) {
            float max = Math.max(height / f14, width / f13);
            float f15 = width - (f13 * max);
            float f16 = 2;
            float f17 = this.f23103b * max;
            f10 = (f15 / f16) / f17;
            f11 = ((height - (f14 * max)) / f16) / f17;
            canvas.scale(max, max);
        } else if (kotlin.jvm.internal.r.b(str, "aspectFit")) {
            float min = Math.min(height / f14, width / f13);
            float f18 = width - (f13 * min);
            float f19 = 2;
            float f20 = this.f23103b * min;
            f10 = (f18 / f19) / f20;
            f11 = ((height - (f14 * min)) / f19) / f20;
            canvas.scale(min, min);
        } else {
            canvas.scale(width / f13, height / f14);
            f10 = 0.0f;
            f11 = 0.0f;
        }
        InterfaceC1112v4 interfaceC1112v43 = this.f23102a;
        if (interfaceC1112v43 != null) {
            interfaceC1112v43.a(canvas, f10, f11);
        }
        canvas.restore();
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        kotlin.jvm.internal.r.g(canvas, "canvas");
        InterfaceC1112v4 interfaceC1112v4 = this.f23102a;
        if (interfaceC1112v4 != null) {
            if (interfaceC1112v4.c()) {
                interfaceC1112v4.b();
                a(canvas);
                if (this.f23104c) {
                    postInvalidateOnAnimation();
                    return;
                }
                return;
            }
            a(canvas);
        }
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        boolean z11;
        super.onLayout(z10, i10, i11, i12, i13);
        if (getVisibility() == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f23104c = z11;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i10, int i11) {
        int i12;
        this.f23103b = getScale();
        Drawable drawable = getDrawable();
        InterfaceC1112v4 interfaceC1112v4 = this.f23102a;
        int i13 = 1;
        if (drawable != null) {
            i12 = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            if (i12 <= 0) {
                i12 = 1;
            }
            if (intrinsicHeight > 0) {
                i13 = intrinsicHeight;
            }
        } else if (interfaceC1112v4 != null) {
            int d10 = interfaceC1112v4.d();
            int a10 = interfaceC1112v4.a();
            if (d10 <= 0) {
                d10 = 1;
            }
            if (a10 > 0) {
                i13 = a10;
            }
            i12 = d10;
        } else {
            i13 = 0;
            i12 = 0;
        }
        setMeasuredDimension(View.resolveSize(Math.max(getPaddingLeft() + getPaddingRight() + i12, getSuggestedMinimumWidth()), i10), View.resolveSize(Math.max(getPaddingTop() + getPaddingBottom() + i13, getSuggestedMinimumHeight()), i11));
    }

    @Override // android.view.View
    public final void onScreenStateChanged(int i10) {
        super.onScreenStateChanged(i10);
        boolean z10 = true;
        if (i10 != 1) {
            z10 = false;
        }
        this.f23104c = z10;
        if (z10) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View changedView, int i10) {
        boolean z10;
        kotlin.jvm.internal.r.g(changedView, "changedView");
        super.onVisibilityChanged(changedView, i10);
        if (i10 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f23104c = z10;
        if (z10) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i10) {
        boolean z10;
        super.onWindowVisibilityChanged(i10);
        if (i10 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f23104c = z10;
        if (z10) {
            postInvalidateOnAnimation();
        }
    }

    public final void setContentMode(String contentMode) {
        kotlin.jvm.internal.r.g(contentMode, "contentMode");
        this.f23105d = contentMode;
    }

    public final void setGifImpl(InterfaceC1112v4 interfaceC1112v4) {
        this.f23102a = interfaceC1112v4;
        if (interfaceC1112v4 != null) {
            interfaceC1112v4.a(this);
            interfaceC1112v4.start();
        }
        requestLayout();
    }

    public final void setPaused(boolean z10) {
        InterfaceC1112v4 interfaceC1112v4 = this.f23102a;
        if (interfaceC1112v4 != null) {
            interfaceC1112v4.a(z10);
        }
    }

    private static /* synthetic */ void getMContentMode$annotations() {
    }
}
