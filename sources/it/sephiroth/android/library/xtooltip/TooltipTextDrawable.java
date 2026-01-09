package it.sephiroth.android.library.xtooltip;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import androidx.core.util.c;
import gp.a;
import it.sephiroth.android.library.xtooltip.Tooltip;
import kotlin.jvm.internal.j;
import kotlin.jvm.internal.r;
import ok.d;
import ok.g;
/* compiled from: TooltipTextDrawable.kt */
/* loaded from: classes5.dex */
public final class TooltipTextDrawable extends Drawable {
    public static final float ARROW_RATIO_DEFAULT = 1.4f;
    public static final Companion Companion = new Companion(null);
    private final float arrowRatio;
    private int arrowWeight;
    private final Paint bgPaint;
    private Tooltip.Gravity gravity;
    private final Rect outlineRect;
    private int padding;
    private final Path path;
    private PointF point;
    private final float radius;
    private final RectF rectF;
    private final Paint stPaint;
    private final PointF tmpPoint;

    /* compiled from: TooltipTextDrawable.kt */
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(j jVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void clampPoint(int i10, int i11, int i12, int i13, PointF pointF) {
            float f10 = pointF.y;
            float f11 = i11;
            if (f10 < f11) {
                pointF.y = f11;
            } else {
                float f12 = i13;
                if (f10 > f12) {
                    pointF.y = f12;
                }
            }
            float f13 = i10;
            if (pointF.x < f13) {
                pointF.x = f13;
            }
            float f14 = i12;
            if (pointF.x > f14) {
                pointF.x = f14;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean isDrawPoint(int i10, int i11, int i12, int i13, float f10, float f11, float f12, float f13, PointF pointF, PointF pointF2, Tooltip.Gravity gravity, int i14) {
            boolean i15;
            boolean i16;
            boolean i17;
            a.c("isDrawPoint: Rect(" + i10 + ", " + i11 + ", " + i12 + ", " + i13 + "), x: [" + f13 + ", " + f11 + "], y: [" + f12 + ", " + f10 + "], point: " + pointF2 + ", " + i14, new Object[0]);
            pointF.set(pointF2.x, pointF2.y);
            boolean z10 = true;
            if (gravity == Tooltip.Gravity.RIGHT || gravity == Tooltip.Gravity.LEFT) {
                i15 = g.i(new d(i11, i13), pointF.y);
                if (i15) {
                    float f14 = i11;
                    float f15 = pointF.y;
                    float f16 = i14;
                    if (f14 + f15 + f16 > f10) {
                        pointF.y = (f10 - f16) - f14;
                    } else if ((f15 + f14) - f16 < f12) {
                        pointF.y = (f12 + f16) - f14;
                    }
                }
                z10 = false;
            } else {
                i16 = g.i(new d(i10, i12), pointF.x);
                if (i16) {
                    i17 = g.i(new d(i10, i12), pointF.x);
                    if (i17) {
                        float f17 = i10;
                        float f18 = pointF.x;
                        float f19 = i14;
                        if (f17 + f18 + f19 > f11) {
                            pointF.x = (f11 - f19) - f17;
                        } else if ((f18 + f17) - f19 < f13) {
                            pointF.x = (f13 + f19) - f17;
                        }
                    }
                }
                z10 = false;
            }
            a.d("tmpPoint: " + pointF, new Object[0]);
            return z10;
        }
    }

    public TooltipTextDrawable(Context context, Tooltip.Builder builder) {
        r.h(context, "context");
        r.h(builder, "builder");
        this.tmpPoint = new PointF();
        this.outlineRect = new Rect();
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, R.styleable.TooltipLayout, builder.getDefStyleAttr$xtooltip_release(), builder.getDefStyleRes$xtooltip_release());
        this.radius = obtainStyledAttributes.getDimensionPixelSize(R.styleable.TooltipLayout_ttlm_cornerRadius, 4);
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(R.styleable.TooltipLayout_ttlm_strokeWeight, 2);
        int color = obtainStyledAttributes.getColor(R.styleable.TooltipLayout_ttlm_backgroundColor, 0);
        int color2 = obtainStyledAttributes.getColor(R.styleable.TooltipLayout_ttlm_strokeColor, 0);
        this.arrowRatio = obtainStyledAttributes.getFloat(R.styleable.TooltipLayout_ttlm_arrowRatio, 1.4f);
        obtainStyledAttributes.recycle();
        this.rectF = new RectF();
        if (color != 0) {
            Paint paint = new Paint(1);
            this.bgPaint = paint;
            paint.setColor(color);
            paint.setStyle(Paint.Style.FILL);
        } else {
            this.bgPaint = null;
        }
        if (color2 != 0) {
            Paint paint2 = new Paint(1);
            this.stPaint = paint2;
            paint2.setColor(color2);
            paint2.setStyle(Paint.Style.STROKE);
            paint2.setStrokeWidth(dimensionPixelSize);
        } else {
            this.stPaint = null;
        }
        this.path = new Path();
    }

    private final void calculatePath(Rect rect) {
        a.c("calculatePath: " + rect + ", radius: " + this.radius, new Object[0]);
        int i10 = rect.left;
        int i11 = this.padding;
        int i12 = i10 + i11;
        int i13 = rect.top + i11;
        int i14 = rect.right - i11;
        int i15 = rect.bottom - i11;
        float f10 = i15;
        float f11 = this.radius;
        float f12 = f10 - f11;
        float f13 = i14;
        float f14 = f13 - f11;
        float f15 = i13;
        float f16 = f15 + f11;
        float f17 = i12;
        float f18 = f11 + f17;
        if (this.point != null && this.gravity != null) {
            calculatePathWithGravity(rect, i12, i13, i14, i15, f12, f14, f16, f18);
            return;
        }
        this.rectF.set(f17, f15, f13, f10);
        Path path = this.path;
        RectF rectF = this.rectF;
        float f19 = this.radius;
        path.addRoundRect(rectF, f19, f19, Path.Direction.CW);
    }

    private final void calculatePathWithGravity(Rect rect, int i10, int i11, int i12, int i13, float f10, float f11, float f12, float f13) {
        float f14;
        float f15;
        Tooltip.Gravity gravity = this.gravity;
        Tooltip.Gravity gravity2 = Tooltip.Gravity.LEFT;
        if (gravity != gravity2 && gravity != Tooltip.Gravity.RIGHT) {
            if (gravity == Tooltip.Gravity.BOTTOM || gravity == Tooltip.Gravity.TOP) {
                if (f11 - f13 < this.arrowWeight * 2) {
                    this.arrowWeight = (int) Math.floor(f15 / 2);
                    a.e("adjusted arrowWeight to " + this.arrowWeight, new Object[0]);
                }
            }
        } else {
            if (f10 - f12 < this.arrowWeight * 2) {
                this.arrowWeight = (int) Math.floor(f14 / 2);
                a.e("adjusted arrowWeight to " + this.arrowWeight, new Object[0]);
            }
        }
        Companion companion = Companion;
        PointF pointF = this.tmpPoint;
        PointF pointF2 = this.point;
        if (pointF2 == null) {
            r.r();
        }
        boolean isDrawPoint = companion.isDrawPoint(i10, i11, i12, i13, f10, f11, f12, f13, pointF, pointF2, this.gravity, this.arrowWeight);
        a.d("drawPoint: " + isDrawPoint + ", point: " + this.point + ", tmpPoint: " + this.tmpPoint, new Object[0]);
        companion.clampPoint(i10, i11, i12, i13, this.tmpPoint);
        this.path.reset();
        float f16 = (float) i10;
        float f17 = (float) i11;
        this.path.moveTo(this.radius + f16, f17);
        if (isDrawPoint && this.gravity == Tooltip.Gravity.BOTTOM) {
            this.path.lineTo((this.tmpPoint.x + f16) - this.arrowWeight, f17);
            this.path.lineTo(this.tmpPoint.x + f16, rect.top);
            this.path.lineTo(this.tmpPoint.x + f16 + this.arrowWeight, f17);
        }
        float f18 = i12;
        this.path.lineTo(f18 - this.radius, f17);
        this.path.quadTo(f18, f17, f18, this.radius + f17);
        if (isDrawPoint && this.gravity == gravity2) {
            this.path.lineTo(f18, (this.tmpPoint.y + f17) - this.arrowWeight);
            this.path.lineTo(rect.right, this.tmpPoint.y + f17);
            this.path.lineTo(f18, this.tmpPoint.y + f17 + this.arrowWeight);
        }
        float f19 = i13;
        this.path.lineTo(f18, f19 - this.radius);
        this.path.quadTo(f18, f19, f18 - this.radius, f19);
        if (isDrawPoint && this.gravity == Tooltip.Gravity.TOP) {
            this.path.lineTo(this.tmpPoint.x + f16 + this.arrowWeight, f19);
            this.path.lineTo(this.tmpPoint.x + f16, rect.bottom);
            this.path.lineTo((this.tmpPoint.x + f16) - this.arrowWeight, f19);
        }
        this.path.lineTo(this.radius + f16, f19);
        this.path.quadTo(f16, f19, f16, f19 - this.radius);
        if (isDrawPoint && this.gravity == Tooltip.Gravity.RIGHT) {
            this.path.lineTo(f16, this.tmpPoint.y + f17 + this.arrowWeight);
            this.path.lineTo(rect.left, this.tmpPoint.y + f17);
            this.path.lineTo(f16, (this.tmpPoint.y + f17) - this.arrowWeight);
        }
        this.path.lineTo(f16, this.radius + f17);
        this.path.quadTo(f16, f17, this.radius + f16, f17);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        r.h(canvas, "canvas");
        Paint paint = this.bgPaint;
        if (paint != null) {
            canvas.drawPath(this.path, paint);
        }
        Paint paint2 = this.stPaint;
        if (paint2 != null) {
            canvas.drawPath(this.path, paint2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        Paint paint = this.bgPaint;
        if (paint != null) {
            return paint.getAlpha();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        r.h(outline, "outline");
        copyBounds(this.outlineRect);
        Rect rect = this.outlineRect;
        int i10 = this.padding;
        rect.inset(i10, i10);
        outline.setRoundRect(this.outlineRect, this.radius);
        if (getAlpha() < 255) {
            outline.setAlpha(0.0f);
        }
    }

    @Override // android.graphics.drawable.Drawable
    protected void onBoundsChange(Rect bounds) {
        r.h(bounds, "bounds");
        super.onBoundsChange(bounds);
        calculatePath(bounds);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        Paint paint = this.bgPaint;
        if (paint != null) {
            paint.setAlpha(i10);
        }
        Paint paint2 = this.stPaint;
        if (paint2 != null) {
            paint2.setAlpha(i10);
        }
    }

    public final void setAnchor(Tooltip.Gravity gravity, int i10, PointF pointF) {
        r.h(gravity, "gravity");
        a.c("setAnchor(" + gravity + ", " + i10 + ", " + pointF + ')', new Object[0]);
        if (gravity != this.gravity || i10 != this.padding || !c.a(this.point, pointF)) {
            this.gravity = gravity;
            this.padding = i10;
            this.arrowWeight = (int) (i10 / this.arrowRatio);
            if (pointF != null) {
                this.point = new PointF(pointF.x, pointF.y);
            } else {
                this.point = null;
            }
            Rect bounds = getBounds();
            r.c(bounds, "bounds");
            if (!bounds.isEmpty()) {
                Rect bounds2 = getBounds();
                r.c(bounds2, "bounds");
                calculatePath(bounds2);
                invalidateSelf();
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
