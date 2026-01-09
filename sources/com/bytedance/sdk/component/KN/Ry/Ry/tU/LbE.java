package com.bytedance.sdk.component.KN.Ry.Ry.tU;

import com.bytedance.sdk.component.KN.Ry.LbE.Ry;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
/* loaded from: classes.dex */
public abstract class LbE<T extends com.bytedance.sdk.component.KN.Ry.LbE.Ry> {
    private String LbE;
    private com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry Ry;
    private Queue<T> tU = new ConcurrentLinkedQueue();
    private Queue<String> zJ;

    public LbE(com.bytedance.sdk.component.KN.Ry.LbE.tU.Ry ry, Queue<String> queue, String str) {
        this.Ry = ry;
        this.zJ = queue;
        this.LbE = str;
    }

    public void Ry(T t10) {
        Queue<T> queue = this.tU;
        if (queue == null || t10 == null) {
            return;
        }
        queue.offer(t10);
    }

    public synchronized boolean tU(int i10, int i11) {
        int size = this.tU.size();
        int Ry = this.Ry.Ry();
        if (i10 != 2 && i10 != 1) {
            if (size < Ry) {
                return false;
            }
            return true;
        } else if (com.bytedance.sdk.component.KN.Ry.zJ.Ry.zJ()) {
            if (size <= 0) {
                return false;
            }
            return true;
        } else if (size < Ry) {
            return false;
        } else {
            return true;
        }
    }

    public synchronized List<com.bytedance.sdk.component.KN.Ry.LbE.Ry> Ry(int i10, int i11) {
        if (tU(i10, i11)) {
            ArrayList arrayList = new ArrayList(this.Ry.Ry());
            do {
                T poll = this.tU.poll();
                if (poll == null) {
                    break;
                }
                arrayList.add(poll);
            } while (arrayList.size() != this.Ry.tU());
            return arrayList;
        }
        return null;
    }

    public synchronized void Ry(int i10, List<T> list) {
        if (i10 != -1 && i10 != 200 && i10 != 509) {
            this.tU.addAll(list);
        } else {
            this.tU.size();
        }
    }
}
