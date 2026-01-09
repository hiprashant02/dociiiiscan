package com.bytedance.sdk.component.KN.Ry.QlQ;

import com.microsoft.identity.common.java.cache.CacheKeyValueDelegate;
import java.util.UUID;
/* loaded from: classes.dex */
public abstract class QlQ implements Comparable<QlQ>, Runnable {
    private int Ry = 5;
    private String tU = UUID.randomUUID().toString() + CacheKeyValueDelegate.CACHE_VALUE_SEPARATOR + String.valueOf(System.nanoTime());
    private String zJ;

    public QlQ(String str) {
        this.zJ = str;
    }

    public void Ry(int i10) {
        this.Ry = i10;
    }

    public int Ry() {
        return this.Ry;
    }

    @Override // java.lang.Comparable
    /* renamed from: Ry */
    public int compareTo(QlQ qlQ) {
        if (Ry() < qlQ.Ry()) {
            return 1;
        }
        return Ry() >= qlQ.Ry() ? -1 : 0;
    }
}
