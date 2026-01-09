package com.vungle.ads.internal.task;

import com.vungle.ads.internal.executor.i;
import kotlin.jvm.internal.r;
/* compiled from: PriorityRunnable.kt */
/* loaded from: classes5.dex */
public abstract class h implements i.b {
    @Override // java.lang.Comparable
    public int compareTo(Object other) {
        r.g(other, "other");
        if (other instanceof h) {
            return r.i(((h) other).getPriority(), getPriority());
        }
        return -1;
    }

    public abstract int getPriority();
}
