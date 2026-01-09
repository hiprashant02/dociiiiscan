package com.bytedance.sdk.openadsdk.core.tU;

import android.graphics.Point;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.FtF;
import com.bytedance.sdk.openadsdk.core.settings.AC;
/* loaded from: classes.dex */
public abstract class zJ implements View.OnClickListener, View.OnTouchListener {
    private static float LbE = 0.0f;
    private static long QlQ = 0;
    private static float Ry = 0.0f;
    protected static int gM = 8;
    private static float tU;
    private static float zJ;

    /* renamed from: qi  reason: collision with root package name */
    protected View f10928qi;
    protected float eJ = -1.0f;

    /* renamed from: kp  reason: collision with root package name */
    protected float f10927kp = -1.0f;
    protected float pIU = -1.0f;
    protected float qv = -1.0f;
    protected long Gn = -1;
    protected long utO = -1;
    protected int VgX = -1;

    /* renamed from: bi  reason: collision with root package name */
    protected int f10926bi = -1024;
    protected int iy = -1;
    protected boolean kV = true;
    public SparseArray<Ry> MSB = new SparseArray<>();
    private int KN = 0;
    private int ISU = 0;

    /* loaded from: classes.dex */
    public static class Ry {
        public long LbE;
        public int Ry;
        public double tU;
        public double zJ;

        public Ry(int i10, double d10, double d11, long j10) {
            this.Ry = i10;
            this.tU = d10;
            this.zJ = d11;
            this.LbE = j10;
        }
    }

    static {
        if (FtF.Ry() != null) {
            gM = FtF.tU();
        }
        Ry = 0.0f;
        tU = 0.0f;
        zJ = 0.0f;
        LbE = 0.0f;
        QlQ = 0L;
    }

    private boolean Ry(View view, Point point) {
        int i10;
        int i11;
        int i12;
        int i13;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i14 = 0; i14 < viewGroup.getChildCount(); i14++) {
                View childAt = viewGroup.getChildAt(i14);
                if (tU.zJ(childAt)) {
                    int[] iArr = new int[2];
                    childAt.getLocationOnScreen(iArr);
                    return view.isShown() && (i10 = point.x) >= (i11 = iArr[0]) && i10 <= i11 + childAt.getWidth() && (i12 = point.y) >= (i13 = iArr[1]) && i12 <= i13 + childAt.getHeight();
                } else if (Ry(childAt, point)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean ISU() {
        return this.kV;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public abstract void Ry(View view, float f10, float f11, float f12, float f13, SparseArray<Ry> sparseArray, boolean z10);

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!AC.Ry()) {
            return;
        }
        Ry(view, this.eJ, this.f10927kp, this.pIU, this.qv, this.MSB, this.kV);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x006f, code lost:
        if (com.bytedance.sdk.openadsdk.core.tU.zJ.LbE <= r3) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouch(android.view.View r14, android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.tU.zJ.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
