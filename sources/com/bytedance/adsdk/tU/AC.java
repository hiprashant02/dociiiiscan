package com.bytedance.adsdk.tU;

import java.util.Arrays;
/* loaded from: classes.dex */
public final class AC<V> {
    private final V Ry;
    private final Throwable tU;

    public AC(V v10) {
        this.Ry = v10;
        this.tU = null;
    }

    public V Ry() {
        return this.Ry;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AC)) {
            return false;
        }
        AC ac2 = (AC) obj;
        if (Ry() != null && Ry().equals(ac2.Ry())) {
            return true;
        }
        if (tU() == null || ac2.tU() == null) {
            return false;
        }
        return tU().toString().equals(tU().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Ry(), tU()});
    }

    public Throwable tU() {
        return this.tU;
    }

    public AC(Throwable th2) {
        this.tU = th2;
        this.Ry = null;
    }
}
