package com.bytedance.sdk.component.adexpress.KN;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Xfermode;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public class AC extends View {
    private Xfermode AC;
    private Bitmap BOt;
    private int ISU;
    private int KN;
    private int LbE;
    private int[] QM;
    private int QlQ;
    Rect Ry;
    private LinearGradient fzd;
    private int jC;
    private Paint jOT;

    /* renamed from: kj  reason: collision with root package name */
    private final List<Ry> f10691kj;
    Rect tU;
    private PorterDuff.Mode yN;
    private int zJ;

    /* loaded from: classes.dex */
    public static class Ry {
        private final int Ry;
        private int tU = 0;

        public Ry(int i10) {
            this.Ry = i10;
        }

        public void Ry() {
            this.tU += this.Ry;
        }
    }

    public AC(Context context) {
        super(context);
        this.yN = PorterDuff.Mode.DST_IN;
        this.f10691kj = new ArrayList();
        Ry();
    }

    private void Ry() {
        this.zJ = com.bytedance.sdk.component.utils.vv.LbE(getContext(), "tt_splash_unlock_image_arrow");
        this.LbE = Color.parseColor("#00ffffff");
        this.QlQ = Color.parseColor("#ffffffff");
        int parseColor = Color.parseColor("#00ffffff");
        this.KN = parseColor;
        this.ISU = 10;
        this.jC = 40;
        this.QM = new int[]{this.LbE, this.QlQ, parseColor};
        setLayerType(1, null);
        this.jOT = new Paint(1);
        this.BOt = BitmapFactory.decodeResource(getResources(), this.zJ);
        this.AC = new PorterDuffXfermode(this.yN);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawBitmap(this.BOt, this.Ry, this.tU, this.jOT);
        canvas.save();
        Iterator<Ry> it2 = this.f10691kj.iterator();
        while (it2.hasNext()) {
            Ry next = it2.next();
            this.fzd = new LinearGradient(next.tU, 0.0f, next.tU + this.jC, this.ISU, this.QM, (float[]) null, Shader.TileMode.CLAMP);
            this.jOT.setColor(-1);
            this.jOT.setShader(this.fzd);
            canvas.drawRect(0.0f, 0.0f, getWidth(), getHeight(), this.jOT);
            this.jOT.setShader(null);
            next.Ry();
            if (next.tU > getWidth()) {
                it2.remove();
            }
        }
        this.jOT.setXfermode(this.AC);
        canvas.drawBitmap(this.BOt, this.Ry, this.tU, this.jOT);
        this.jOT.setXfermode(null);
        canvas.restore();
        invalidate();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (this.BOt == null) {
            return;
        }
        this.Ry = new Rect(0, 0, this.BOt.getWidth(), this.BOt.getHeight());
        this.tU = new Rect(0, 0, getWidth(), getHeight());
    }

    public void Ry(int i10) {
        this.f10691kj.add(new Ry(i10));
        postInvalidate();
    }
}
