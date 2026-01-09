package androidx.camera.core;

import android.view.Display;
/* compiled from: DisplayOrientedMeteringPointFactory.java */
/* loaded from: classes.dex */
public final class a0 extends s1 {

    /* renamed from: b  reason: collision with root package name */
    private final float f2702b;

    /* renamed from: c  reason: collision with root package name */
    private final float f2703c;

    /* renamed from: d  reason: collision with root package name */
    private final Display f2704d;

    /* renamed from: e  reason: collision with root package name */
    private final s f2705e;

    public a0(Display display, s sVar, float f10, float f11) {
        this.f2702b = f10;
        this.f2703c = f11;
        this.f2704d = display;
        this.f2705e = sVar;
    }

    private int d(boolean z10) {
        try {
            int k10 = this.f2705e.k(this.f2704d.getRotation());
            if (z10) {
                return (360 - k10) % 360;
            }
            return k10;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0034  */
    @Override // androidx.camera.core.s1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    protected android.graphics.PointF a(float r9, float r10) {
        /*
            r8 = this;
            float r0 = r8.f2702b
            float r1 = r8.f2703c
            androidx.camera.core.s r2 = r8.f2705e
            int r2 = r2.d()
            if (r2 != 0) goto Le
            r2 = 1
            goto Lf
        Le:
            r2 = 0
        Lf:
            int r3 = r8.d(r2)
            r4 = 270(0x10e, float:3.78E-43)
            r5 = 90
            if (r3 == r5) goto L22
            if (r3 != r4) goto L1c
            goto L22
        L1c:
            r6 = r10
            r10 = r9
            r9 = r6
            r7 = r1
            r1 = r0
            r0 = r7
        L22:
            if (r3 == r5) goto L30
            r5 = 180(0xb4, float:2.52E-43)
            if (r3 == r5) goto L2e
            if (r3 == r4) goto L2b
            goto L32
        L2b:
            float r10 = r1 - r10
            goto L32
        L2e:
            float r10 = r1 - r10
        L30:
            float r9 = r0 - r9
        L32:
            if (r2 == 0) goto L36
            float r10 = r1 - r10
        L36:
            float r10 = r10 / r1
            float r9 = r9 / r0
            android.graphics.PointF r0 = new android.graphics.PointF
            r0.<init>(r10, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.camera.core.a0.a(float, float):android.graphics.PointF");
    }
}
