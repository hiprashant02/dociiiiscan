package com.bytedance.sdk.component.jC.Ry;

import android.os.HandlerThread;
import com.bytedance.sdk.component.utils.qv;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class tU extends qv implements zJ {
    private final HandlerThread tU;

    /* JADX INFO: Access modifiers changed from: package-private */
    public tU(HandlerThread handlerThread, qv.Ry ry) {
        super(handlerThread.getLooper(), ry);
        this.tU = handlerThread;
    }

    @Override // com.bytedance.sdk.component.jC.Ry.zJ
    public void Ry() {
        removeCallbacksAndMessages(null);
        WeakReference<qv.Ry> weakReference = this.Ry;
        if (weakReference != null) {
            weakReference.clear();
            this.Ry = null;
        }
    }

    public void tU() {
        HandlerThread handlerThread = this.tU;
        if (handlerThread != null) {
            handlerThread.quit();
        }
    }

    public void Ry(qv.Ry ry) {
        this.Ry = new WeakReference<>(ry);
    }
}
