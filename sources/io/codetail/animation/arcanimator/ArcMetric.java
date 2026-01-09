package io.codetail.animation.arcanimator;

import android.graphics.PointF;
import java.util.Arrays;
/* loaded from: classes5.dex */
class ArcMetric {
    float mAnimationDegree;
    float mEndDegree;
    float mMidAxisSegment;
    float mRadius;
    Side mSide;
    float mSideDegree;
    float mStartDegree;
    float mStartEndSegment;
    float mZeroStartDegree;
    float mZeroStartSegment;
    PointF mStartPoint = new PointF();
    PointF mEndPoint = new PointF();
    PointF mMidPoint = new PointF();
    PointF[] mAxisPoint = new PointF[2];
    PointF mZeroPoint = new PointF();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.codetail.animation.arcanimator.ArcMetric$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$io$codetail$animation$arcanimator$Side;

        static {
            int[] iArr = new int[Side.values().length];
            $SwitchMap$io$codetail$animation$arcanimator$Side = iArr;
            try {
                iArr[Side.RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$io$codetail$animation$arcanimator$Side[Side.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    ArcMetric() {
    }

    private void calcAxisPoints() {
        PointF pointF = this.mStartPoint;
        float f10 = pointF.y;
        PointF pointF2 = this.mEndPoint;
        float f11 = pointF2.y;
        if (f10 <= f11 && f10 != f11) {
            PointF[] pointFArr = this.mAxisPoint;
            PointF pointF3 = pointFArr[0];
            PointF pointF4 = this.mMidPoint;
            float f12 = pointF4.x;
            float f13 = this.mMidAxisSegment;
            float f14 = this.mStartEndSegment;
            pointF3.x = f12 - (((f11 - f10) * f13) / f14);
            pointF3.y = pointF4.y + (((pointF2.x - pointF.x) * f13) / f14);
            PointF pointF5 = pointFArr[1];
            pointF5.x = pointF4.x + (((pointF2.y - pointF.y) * f13) / f14);
            pointF5.y = pointF4.y - ((f13 * (pointF2.x - pointF.x)) / f14);
            return;
        }
        PointF[] pointFArr2 = this.mAxisPoint;
        PointF pointF6 = pointFArr2[0];
        PointF pointF7 = this.mMidPoint;
        float f15 = pointF7.x;
        float f16 = this.mMidAxisSegment;
        float f17 = this.mStartEndSegment;
        pointF6.x = f15 + (((f11 - f10) * f16) / f17);
        pointF6.y = pointF7.y - (((pointF2.x - pointF.x) * f16) / f17);
        PointF pointF8 = pointFArr2[1];
        pointF8.x = pointF7.x - (((pointF2.y - pointF.y) * f16) / f17);
        pointF8.y = pointF7.y + ((f16 * (pointF2.x - pointF.x)) / f17);
    }

    private void calcDegrees() {
        this.mZeroStartSegment = (float) Math.sqrt(Math.pow(this.mZeroPoint.x - this.mStartPoint.x, 2.0d) + Math.pow(this.mZeroPoint.y - this.mStartPoint.y, 2.0d));
        this.mZeroStartDegree = Utils.acos(((Math.pow(this.mRadius, 2.0d) * 2.0d) - Math.pow(this.mZeroStartSegment, 2.0d)) / (Math.pow(this.mRadius, 2.0d) * 2.0d));
        int i10 = AnonymousClass1.$SwitchMap$io$codetail$animation$arcanimator$Side[this.mSide.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                PointF pointF = this.mStartPoint;
                float f10 = pointF.y;
                float f11 = this.mZeroPoint.y;
                if (f10 <= f11) {
                    PointF pointF2 = this.mEndPoint;
                    float f12 = pointF2.y;
                    if (f10 <= f12 && (f10 != f12 || pointF.x >= pointF2.x)) {
                        float f13 = 180.0f - this.mZeroStartDegree;
                        this.mStartDegree = f13;
                        this.mEndDegree = f13 + this.mAnimationDegree;
                        return;
                    }
                    float f14 = 180.0f - this.mZeroStartDegree;
                    this.mStartDegree = f14;
                    this.mEndDegree = f14 - this.mAnimationDegree;
                    return;
                } else if (f10 >= f11) {
                    PointF pointF3 = this.mEndPoint;
                    float f15 = pointF3.y;
                    if (f10 >= f15 && (f10 != f15 || pointF.x >= pointF3.x)) {
                        float f16 = this.mZeroStartDegree + 180.0f;
                        this.mStartDegree = f16;
                        this.mEndDegree = f16 - this.mAnimationDegree;
                        return;
                    }
                    float f17 = this.mZeroStartDegree + 180.0f;
                    this.mStartDegree = f17;
                    this.mEndDegree = f17 + this.mAnimationDegree;
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        PointF pointF4 = this.mStartPoint;
        float f18 = pointF4.y;
        float f19 = this.mZeroPoint.y;
        if (f18 <= f19) {
            PointF pointF5 = this.mEndPoint;
            float f20 = pointF5.y;
            if (f18 <= f20 && (f18 != f20 || pointF4.x <= pointF5.x)) {
                float f21 = this.mZeroStartDegree;
                this.mStartDegree = f21;
                this.mEndDegree = f21 - this.mAnimationDegree;
                return;
            }
            float f22 = this.mZeroStartDegree;
            this.mStartDegree = f22;
            this.mEndDegree = f22 + this.mAnimationDegree;
        } else if (f18 >= f19) {
            PointF pointF6 = this.mEndPoint;
            float f23 = pointF6.y;
            if (f18 >= f23 && (f18 != f23 || pointF4.x <= pointF6.x)) {
                float f24 = 0.0f - this.mZeroStartDegree;
                this.mStartDegree = f24;
                this.mEndDegree = f24 + this.mAnimationDegree;
                return;
            }
            float f25 = 0.0f - this.mZeroStartDegree;
            this.mStartDegree = f25;
            this.mEndDegree = f25 - this.mAnimationDegree;
        }
    }

    private void calcMidAxisSeg() {
        this.mMidAxisSegment = this.mRadius * Utils.sin(this.mSideDegree);
    }

    private void calcMidPoint() {
        PointF pointF = this.mMidPoint;
        PointF pointF2 = this.mStartPoint;
        float f10 = pointF2.x;
        float f11 = this.mStartEndSegment;
        PointF pointF3 = this.mEndPoint;
        pointF.x = f10 + (((f11 / 2.0f) * (pointF3.x - f10)) / f11);
        float f12 = pointF2.y;
        pointF.y = f12 + (((f11 / 2.0f) * (pointF3.y - f12)) / f11);
    }

    private void calcRadius() {
        float f10 = this.mAnimationDegree;
        this.mSideDegree = (180.0f - f10) / 2.0f;
        this.mRadius = (this.mStartEndSegment / Utils.sin(f10)) * Utils.sin(this.mSideDegree);
    }

    private void calcStartEndSeg() {
        this.mStartEndSegment = (float) Math.sqrt(Math.pow(this.mStartPoint.x - this.mEndPoint.x, 2.0d) + Math.pow(this.mStartPoint.y - this.mEndPoint.y, 2.0d));
    }

    private void calcZeroPoint() {
        int i10 = AnonymousClass1.$SwitchMap$io$codetail$animation$arcanimator$Side[this.mSide.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                PointF pointF = this.mZeroPoint;
                PointF pointF2 = this.mAxisPoint[Side.LEFT.value];
                pointF.x = pointF2.x - this.mRadius;
                pointF.y = pointF2.y;
                return;
            }
            return;
        }
        PointF pointF3 = this.mZeroPoint;
        PointF pointF4 = this.mAxisPoint[Side.RIGHT.value];
        pointF3.x = pointF4.x + this.mRadius;
        pointF3.y = pointF4.y;
    }

    private void createAxisVariables() {
        int i10 = 0;
        while (true) {
            PointF[] pointFArr = this.mAxisPoint;
            if (i10 < pointFArr.length) {
                pointFArr[i10] = new PointF();
                i10++;
            } else {
                return;
            }
        }
    }

    public static ArcMetric evaluate(float f10, float f11, float f12, float f13, float f14, Side side) {
        ArcMetric arcMetric = new ArcMetric();
        arcMetric.mStartPoint.set(f10, f11);
        arcMetric.mEndPoint.set(f12, f13);
        arcMetric.setDegree(f14);
        arcMetric.mSide = side;
        arcMetric.createAxisVariables();
        arcMetric.calcStartEndSeg();
        arcMetric.calcRadius();
        arcMetric.calcMidAxisSeg();
        arcMetric.calcMidPoint();
        arcMetric.calcAxisPoints();
        arcMetric.calcZeroPoint();
        arcMetric.calcDegrees();
        return arcMetric;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public PointF getAxisPoint() {
        return this.mAxisPoint[this.mSide.value];
    }

    public float getEndDegree() {
        return this.mEndDegree;
    }

    public float getStartDegree() {
        return this.mStartDegree;
    }

    public void setDegree(float f10) {
        float abs = Math.abs(f10);
        int i10 = (abs > 180.0f ? 1 : (abs == 180.0f ? 0 : -1));
        if (i10 > 0) {
            setDegree(abs % 180.0f);
        } else if (i10 == 0) {
            setDegree(abs - 1.0f);
        } else if (abs < 30.0f) {
            setDegree(30.0f);
        } else {
            this.mAnimationDegree = abs;
        }
    }

    public String toString() {
        return "ArcMetric{\nmStartPoint=" + this.mStartPoint + "\n mEndPoint=" + this.mEndPoint + "\n mMidPoint=" + this.mMidPoint + "\n mAxisPoint=" + Arrays.toString(this.mAxisPoint) + "\n mZeroPoint=" + this.mZeroPoint + "\n mStartEndSegment=" + this.mStartEndSegment + "\n mRadius=" + this.mRadius + "\n mMidAxisSegment=" + this.mMidAxisSegment + "\n mZeroStartSegment=" + this.mZeroStartSegment + "\n mAnimationDegree=" + this.mAnimationDegree + "\n mSideDegree=" + this.mSideDegree + "\n mZeroStartDegree=" + this.mZeroStartDegree + "\n mStartDegree=" + this.mStartDegree + "\n mEndDegree=" + this.mEndDegree + "\n mSide=" + this.mSide + '}';
    }
}
