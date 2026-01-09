package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.bytedance.sdk.component.utils.qv;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class ISU extends View implements qv.Ry {
    private boolean AC;
    private final AtomicBoolean BOt;
    private boolean ISU;
    private List<View> KN;
    private View LbE;
    private final Handler QM;
    private List<View> QlQ;
    private boolean Ry;
    private int jC;
    private ViewTreeObserver.OnGlobalLayoutListener jOT;
    private boolean tU;
    private final Runnable yN;
    private Ry zJ;

    /* loaded from: classes.dex */
    public interface Ry {
        void Ry();

        void Ry(View view);

        void Ry(boolean z10);

        void tU();
    }

    public ISU(Context context, View view) {
        super(FtF.Ry());
        this.QM = new com.bytedance.sdk.component.utils.qv(fzd.tU().getLooper(), this);
        this.BOt = new AtomicBoolean(true);
        this.AC = false;
        this.yN = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ISU.3
            @Override // java.lang.Runnable
            public void run() {
                if (ISU.this.zJ != null) {
                    ISU.this.zJ.Ry(ISU.this.LbE);
                }
            }
        };
        this.LbE = view;
        setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        this.jOT = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.bytedance.sdk.openadsdk.core.ISU.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (!ISU.this.AC) {
                    ISU.this.QlQ();
                    ISU.this.LbE();
                }
            }
        };
    }

    @Override // android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.ISU = false;
        tU();
        if (this.jOT != null) {
            getViewTreeObserver().addOnGlobalLayoutListener(this.jOT);
        }
    }

    @Override // android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        QlQ();
        this.ISU = true;
        zJ();
        Ry(false);
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        tU();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        zJ();
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z10) {
        super.onWindowFocusChanged(z10);
        Ry ry = this.zJ;
        if (ry != null) {
            ry.Ry(z10);
        }
    }

    public void setAdType(int i10) {
        this.jC = i10;
    }

    public void setCallback(Ry ry) {
        this.zJ = ry;
    }

    public void setNeedCheckingShow(boolean z10) {
        this.tU = z10;
        if (!z10 && this.Ry) {
            QlQ();
        } else if (z10 && !this.Ry) {
            LbE();
        }
    }

    public void setRefClickViews(List<View> list) {
        this.QlQ = list;
    }

    public void setRefCreativeViews(List<View> list) {
        this.KN = list;
    }

    private boolean KN() {
        View view = this.LbE;
        if (view instanceof com.bytedance.sdk.openadsdk.core.jC.vv) {
            return ((com.bytedance.sdk.openadsdk.core.jC.vv) view).kj();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void LbE() {
        if (!this.tU || this.Ry) {
            return;
        }
        this.Ry = true;
        this.QM.sendEmptyMessage(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void QlQ() {
        if (this.Ry) {
            this.QM.removeCallbacksAndMessages(null);
            this.Ry = false;
        }
    }

    private void tU() {
        Ry ry;
        if (!this.BOt.getAndSet(false) || (ry = this.zJ) == null) {
            return;
        }
        ry.Ry();
    }

    private void zJ() {
        Ry ry;
        if (this.BOt.getAndSet(true) || (ry = this.zJ) == null) {
            return;
        }
        ry.tU();
    }

    public void Ry() {
        Ry(this.QlQ, (com.bytedance.sdk.openadsdk.core.tU.zJ) null);
        Ry(this.KN, (com.bytedance.sdk.openadsdk.core.tU.zJ) null);
    }

    public void Ry(List<View> list, com.bytedance.sdk.openadsdk.core.tU.zJ zJVar) {
        if (com.bytedance.sdk.component.utils.BOt.tU(list)) {
            for (View view : list) {
                if (view != null) {
                    view.setOnClickListener(zJVar);
                    view.setOnTouchListener(zJVar);
                }
            }
        }
    }

    @Override // com.bytedance.sdk.component.utils.qv.Ry
    public void Ry(Message message) {
        if (message.what == 1 && this.Ry) {
            if (KN() && gM.Ry(this.LbE, 20, this.jC)) {
                QlQ();
                this.AC = true;
                fzd.zJ().post(this.yN);
                Ry(true);
                return;
            }
            this.QM.sendEmptyMessageDelayed(1, 1000L);
        }
    }

    private void Ry(final boolean z10) {
        final ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        com.bytedance.sdk.component.utils.ISU.tU().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ISU.2
            @Override // java.lang.Runnable
            public void run() {
                ViewTreeObserver viewTreeObserver2;
                if (ISU.this.jOT != null && (viewTreeObserver2 = viewTreeObserver) != null) {
                    try {
                        viewTreeObserver2.removeOnGlobalLayoutListener(ISU.this.jOT);
                    } catch (Exception unused) {
                    }
                }
                if (z10) {
                    ISU.this.jOT = null;
                }
            }
        });
    }
}
