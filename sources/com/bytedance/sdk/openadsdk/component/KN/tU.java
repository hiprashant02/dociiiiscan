package com.bytedance.sdk.openadsdk.component.KN;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
/* loaded from: classes.dex */
public class tU implements Handler.Callback {
    private boolean ISU;
    private final com.bytedance.sdk.openadsdk.component.jC.Ry tU;
    private Ry zJ;
    private Handler Ry = new Handler(Looper.myLooper(), this);
    private int LbE = 0;
    private int QlQ = 5;
    private int KN = 0;

    public tU(com.bytedance.sdk.openadsdk.component.jC.Ry ry) {
        this.tU = ry;
    }

    public void LbE() {
        Handler handler = this.Ry;
        if (handler != null) {
            handler.removeMessages(100);
        }
    }

    public void QlQ() {
        this.Ry.removeCallbacksAndMessages(null);
        this.Ry = null;
    }

    public void Ry(int i10) {
        this.LbE = i10;
        int i11 = this.QlQ - i10;
        this.tU.Ry(i11);
        if (i10 <= 0) {
            Ry ry = this.zJ;
            if (ry != null && !this.ISU) {
                ry.tU();
                this.ISU = true;
            }
            i10 = 0;
        }
        boolean z10 = i11 >= this.KN;
        Ry ry2 = this.zJ;
        if (ry2 != null) {
            ry2.Ry(i10, i11, z10);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (message.what == 100 && this.Ry != null) {
            int i10 = message.arg1;
            Ry(i10);
            if (i10 > 0) {
                Message obtain = Message.obtain();
                obtain.what = 100;
                obtain.arg1 = i10 - 1;
                this.Ry.sendMessageDelayed(obtain, 1000L);
            }
        }
        return true;
    }

    public void tU(int i10) {
        this.KN = i10;
    }

    public void zJ() {
        if (this.Ry != null) {
            Message obtain = Message.obtain();
            obtain.what = 100;
            obtain.arg1 = this.LbE;
            this.Ry.sendMessage(obtain);
        }
    }

    public void tU() {
        Handler handler = this.Ry;
        if (handler != null) {
            handler.sendMessage(handler.obtainMessage(100, this.QlQ, 0));
        }
    }

    public void Ry(float f10) {
        int i10 = (int) f10;
        this.QlQ = i10;
        if (i10 <= 0) {
            this.QlQ = 5;
        }
    }

    public void Ry(Ry ry) {
        this.zJ = ry;
    }

    public int Ry() {
        return this.KN;
    }
}
