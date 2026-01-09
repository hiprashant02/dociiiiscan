package com.google.zxing.pdf417.decoder;

import java.util.Formatter;
/* compiled from: DetectionResult.java */
/* loaded from: classes2.dex */
final class e {

    /* renamed from: a  reason: collision with root package name */
    private final a f20495a;

    /* renamed from: b  reason: collision with root package name */
    private final f[] f20496b;

    /* renamed from: c  reason: collision with root package name */
    private c f20497c;

    /* renamed from: d  reason: collision with root package name */
    private final int f20498d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(a aVar, c cVar) {
        this.f20495a = aVar;
        int a10 = aVar.a();
        this.f20498d = a10;
        this.f20497c = cVar;
        this.f20496b = new f[a10 + 2];
    }

    private void a(f fVar) {
        if (fVar != null) {
            ((g) fVar).g(this.f20495a);
        }
    }

    private static boolean b(d dVar, d dVar2) {
        if (dVar2 == null || !dVar2.g() || dVar2.a() != dVar.a()) {
            return false;
        }
        dVar.i(dVar2.c());
        return true;
    }

    private static int c(int i10, int i11, d dVar) {
        if (dVar == null) {
            return i11;
        }
        if (!dVar.g()) {
            if (dVar.h(i10)) {
                dVar.i(i10);
                return 0;
            }
            return i11 + 1;
        }
        return i11;
    }

    private int d() {
        int f10 = f();
        if (f10 == 0) {
            return 0;
        }
        for (int i10 = 1; i10 < this.f20498d + 1; i10++) {
            d[] d10 = this.f20496b[i10].d();
            for (int i11 = 0; i11 < d10.length; i11++) {
                d dVar = d10[i11];
                if (dVar != null && !dVar.g()) {
                    e(i10, i11, d10);
                }
            }
        }
        return f10;
    }

    private void e(int i10, int i11, d[] dVarArr) {
        d[] dVarArr2;
        d dVar = dVarArr[i11];
        d[] d10 = this.f20496b[i10 - 1].d();
        f fVar = this.f20496b[i10 + 1];
        if (fVar != null) {
            dVarArr2 = fVar.d();
        } else {
            dVarArr2 = d10;
        }
        d[] dVarArr3 = new d[14];
        dVarArr3[2] = d10[i11];
        dVarArr3[3] = dVarArr2[i11];
        if (i11 > 0) {
            int i12 = i11 - 1;
            dVarArr3[0] = dVarArr[i12];
            dVarArr3[4] = d10[i12];
            dVarArr3[5] = dVarArr2[i12];
        }
        if (i11 > 1) {
            int i13 = i11 - 2;
            dVarArr3[8] = dVarArr[i13];
            dVarArr3[10] = d10[i13];
            dVarArr3[11] = dVarArr2[i13];
        }
        if (i11 < dVarArr.length - 1) {
            int i14 = i11 + 1;
            dVarArr3[1] = dVarArr[i14];
            dVarArr3[6] = d10[i14];
            dVarArr3[7] = dVarArr2[i14];
        }
        if (i11 < dVarArr.length - 2) {
            int i15 = i11 + 2;
            dVarArr3[9] = dVarArr[i15];
            dVarArr3[12] = d10[i15];
            dVarArr3[13] = dVarArr2[i15];
        }
        for (int i16 = 0; i16 < 14 && !b(dVar, dVarArr3[i16]); i16++) {
        }
    }

    private int f() {
        g();
        return h() + i();
    }

    private void g() {
        f[] fVarArr = this.f20496b;
        f fVar = fVarArr[0];
        if (fVar != null && fVarArr[this.f20498d + 1] != null) {
            d[] d10 = fVar.d();
            d[] d11 = this.f20496b[this.f20498d + 1].d();
            for (int i10 = 0; i10 < d10.length; i10++) {
                d dVar = d10[i10];
                if (dVar != null && d11[i10] != null && dVar.c() == d11[i10].c()) {
                    for (int i11 = 1; i11 <= this.f20498d; i11++) {
                        d dVar2 = this.f20496b[i11].d()[i10];
                        if (dVar2 != null) {
                            dVar2.i(d10[i10].c());
                            if (!dVar2.g()) {
                                this.f20496b[i11].d()[i10] = null;
                            }
                        }
                    }
                }
            }
        }
    }

    private int h() {
        f fVar = this.f20496b[0];
        if (fVar == null) {
            return 0;
        }
        d[] d10 = fVar.d();
        int i10 = 0;
        for (int i11 = 0; i11 < d10.length; i11++) {
            d dVar = d10[i11];
            if (dVar != null) {
                int c10 = dVar.c();
                int i12 = 0;
                for (int i13 = 1; i13 < this.f20498d + 1 && i12 < 2; i13++) {
                    d dVar2 = this.f20496b[i13].d()[i11];
                    if (dVar2 != null) {
                        i12 = c(c10, i12, dVar2);
                        if (!dVar2.g()) {
                            i10++;
                        }
                    }
                }
            }
        }
        return i10;
    }

    private int i() {
        f[] fVarArr = this.f20496b;
        int i10 = this.f20498d;
        if (fVarArr[i10 + 1] == null) {
            return 0;
        }
        d[] d10 = fVarArr[i10 + 1].d();
        int i11 = 0;
        for (int i12 = 0; i12 < d10.length; i12++) {
            d dVar = d10[i12];
            if (dVar != null) {
                int c10 = dVar.c();
                int i13 = 0;
                for (int i14 = this.f20498d + 1; i14 > 0 && i13 < 2; i14--) {
                    d dVar2 = this.f20496b[i14].d()[i12];
                    if (dVar2 != null) {
                        i13 = c(c10, i13, dVar2);
                        if (!dVar2.g()) {
                            i11++;
                        }
                    }
                }
            }
        }
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int j() {
        return this.f20498d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int k() {
        return this.f20495a.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int l() {
        return this.f20495a.c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c m() {
        return this.f20497c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f n(int i10) {
        return this.f20496b[i10];
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f[] o() {
        a(this.f20496b[0]);
        a(this.f20496b[this.f20498d + 1]);
        int i10 = 928;
        while (true) {
            int d10 = d();
            if (d10 <= 0 || d10 >= i10) {
                break;
            }
            i10 = d10;
        }
        return this.f20496b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void p(c cVar) {
        this.f20497c = cVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void q(int i10, f fVar) {
        this.f20496b[i10] = fVar;
    }

    public String toString() {
        f[] fVarArr = this.f20496b;
        f fVar = fVarArr[0];
        if (fVar == null) {
            fVar = fVarArr[this.f20498d + 1];
        }
        Formatter formatter = new Formatter();
        for (int i10 = 0; i10 < fVar.d().length; i10++) {
            try {
                formatter.format("CW %3d:", Integer.valueOf(i10));
                for (int i11 = 0; i11 < this.f20498d + 2; i11++) {
                    f fVar2 = this.f20496b[i11];
                    if (fVar2 == null) {
                        formatter.format("    |   ", new Object[0]);
                    } else {
                        d dVar = fVar2.d()[i10];
                        if (dVar == null) {
                            formatter.format("    |   ", new Object[0]);
                        } else {
                            formatter.format(" %3d|%3d", Integer.valueOf(dVar.c()), Integer.valueOf(dVar.e()));
                        }
                    }
                }
                formatter.format("%n", new Object[0]);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    try {
                        formatter.close();
                    } catch (Throwable th4) {
                        th2.addSuppressed(th4);
                    }
                    throw th3;
                }
            }
        }
        String formatter2 = formatter.toString();
        formatter.close();
        return formatter2;
    }
}
