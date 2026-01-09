package com.bytedance.sdk.openadsdk.core.jC;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.model.BOt;
import com.bytedance.sdk.openadsdk.utils.uV;
/* loaded from: classes.dex */
public class kp extends GestureDetector {
    private final Ry Ry;
    private final com.bytedance.sdk.openadsdk.core.tU.KN tU;

    /* loaded from: classes.dex */
    static class Ry extends GestureDetector.SimpleOnGestureListener {
        boolean Ry = false;

        Ry() {
        }

        void Ry() {
            this.Ry = false;
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
        public boolean onSingleTapUp(MotionEvent motionEvent) {
            this.Ry = true;
            return super.onSingleTapUp(motionEvent);
        }

        boolean tU() {
            return this.Ry;
        }
    }

    public kp(Context context) {
        this(context, new Ry());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Ry() {
        this.Ry.Ry();
    }

    @Override // android.view.GestureDetector
    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.tU.Ry(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    public boolean tU() {
        return this.Ry.tU();
    }

    public kp(Context context, Ry ry) {
        super(context, ry);
        this.Ry = ry;
        this.tU = new com.bytedance.sdk.openadsdk.core.tU.KN();
        setIsLongpressEnabled(false);
    }

    public com.bytedance.sdk.openadsdk.core.model.BOt Ry(Context context, View view, View view2) {
        if (this.tU == null) {
            return new BOt.Ry().Ry();
        }
        return new BOt.Ry().KN(this.tU.Ry).QlQ(this.tU.tU).LbE(this.tU.zJ).zJ(this.tU.LbE).tU(this.tU.QlQ).Ry(this.tU.KN).tU(uV.Ry(view)).Ry(uV.Ry(view2)).zJ(uV.zJ(view)).LbE(uV.zJ(view2)).LbE(this.tU.ISU).QlQ(this.tU.jC).KN(this.tU.QM).Ry(this.tU.AC).tU(com.bytedance.sdk.openadsdk.core.QM.tU().Ry() ? 1 : 2).Ry("vessel").Ry(uV.QlQ(context)).zJ(uV.ISU(context)).tU(uV.KN(context)).Ry();
    }
}
