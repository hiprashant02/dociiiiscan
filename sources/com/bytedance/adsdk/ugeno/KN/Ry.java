package com.bytedance.adsdk.ugeno.KN;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.jC.zJ;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes.dex */
public abstract class Ry<T> extends FrameLayout implements zJ.LbE {
    private boolean AC;
    private C0173Ry ACI;
    private boolean BOt;
    private com.bytedance.adsdk.ugeno.KN.Ry.Ry FtF;
    private int ISU;
    private int KN;
    private int LbE;
    private float QM;
    private int QlQ;
    protected List<T> Ry;
    private final Runnable eJ;
    private int fzd;
    private String jC;
    private boolean jOT;

    /* renamed from: kj  reason: collision with root package name */
    private int f10603kj;
    private int pjf;

    /* renamed from: ri  reason: collision with root package name */
    private final Runnable f10604ri;
    protected com.bytedance.adsdk.ugeno.jC.zJ tU;
    private zJ vv;
    private boolean yN;
    private int zJ;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.bytedance.adsdk.ugeno.KN.Ry$Ry  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0173Ry extends com.bytedance.adsdk.ugeno.jC.tU {
        C0173Ry() {
        }

        @Override // com.bytedance.adsdk.ugeno.jC.tU
        public int Ry(Object obj) {
            return -2;
        }

        @Override // com.bytedance.adsdk.ugeno.jC.tU
        public boolean Ry(View view, Object obj) {
            return view == obj;
        }

        @Override // com.bytedance.adsdk.ugeno.jC.tU
        public int Ry() {
            if (Ry.this.AC) {
                return Integer.MAX_VALUE;
            }
            return Ry.this.Ry.size();
        }

        @Override // com.bytedance.adsdk.ugeno.jC.tU
        public Object Ry(ViewGroup viewGroup, int i10) {
            View Ry = Ry.this.Ry(i10, LbE.Ry(Ry.this.AC, i10, Ry.this.Ry.size()));
            viewGroup.addView(Ry);
            return Ry;
        }

        @Override // com.bytedance.adsdk.ugeno.jC.tU
        public void Ry(ViewGroup viewGroup, int i10, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // com.bytedance.adsdk.ugeno.jC.tU
        public float Ry(int i10) {
            if (Ry.this.QM <= 0.0f) {
                return 1.0f;
            }
            return 1.0f / Ry.this.QM;
        }
    }

    /* loaded from: classes.dex */
    class tU extends com.bytedance.adsdk.ugeno.jC.zJ {
        public tU(Context context) {
            super(context);
        }

        @Override // com.bytedance.adsdk.ugeno.jC.zJ, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (Ry.this.yN) {
                try {
                    return super.onInterceptTouchEvent(motionEvent);
                } catch (IllegalArgumentException unused) {
                    return false;
                }
            }
            return false;
        }

        @Override // com.bytedance.adsdk.ugeno.jC.zJ, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (Ry.this.yN) {
                try {
                    return super.onTouchEvent(motionEvent);
                } catch (IllegalArgumentException unused) {
                    return false;
                }
            }
            return false;
        }
    }

    public Ry(Context context) {
        super(context);
        this.Ry = new CopyOnWriteArrayList();
        this.zJ = 2000;
        this.LbE = 500;
        this.QlQ = 10;
        this.KN = -1;
        this.ISU = -1;
        this.jC = "normal";
        this.QM = 1.0f;
        this.BOt = true;
        this.jOT = true;
        this.AC = true;
        this.yN = true;
        this.fzd = 0;
        this.f10603kj = 0;
        this.pjf = 0;
        this.f10604ri = new Runnable() { // from class: com.bytedance.adsdk.ugeno.KN.Ry.1
            @Override // java.lang.Runnable
            public void run() {
                int currentItem = Ry.this.tU.getCurrentItem() + 1;
                if (Ry.this.AC) {
                    if (currentItem >= Integer.MAX_VALUE) {
                        Ry.this.tU.Ry(1073741823, false);
                    } else {
                        Ry.this.tU.Ry(currentItem, true);
                    }
                } else if (currentItem >= Ry.this.tU.getAdapter().Ry()) {
                    Ry.this.tU.Ry(0, false);
                } else {
                    Ry.this.tU.Ry(currentItem, true);
                }
            }
        };
        this.eJ = new Runnable() { // from class: com.bytedance.adsdk.ugeno.KN.Ry.2
            @Override // java.lang.Runnable
            public void run() {
                if (Ry.this.jOT) {
                    int currentItem = Ry.this.tU.getCurrentItem() + 1;
                    if (Ry.this.AC) {
                        if (currentItem >= Integer.MAX_VALUE) {
                            Ry.this.tU.Ry(1073741823, false);
                        } else {
                            Ry.this.tU.Ry(currentItem, true);
                        }
                        Ry ry = Ry.this;
                        ry.postDelayed(ry.eJ, Ry.this.zJ);
                    } else if (currentItem >= Ry.this.tU.getAdapter().Ry()) {
                        Ry.this.tU.Ry(0, false);
                        Ry ry2 = Ry.this;
                        ry2.postDelayed(ry2.eJ, Ry.this.zJ);
                    } else {
                        Ry.this.tU.Ry(currentItem, true);
                        Ry ry3 = Ry.this;
                        ry3.postDelayed(ry3.eJ, Ry.this.zJ);
                    }
                }
            }
        };
        this.tU = new tU(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(this.tU, layoutParams);
        com.bytedance.adsdk.ugeno.KN.Ry.Ry ry = new com.bytedance.adsdk.ugeno.KN.Ry.Ry(context);
        this.FtF = ry;
        addView(ry);
    }

    public abstract View ISU(int i10);

    public void QM(int i10) {
        Ry(this.jC, this.QlQ, this.KN, this.ISU, true);
        if (this.ACI == null) {
            this.ACI = new C0173Ry();
            this.tU.Ry((zJ.LbE) this);
            this.tU.setAdapter(this.ACI);
        }
        if (this.AC) {
            if (i10 >= Integer.MAX_VALUE) {
                this.tU.Ry(1073741823, false);
            } else {
                this.tU.Ry(i10, true);
            }
        } else if (i10 >= 0 && i10 < this.Ry.size()) {
            this.tU.Ry(i10, true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.jOT) {
            int action = motionEvent.getAction();
            if (action != 1 && action != 3 && action != 4) {
                if (action == 0) {
                    zJ();
                }
            } else {
                tU();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public com.bytedance.adsdk.ugeno.jC.tU getAdapter() {
        return this.tU.getAdapter();
    }

    public int getCurrentItem() {
        return this.tU.getCurrentItem();
    }

    public com.bytedance.adsdk.ugeno.jC.zJ getViewPager() {
        return this.tU;
    }

    @Override // com.bytedance.adsdk.ugeno.jC.zJ.LbE
    public void jC(int i10) {
        boolean z10;
        boolean z11;
        if (this.vv != null) {
            int Ry = LbE.Ry(this.AC, i10, this.Ry.size());
            zJ zJVar = this.vv;
            boolean z12 = this.AC;
            if (Ry == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (Ry == this.Ry.size() - 1) {
                z11 = true;
            } else {
                z11 = false;
            }
            zJVar.Ry(z12, Ry, i10, z10, z11);
        }
        if (this.BOt) {
            this.FtF.Ry(i10);
        }
    }

    public void setOnPageChangeListener(zJ zJVar) {
        this.vv = zJVar;
    }

    public Ry KN(int i10) {
        this.ISU = i10;
        Ry(this.jC, this.QlQ, this.KN, i10, true);
        return this;
    }

    public Ry LbE(int i10) {
        this.QlQ = i10;
        Ry(this.jC, i10, this.KN, this.ISU, true);
        return this;
    }

    public Ry QlQ(int i10) {
        this.KN = i10;
        Ry(this.jC, this.QlQ, i10, this.ISU, true);
        return this;
    }

    public Ry Ry(boolean z10) {
        this.jOT = z10;
        tU();
        return this;
    }

    public Ry tU(boolean z10) {
        this.BOt = z10;
        return this;
    }

    public Ry zJ(int i10) {
        this.FtF.setUnSelectedColor(i10);
        return this;
    }

    public Ry tU(int i10) {
        this.FtF.setSelectedColor(i10);
        return this;
    }

    public Ry zJ(boolean z10) {
        this.FtF.setLoop(z10);
        if (this.AC != z10) {
            int Ry = LbE.Ry(z10, this.tU.getCurrentItem(), this.Ry.size());
            this.AC = z10;
            C0173Ry c0173Ry = this.ACI;
            if (c0173Ry != null) {
                c0173Ry.zJ();
                this.tU.setCurrentItem(Ry);
            }
        }
        return this;
    }

    public Ry Ry(int i10) {
        this.zJ = i10;
        tU();
        return this;
    }

    public void tU() {
        removeCallbacks(this.eJ);
        postDelayed(this.eJ, this.zJ);
    }

    public Ry Ry(float f10) {
        this.QM = f10;
        return this;
    }

    public Ry Ry(String str) {
        this.jC = str;
        Ry(str, this.QlQ, this.KN, this.ISU, true);
        return this;
    }

    public void Ry(String str, int i10, int i11, int i12, boolean z10) {
        C0173Ry c0173Ry = this.ACI;
        if (c0173Ry != null) {
            c0173Ry.zJ();
        }
        setClipChildren(false);
        this.tU.setClipChildren(false);
        this.tU.setPageMargin(i10);
        ViewGroup.LayoutParams layoutParams = this.tU.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = i11 + i10;
            marginLayoutParams.rightMargin = i12 + i10;
            this.tU.setLayoutParams(layoutParams);
        }
        if (TextUtils.equals(str, "linear")) {
            this.tU.Ry(false, (zJ.QlQ) new com.bytedance.adsdk.ugeno.KN.tU.Ry());
        } else {
            this.tU.Ry(false, (zJ.QlQ) null);
        }
        this.tU.setOffscreenPageLimit((int) this.QM);
    }

    public void zJ() {
        removeCallbacks(this.eJ);
    }

    public void Ry() {
        int i10;
        Ry(this.jC, this.QlQ, this.KN, this.ISU, true);
        if (this.ACI == null) {
            this.ACI = new C0173Ry();
            this.tU.Ry((zJ.LbE) this);
            this.tU.setAdapter(this.ACI);
        }
        int i11 = this.fzd;
        if (i11 < 0 || i11 >= this.Ry.size()) {
            this.fzd = 0;
        }
        if (this.AC) {
            i10 = this.fzd + 1073741823;
        } else {
            i10 = this.fzd;
        }
        this.tU.Ry(i10, true);
        if (!this.AC) {
            jC(i10);
        }
        if (this.jOT) {
            tU();
        }
    }

    public View Ry(int i10, int i11) {
        if (this.Ry.size() == 0) {
            return new View(getContext());
        }
        View ISU = ISU(i11);
        FrameLayout frameLayout = new FrameLayout(getContext());
        if (ISU instanceof ViewGroup) {
            frameLayout.setClipChildren(true);
        }
        if (ISU.getParent() instanceof ViewGroup) {
            ((ViewGroup) ISU.getParent()).removeView(ISU);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout.addView(ISU, layoutParams);
        frameLayout.addView(new View(getContext()), new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    public Ry<T> Ry(T t10) {
        if (t10 != null) {
            this.Ry.add(t10);
            if (this.BOt) {
                this.FtF.tU();
            }
        }
        C0173Ry c0173Ry = this.ACI;
        if (c0173Ry != null) {
            c0173Ry.zJ();
            this.FtF.Ry(this.fzd, this.tU.getCurrentItem());
        }
        return this;
    }

    @Override // com.bytedance.adsdk.ugeno.jC.zJ.LbE
    public void Ry(int i10, float f10, int i11) {
        if (this.vv != null) {
            LbE.Ry(this.AC, i10, this.Ry.size());
        }
    }
}
