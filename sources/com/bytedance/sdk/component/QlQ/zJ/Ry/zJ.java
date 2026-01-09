package com.bytedance.sdk.component.QlQ.zJ.Ry;

import com.ironsource.b9;
import java.lang.ref.SoftReference;
import java.util.LinkedHashMap;
/* loaded from: classes.dex */
public class zJ<K, V> {
    private int ISU;
    private int KN;
    private int LbE;
    private int QlQ;
    private final LinkedHashMap<K, SoftReference<V>> Ry;
    private int jC;
    private int tU;
    private int zJ;

    public zJ(int i10) {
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
        V v10;
        if (k10 != null) {
            synchronized (this) {
                SoftReference<V> softReference = this.Ry.get(k10);
                if (softReference != null) {
                    v10 = softReference.get();
                    if (v10 != null) {
                        this.ISU++;
                        return v10;
                    }
                    this.Ry.remove(k10);
                } else {
                    v10 = null;
                }
                this.jC++;
                V tU = tU(k10);
                if (tU == null) {
                    return null;
                }
                synchronized (this) {
                    this.QlQ++;
                    SoftReference<V> put = this.Ry.put(k10, new SoftReference<>(tU));
                    if (put != null) {
                        v10 = put.get();
                    }
                    if (v10 != null) {
                        this.Ry.put(k10, put);
                    } else {
                        this.tU += zJ(k10, tU);
                    }
                }
                if (v10 != null) {
                    return v10;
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
        return String.format("LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.zJ), Integer.valueOf(this.ISU), Integer.valueOf(this.jC), Integer.valueOf(i10));
    }

    protected V tU(K k10) {
        return null;
    }

    public final V Ry(K k10, V v10) {
        V v11;
        if (k10 != null && v10 != null) {
            synchronized (this) {
                this.LbE++;
                this.tU += zJ(k10, v10);
                SoftReference<V> put = this.Ry.put(k10, new SoftReference<>(v10));
                if (put != null) {
                    v11 = put.get();
                    if (v11 != null) {
                        this.tU -= zJ(k10, v11);
                    }
                } else {
                    v11 = null;
                }
            }
            Ry(this.zJ);
            return v11;
        }
        throw new NullPointerException("key == null || value == null");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
        android.util.Log.e("LruCache", "oom maybe occured, clear cache. size= " + r3.tU + ", maxSize: " + r4);
        r3.tU = 0;
        r3.Ry.clear();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0078, code lost:
        return;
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
            int r0 = r3.tU     // Catch: java.lang.Throwable -> L79
            if (r0 < 0) goto L52
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r0 = r3.Ry     // Catch: java.lang.Throwable -> L79
            boolean r0 = r0.isEmpty()     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L12
            int r0 = r3.tU     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L12
            goto L52
        L12:
            int r0 = r3.tU     // Catch: java.lang.Throwable -> L79
            if (r0 > r4) goto L18
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L79
            return
        L18:
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r0 = r3.Ry     // Catch: java.lang.Throwable -> L79
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L79
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L79
            java.lang.Object r0 = r0.next()     // Catch: java.lang.Throwable -> L79
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> L79
            if (r0 != 0) goto L2c
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L79
            return
        L2c:
            java.lang.Object r1 = r0.getKey()     // Catch: java.lang.Throwable -> L79
            java.lang.Object r0 = r0.getValue()     // Catch: java.lang.Throwable -> L79
            java.lang.ref.SoftReference r0 = (java.lang.ref.SoftReference) r0     // Catch: java.lang.Throwable -> L79
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r2 = r3.Ry     // Catch: java.lang.Throwable -> L79
            r2.remove(r1)     // Catch: java.lang.Throwable -> L79
            if (r0 == 0) goto L4a
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L79
            int r2 = r3.tU     // Catch: java.lang.Throwable -> L79
            int r0 = r3.zJ(r1, r0)     // Catch: java.lang.Throwable -> L79
            int r2 = r2 - r0
            r3.tU = r2     // Catch: java.lang.Throwable -> L79
        L4a:
            int r0 = r3.KN     // Catch: java.lang.Throwable -> L79
            int r0 = r0 + 1
            r3.KN = r0     // Catch: java.lang.Throwable -> L79
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L79
            goto L0
        L52:
            java.lang.String r0 = "LruCache"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L79
            java.lang.String r2 = "oom maybe occured, clear cache. size= "
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L79
            int r2 = r3.tU     // Catch: java.lang.Throwable -> L79
            r1.append(r2)     // Catch: java.lang.Throwable -> L79
            java.lang.String r2 = ", maxSize: "
            r1.append(r2)     // Catch: java.lang.Throwable -> L79
            r1.append(r4)     // Catch: java.lang.Throwable -> L79
            java.lang.String r4 = r1.toString()     // Catch: java.lang.Throwable -> L79
            android.util.Log.e(r0, r4)     // Catch: java.lang.Throwable -> L79
            r4 = 0
            r3.tU = r4     // Catch: java.lang.Throwable -> L79
            java.util.LinkedHashMap<K, java.lang.ref.SoftReference<V>> r4 = r3.Ry     // Catch: java.lang.Throwable -> L79
            r4.clear()     // Catch: java.lang.Throwable -> L79
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L79
            return
        L79:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.QlQ.zJ.Ry.zJ.Ry(int):void");
    }
}
