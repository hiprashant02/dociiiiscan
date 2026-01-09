package com.bytedance.sdk.component.utils;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public class qv extends Handler {
    protected WeakReference<Ry> Ry;

    /* loaded from: classes.dex */
    public interface Ry {
        void Ry(Message message);
    }

    public qv(Ry ry) {
        if (ry != null) {
            this.Ry = new WeakReference<>(ry);
        }
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        Ry ry;
        WeakReference<Ry> weakReference = this.Ry;
        if (weakReference != null && (ry = weakReference.get()) != null && message != null) {
            ry.Ry(message);
        }
    }

    public qv(Looper looper, Ry ry) {
        super(looper);
        if (ry != null) {
            this.Ry = new WeakReference<>(ry);
        }
    }
}
