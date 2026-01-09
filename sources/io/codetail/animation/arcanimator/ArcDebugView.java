package io.codetail.animation.arcanimator;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.util.AttributeSet;
import android.view.View;
/* loaded from: classes5.dex */
public class ArcDebugView extends View {
    private static final int ABSOLUTEPOINT = -12434878;
    private static final int AXISPOINT = -11751600;
    private static final int AXISPOINT1 = -6543440;
    private static final int BLUE = -14575885;
    private static final int ENDPOINT = -26624;
    private static final int LIGHTGREEN = -10167017;
    private static final int MIDPOINT = -8825528;
    private static final int PURPLE = -6543440;
    private static final int STARTPOINT = -769226;
    private ArcMetric mArcMetric;
    private Paint mPaintFill;
    private Paint mPaintStroke;

    public ArcDebugView(Context context) {
        this(context, null);
    }

    private void drawCircles(Canvas canvas) {
        this.mPaintStroke.setColor(BLUE);
        ArcMetric arcMetric = this.mArcMetric;
        PointF pointF = arcMetric.mStartPoint;
        canvas.drawCircle(pointF.x, pointF.y, arcMetric.mRadius, this.mPaintStroke);
        ArcMetric arcMetric2 = this.mArcMetric;
        PointF pointF2 = arcMetric2.mEndPoint;
        canvas.drawCircle(pointF2.x, pointF2.y, arcMetric2.mRadius, this.mPaintStroke);
        this.mPaintStroke.setColor(LIGHTGREEN);
        ArcMetric arcMetric3 = this.mArcMetric;
        PointF pointF3 = arcMetric3.mAxisPoint[arcMetric3.mSide.value];
        canvas.drawCircle(pointF3.x, pointF3.y, arcMetric3.mRadius, this.mPaintStroke);
    }

    private void drawElements(Canvas canvas) {
        drawLines(canvas);
        drawCircles(canvas);
        drawPoints(canvas);
    }

    private void drawLines(Canvas canvas) {
        this.mPaintStroke.setColor(-6543440);
        ArcMetric arcMetric = this.mArcMetric;
        PointF pointF = arcMetric.mStartPoint;
        float f10 = pointF.x;
        float f11 = pointF.y;
        PointF pointF2 = arcMetric.mEndPoint;
        canvas.drawLine(f10, f11, pointF2.x, pointF2.y, this.mPaintStroke);
        ArcMetric arcMetric2 = this.mArcMetric;
        PointF pointF3 = arcMetric2.mStartPoint;
        float f12 = pointF3.x;
        float f13 = pointF3.y;
        PointF pointF4 = arcMetric2.mAxisPoint[arcMetric2.mSide.value];
        canvas.drawLine(f12, f13, pointF4.x, pointF4.y, this.mPaintStroke);
        ArcMetric arcMetric3 = this.mArcMetric;
        PointF pointF5 = arcMetric3.mEndPoint;
        float f14 = pointF5.x;
        float f15 = pointF5.y;
        PointF pointF6 = arcMetric3.mAxisPoint[arcMetric3.mSide.value];
        canvas.drawLine(f14, f15, pointF6.x, pointF6.y, this.mPaintStroke);
    }

    private void drawPoints(Canvas canvas) {
        this.mPaintFill.setColor(STARTPOINT);
        PointF pointF = this.mArcMetric.mStartPoint;
        canvas.drawCircle(pointF.x, pointF.y, dpToPx(2), this.mPaintFill);
        this.mPaintFill.setColor(ENDPOINT);
        PointF pointF2 = this.mArcMetric.mEndPoint;
        canvas.drawCircle(pointF2.x, pointF2.y, dpToPx(2), this.mPaintFill);
        this.mPaintFill.setColor(MIDPOINT);
        PointF pointF3 = this.mArcMetric.mMidPoint;
        canvas.drawCircle(pointF3.x, pointF3.y, dpToPx(2), this.mPaintFill);
        this.mPaintFill.setColor(AXISPOINT);
        PointF pointF4 = this.mArcMetric.mAxisPoint[Side.RIGHT.value];
        canvas.drawCircle(pointF4.x, pointF4.y, dpToPx(3), this.mPaintFill);
        this.mPaintFill.setColor(-6543440);
        PointF pointF5 = this.mArcMetric.mAxisPoint[Side.LEFT.value];
        canvas.drawCircle(pointF5.x, pointF5.y, dpToPx(3), this.mPaintFill);
        this.mPaintFill.setColor(ABSOLUTEPOINT);
        PointF pointF6 = this.mArcMetric.mZeroPoint;
        canvas.drawCircle(pointF6.x, pointF6.y, dpToPx(2), this.mPaintFill);
    }

    public int dpToPx(int i10) {
        return Math.round(i10 * (getContext().getResources().getDisplayMetrics().xdpi / 160.0f));
    }

    public void drawArcAnimator(ArcAnimator arcAnimator) {
        this.mArcMetric = arcAnimator.mArcMetric;
        invalidate();
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.mArcMetric != null) {
            drawElements(canvas);
        }
    }

    public ArcDebugView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ArcDebugView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.mPaintFill = new Paint(1);
        Paint paint = new Paint(1);
        this.mPaintStroke = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.mPaintStroke.setStrokeWidth(dpToPx(1));
    }
}
