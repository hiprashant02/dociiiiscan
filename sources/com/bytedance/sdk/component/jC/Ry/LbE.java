package com.bytedance.sdk.component.jC.Ry;

import com.bytedance.sdk.component.jC.Ry.zJ;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
/* loaded from: classes.dex */
public class LbE<T extends zJ> {
    private int Ry;
    private BlockingQueue<T> tU = new LinkedBlockingQueue();

    private LbE(int i10) {
        this.Ry = i10;
    }

    public static LbE Ry(int i10) {
        return new LbE(i10);
    }

    public T Ry() {
        return this.tU.poll();
    }

    public boolean Ry(T t10) {
        if (t10 == null) {
            return false;
        }
        t10.Ry();
        if (this.tU.size() >= this.Ry) {
            return false;
        }
        return this.tU.offer(t10);
    }
}
