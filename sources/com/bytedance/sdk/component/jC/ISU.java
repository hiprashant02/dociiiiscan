package com.bytedance.sdk.component.jC;

import java.util.concurrent.Callable;
import java.util.concurrent.FutureTask;
/* loaded from: classes.dex */
public class ISU<V> extends FutureTask<V> implements Comparable<ISU<V>> {
    private int Ry;
    private int tU;

    public ISU(Callable<V> callable, int i10, int i11) {
        super(callable);
        this.Ry = i10 == -1 ? 5 : i10;
        this.tU = i11;
    }

    @Override // java.lang.Comparable
    /* renamed from: Ry */
    public int compareTo(ISU isu) {
        if (Ry() < isu.Ry()) {
            return 1;
        }
        return Ry() > isu.Ry() ? -1 : 0;
    }

    public int Ry() {
        return this.Ry;
    }

    public ISU(Runnable runnable, V v10, int i10, int i11) {
        super(runnable, v10);
        this.Ry = i10 == -1 ? 5 : i10;
        this.tU = i11;
    }
}
