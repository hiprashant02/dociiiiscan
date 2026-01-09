package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.List;
/* compiled from: SurfaceCombination.java */
/* loaded from: classes.dex */
public final class g2 {

    /* renamed from: a  reason: collision with root package name */
    private final List<SurfaceConfig> f2955a = new ArrayList();

    private static void b(List<int[]> list, int i10, int[] iArr, int i11) {
        boolean z10;
        if (i11 >= iArr.length) {
            list.add((int[]) iArr.clone());
            return;
        }
        for (int i12 = 0; i12 < i10; i12++) {
            int i13 = 0;
            while (true) {
                if (i13 < i11) {
                    if (i12 == iArr[i13]) {
                        z10 = true;
                        break;
                    }
                    i13++;
                } else {
                    z10 = false;
                    break;
                }
            }
            if (!z10) {
                iArr[i11] = i12;
                b(list, i10, iArr, i11 + 1);
            }
        }
    }

    private List<int[]> c(int i10) {
        ArrayList arrayList = new ArrayList();
        b(arrayList, i10, new int[i10], 0);
        return arrayList;
    }

    public boolean a(SurfaceConfig surfaceConfig) {
        return this.f2955a.add(surfaceConfig);
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0074, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<androidx.camera.core.impl.SurfaceConfig> d(java.util.List<androidx.camera.core.impl.SurfaceConfig> r10) {
        /*
            r9 = this;
            boolean r0 = r10.isEmpty()
            if (r0 == 0) goto Lc
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            return r10
        Lc:
            int r0 = r10.size()
            java.util.List<androidx.camera.core.impl.SurfaceConfig> r1 = r9.f2955a
            int r1 = r1.size()
            r2 = 0
            if (r0 == r1) goto L1a
            return r2
        L1a:
            java.util.List<androidx.camera.core.impl.SurfaceConfig> r0 = r9.f2955a
            int r0 = r0.size()
            java.util.List r0 = r9.c(r0)
            int r1 = r10.size()
            androidx.camera.core.impl.SurfaceConfig[] r1 = new androidx.camera.core.impl.SurfaceConfig[r1]
            java.util.Iterator r0 = r0.iterator()
        L2e:
            boolean r3 = r0.hasNext()
            r4 = 0
            if (r3 == 0) goto L77
            java.lang.Object r3 = r0.next()
            int[] r3 = (int[]) r3
            r5 = 1
            r6 = r5
        L3d:
            java.util.List<androidx.camera.core.impl.SurfaceConfig> r7 = r9.f2955a
            int r7 = r7.size()
            if (r4 >= r7) goto L74
            r7 = r3[r4]
            int r8 = r10.size()
            if (r7 >= r8) goto L71
            java.util.List<androidx.camera.core.impl.SurfaceConfig> r7 = r9.f2955a
            java.lang.Object r7 = r7.get(r4)
            androidx.camera.core.impl.SurfaceConfig r7 = (androidx.camera.core.impl.SurfaceConfig) r7
            r8 = r3[r4]
            java.lang.Object r8 = r10.get(r8)
            androidx.camera.core.impl.SurfaceConfig r8 = (androidx.camera.core.impl.SurfaceConfig) r8
            boolean r7 = r7.g(r8)
            r6 = r6 & r7
            if (r6 != 0) goto L65
            goto L74
        L65:
            r7 = r3[r4]
            java.util.List<androidx.camera.core.impl.SurfaceConfig> r8 = r9.f2955a
            java.lang.Object r8 = r8.get(r4)
            androidx.camera.core.impl.SurfaceConfig r8 = (androidx.camera.core.impl.SurfaceConfig) r8
            r1[r7] = r8
        L71:
            int r4 = r4 + 1
            goto L3d
        L74:
            if (r6 == 0) goto L2e
            r4 = r5
        L77:
            if (r4 == 0) goto L7d
            java.util.List r2 = java.util.Arrays.asList(r1)
        L7d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.impl.g2.d(java.util.List):java.util.List");
    }
}
