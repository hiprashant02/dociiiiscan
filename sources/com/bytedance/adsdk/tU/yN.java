package com.bytedance.adsdk.tU;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
/* loaded from: classes.dex */
public class yN<T> {
    public static Executor Ry = Executors.newCachedThreadPool();
    private final Handler LbE;
    private volatile AC<T> QlQ;
    private final Set<jOT<T>> tU;
    private final Set<jOT<Throwable>> zJ;

    /* loaded from: classes.dex */
    private class Ry extends FutureTask<AC<T>> {
        Ry(Callable<AC<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            if (!isCancelled()) {
                try {
                    yN.this.Ry((AC) get());
                } catch (InterruptedException | ExecutionException e10) {
                    yN.this.Ry(new AC(e10));
                }
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public yN(Callable<AC<T>> callable) {
        this(callable, false);
    }

    public synchronized yN<T> LbE(jOT<Throwable> jot) {
        this.zJ.remove(jot);
        return this;
    }

    public synchronized yN<T> tU(jOT<T> jot) {
        this.tU.remove(jot);
        return this;
    }

    public synchronized yN<T> zJ(jOT<Throwable> jot) {
        AC<T> ac2 = this.QlQ;
        if (ac2 != null && ac2.tU() != null) {
            jot.Ry(ac2.tU());
        }
        this.zJ.add(jot);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public yN(Callable<AC<T>> callable, boolean z10) {
        this.tU = new LinkedHashSet(1);
        this.zJ = new LinkedHashSet(1);
        this.LbE = new Handler(Looper.getMainLooper());
        this.QlQ = null;
        if (z10) {
            try {
                Ry((AC) callable.call());
                return;
            } catch (Throwable th2) {
                Ry((AC) new AC<>(th2));
                return;
            }
        }
        Ry.execute(new Ry(callable));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ry(AC<T> ac2) {
        if (this.QlQ == null) {
            this.QlQ = ac2;
            Ry();
            return;
        }
        throw new IllegalStateException("A task may only be set once.");
    }

    public synchronized yN<T> Ry(jOT<T> jot) {
        AC<T> ac2 = this.QlQ;
        if (ac2 != null && ac2.Ry() != null) {
            jot.Ry(ac2.Ry());
        }
        this.tU.add(jot);
        return this;
    }

    private void Ry() {
        this.LbE.post(new Runnable() { // from class: com.bytedance.adsdk.tU.yN.1
            @Override // java.lang.Runnable
            public void run() {
                AC ac2 = yN.this.QlQ;
                if (ac2 == null) {
                    return;
                }
                if (ac2.Ry() != null) {
                    yN.this.Ry((yN) ac2.Ry());
                } else {
                    yN.this.Ry(ac2.tU());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void Ry(T t10) {
        for (jOT jot : new ArrayList(this.tU)) {
            jot.Ry(t10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void Ry(Throwable th2) {
        ArrayList<jOT> arrayList = new ArrayList(this.zJ);
        if (arrayList.isEmpty()) {
            return;
        }
        for (jOT jot : arrayList) {
            jot.Ry(th2);
        }
    }
}
