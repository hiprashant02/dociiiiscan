package com.bytedance.adsdk.tU;

import com.ironsource.b9;
import java.util.LinkedHashMap;
import java.util.Locale;
/* loaded from: classes.dex */
public class fzd<K, V> {
    private int ISU;
    private int KN;
    private int LbE;
    private int QlQ;
    private final LinkedHashMap<K, V> Ry;
    private int jC;
    private int tU;
    private int zJ;

    public fzd(int i10) {
        if (i10 > 0) {
            this.zJ = i10;
            this.Ry = new LinkedHashMap<>(0, 0.75f, true);
            return;
        }
        throw new IllegalArgumentException("maxSize <= 0");
    }

    private int zJ(K k10, V v10) {
        int tU = tU(k10, v10);
        if (tU >= 0) {
            return tU;
        }
        throw new IllegalStateException("Negative size: " + k10 + b9.i.f23662b + v10);
    }

    public final V Ry(K k10) {
        V put;
        if (k10 != null) {
            synchronized (this) {
                V v10 = this.Ry.get(k10);
                if (v10 != null) {
                    this.ISU++;
                    return v10;
                }
                this.jC++;
                V tU = tU(k10);
                if (tU == null) {
                    return null;
                }
                synchronized (this) {
                    this.QlQ++;
                    put = this.Ry.put(k10, tU);
                    if (put != null) {
                        this.Ry.put(k10, put);
                    } else {
                        this.tU += zJ(k10, tU);
                    }
                }
                if (put != null) {
                    return put;
                }
                Ry(this.zJ);
                return tU;
            }
        }
        throw new NullPointerException("key == null");
    }

    protected int tU(K k10, V v10) {
        return 1;
    }

    public final synchronized String toString() {
        int i10;
        int i11 = this.ISU;
        int i12 = this.jC + i11;
        if (i12 != 0) {
            i10 = (i11 * 100) / i12;
        } else {
            i10 = 0;
        }
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.zJ), Integer.valueOf(this.ISU), Integer.valueOf(this.jC), Integer.valueOf(i10));
    }

    protected V tU(K k10) {
        return null;
    }

    public final V Ry(K k10, V v10) {
        V put;
        if (k10 != null && v10 != null) {
            synchronized (this) {
                this.LbE++;
                this.tU += zJ(k10, v10);
                put = this.Ry.put(k10, v10);
                if (put != null) {
                    this.tU -= zJ(k10, put);
                }
            }
            Ry(this.zJ);
            return put;
        }
        throw new NullPointerException("key == null || value == null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
        throw new java.lang.IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Ry(int r4) {
        /*
            r3 = this;
        L0:
            monitor-enter(r3)
            int r0 = r3.tU     // Catch: java.lang.Throwable -> L6d
            if (r0 < 0) goto L4e
            java.util.LinkedHashMap<K, V> r0 = r3.Ry     // Catch: java.lang.Throwable -> L6d
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L11
            int r0 = r3.tU     // Catch: java.lang.Throwable -> L6d
            if (r0 != 0) goto L4e
        L11:
            int r0 = r3.tU     // Catch: java.lang.Throwable -> L6d
            if (r0 <= r4) goto L4c
            java.util.LinkedHashMap<K, V> r0 = r3.Ry     // Catch: java.lang.Throwable -> L6d
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L1e
            goto L4c
        L1e:
            java.util.LinkedHashMap<K, V> r0 = r3.Ry     // Catch: java.lang.Throwable -> L6d
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L6d
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L6d
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L6d
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L6d
            java.util.LinkedHashMap<K, V> r2 = r3.Ry     // Catch: java.lang.Throwable -> L6d
            r2.remove(r1)     // Catch: java.lang.Throwable -> L6d
            int r2 = r3.tU     // Catch: java.lang.Throwable -> L6d
            int r0 = r3.zJ(r1, r0)     // Catch: java.lang.Throwable -> L6d
            int r2 = r2 - r0
            r3.tU = r2     // Catch: java.lang.Throwable -> L6d
            int r0 = r3.KN     // Catch: java.lang.Throwable -> L6d
            int r0 = r0 + 1
            r3.KN = r0     // Catch: java.lang.Throwable -> L6d
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L6d
            goto L0
        L4c:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L6d
            return
        L4e:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L6d
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L6d
            r0.<init>()     // Catch: java.lang.Throwable -> L6d
            java.lang.Class r1 = r3.getClass()     // Catch: java.lang.Throwable -> L6d
            java.lang.String r1 = r1.getName()     // Catch: java.lang.Throwable -> L6d
            r0.append(r1)     // Catch: java.lang.Throwable -> L6d
            java.lang.String r1 = ".sizeOf() is reporting inconsistent results!"
            r0.append(r1)     // Catch: java.lang.Throwable -> L6d
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L6d
            r4.<init>(r0)     // Catch: java.lang.Throwable -> L6d
            throw r4     // Catch: java.lang.Throwable -> L6d
        L6d:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.tU.fzd.Ry(int):void");
    }
}
