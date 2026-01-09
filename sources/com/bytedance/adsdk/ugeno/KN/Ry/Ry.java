package com.bytedance.adsdk.ugeno.KN.Ry;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.adsdk.ugeno.ISU.jC;
import com.bytedance.adsdk.ugeno.KN.LbE;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class Ry extends LinearLayout {
    private int ISU;
    private int KN;
    private Context LbE;
    private int QM;
    private int QlQ;
    private List<View> Ry;
    private boolean jC;
    private int tU;
    private int zJ;

    public Ry(Context context) {
        super(context);
        this.tU = -65536;
        this.zJ = -16776961;
        this.QlQ = 5;
        this.KN = 20;
        this.ISU = 20;
        this.LbE = context;
        this.Ry = new ArrayList();
        Ry();
    }

    public void Ry(int i10, int i11) {
        for (View view : this.Ry) {
            view.setBackground(tU(this.zJ));
        }
        i10 = (i10 < 0 || i10 >= this.Ry.size()) ? 0 : 0;
        if (this.Ry.size() > 0) {
            this.Ry.get(i10).setBackground(tU(this.tU));
            this.QM = i11;
        }
    }

    public int getSize() {
        return this.Ry.size();
    }

    public void setLoop(boolean z10) {
        this.jC = z10;
    }

    public void setSelectedColor(int i10) {
        this.tU = i10;
    }

    public void setUnSelectedColor(int i10) {
        this.zJ = i10;
    }

    public void tU() {
        View view = new View(getContext());
        view.setClickable(false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.KN, this.ISU);
        int i10 = this.QlQ;
        layoutParams.leftMargin = i10;
        layoutParams.rightMargin = i10;
        addView(view, layoutParams);
        view.setBackground(tU(this.zJ));
        this.Ry.add(view);
    }

    public void Ry() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 80;
        setGravity(17);
        setOrientation(0);
        layoutParams.bottomMargin = (int) jC.Ry(this.LbE, 10.0f);
        setLayoutParams(layoutParams);
    }

    private GradientDrawable tU(int i10) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(i10);
        return gradientDrawable;
    }

    public void Ry(int i10) {
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.KN, this.ISU);
        int i11 = this.QlQ;
        layoutParams.leftMargin = i11;
        layoutParams.rightMargin = i11;
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(this.KN, this.ISU);
        int i12 = this.QlQ;
        layoutParams2.leftMargin = i12;
        layoutParams2.rightMargin = i12;
        int Ry = LbE.Ry(this.jC, this.QM, this.Ry.size());
        int Ry2 = LbE.Ry(this.jC, i10, this.Ry.size());
        if (this.Ry.size() == 0) {
            Ry2 = 0;
        }
        if (!this.Ry.isEmpty() && LbE.Ry(Ry, this.Ry) && LbE.Ry(Ry2, this.Ry)) {
            this.Ry.get(Ry).setBackground(tU(this.zJ));
            this.Ry.get(Ry).setLayoutParams(layoutParams2);
            this.Ry.get(Ry2).setBackground(tU(this.tU));
            this.Ry.get(Ry2).setLayoutParams(layoutParams);
            this.QM = i10;
        }
    }
}
