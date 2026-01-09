package com.bytedance.adsdk.ugeno.QlQ;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class zJ {
    int AC;
    boolean ACI;
    float BOt;
    boolean FtF;
    int ISU;
    int KN;
    int QM;
    int QlQ;
    int jC;
    float jOT;

    /* renamed from: kj  reason: collision with root package name */
    int f10618kj;
    int pjf;
    int yN;
    int Ry = Integer.MAX_VALUE;
    int tU = Integer.MAX_VALUE;
    int zJ = Integer.MIN_VALUE;
    int LbE = Integer.MIN_VALUE;
    List<Integer> fzd = new ArrayList();

    public int Ry() {
        return this.ISU;
    }

    public int tU() {
        return this.jC - this.QM;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void Ry(View view, int i10, int i11, int i12, int i13) {
        tU tUVar = (tU) view.getLayoutParams();
        this.Ry = Math.min(this.Ry, (view.getLeft() - tUVar.yN()) - i10);
        this.tU = Math.min(this.tU, (view.getTop() - tUVar.fzd()) - i11);
        this.zJ = Math.max(this.zJ, view.getRight() + tUVar.kj() + i12);
        this.LbE = Math.max(this.LbE, view.getBottom() + tUVar.pjf() + i13);
    }
}
