package com.google.zxing.pdf417.decoder;

import com.google.zxing.NotFoundException;
import com.google.zxing.j;
/* compiled from: BoundingBox.java */
/* loaded from: classes2.dex */
final class c {

    /* renamed from: a  reason: collision with root package name */
    private final he.b f20481a;

    /* renamed from: b  reason: collision with root package name */
    private final j f20482b;

    /* renamed from: c  reason: collision with root package name */
    private final j f20483c;

    /* renamed from: d  reason: collision with root package name */
    private final j f20484d;

    /* renamed from: e  reason: collision with root package name */
    private final j f20485e;

    /* renamed from: f  reason: collision with root package name */
    private final int f20486f;

    /* renamed from: g  reason: collision with root package name */
    private final int f20487g;

    /* renamed from: h  reason: collision with root package name */
    private final int f20488h;

    /* renamed from: i  reason: collision with root package name */
    private final int f20489i;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(he.b bVar, j jVar, j jVar2, j jVar3, j jVar4) {
        boolean z10 = false;
        boolean z11 = jVar == null || jVar2 == null;
        z10 = (jVar3 == null || jVar4 == null) ? true : z10;
        if (z11 && z10) {
            throw NotFoundException.a();
        }
        if (z11) {
            jVar = new j(0.0f, jVar3.d());
            jVar2 = new j(0.0f, jVar4.d());
        } else if (z10) {
            jVar3 = new j(bVar.l() - 1, jVar.d());
            jVar4 = new j(bVar.l() - 1, jVar2.d());
        }
        this.f20481a = bVar;
        this.f20482b = jVar;
        this.f20483c = jVar2;
        this.f20484d = jVar3;
        this.f20485e = jVar4;
        this.f20486f = (int) Math.min(jVar.c(), jVar2.c());
        this.f20487g = (int) Math.max(jVar3.c(), jVar4.c());
        this.f20488h = (int) Math.min(jVar.d(), jVar3.d());
        this.f20489i = (int) Math.max(jVar2.d(), jVar4.d());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static c j(c cVar, c cVar2) {
        if (cVar == null) {
            return cVar2;
        }
        if (cVar2 == null) {
            return cVar;
        }
        return new c(cVar.f20481a, cVar.f20482b, cVar.f20483c, cVar2.f20484d, cVar2.f20485e);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.zxing.pdf417.decoder.c a(int r13, int r14, boolean r15) {
        /*
            r12 = this;
            com.google.zxing.j r0 = r12.f20482b
            com.google.zxing.j r1 = r12.f20483c
            com.google.zxing.j r2 = r12.f20484d
            com.google.zxing.j r3 = r12.f20485e
            if (r13 <= 0) goto L29
            if (r15 == 0) goto Le
            r4 = r0
            goto Lf
        Le:
            r4 = r2
        Lf:
            float r5 = r4.d()
            int r5 = (int) r5
            int r5 = r5 - r13
            if (r5 >= 0) goto L18
            r5 = 0
        L18:
            com.google.zxing.j r13 = new com.google.zxing.j
            float r4 = r4.c()
            float r5 = (float) r5
            r13.<init>(r4, r5)
            if (r15 == 0) goto L26
            r8 = r13
            goto L2a
        L26:
            r10 = r13
            r8 = r0
            goto L2b
        L29:
            r8 = r0
        L2a:
            r10 = r2
        L2b:
            if (r14 <= 0) goto L5b
            if (r15 == 0) goto L32
            com.google.zxing.j r13 = r12.f20483c
            goto L34
        L32:
            com.google.zxing.j r13 = r12.f20485e
        L34:
            float r0 = r13.d()
            int r0 = (int) r0
            int r0 = r0 + r14
            he.b r14 = r12.f20481a
            int r14 = r14.i()
            if (r0 < r14) goto L4a
            he.b r14 = r12.f20481a
            int r14 = r14.i()
            int r0 = r14 + (-1)
        L4a:
            com.google.zxing.j r14 = new com.google.zxing.j
            float r13 = r13.c()
            float r0 = (float) r0
            r14.<init>(r13, r0)
            if (r15 == 0) goto L58
            r9 = r14
            goto L5c
        L58:
            r11 = r14
            r9 = r1
            goto L5d
        L5b:
            r9 = r1
        L5c:
            r11 = r3
        L5d:
            com.google.zxing.pdf417.decoder.c r13 = new com.google.zxing.pdf417.decoder.c
            he.b r7 = r12.f20481a
            r6 = r13
            r6.<init>(r7, r8, r9, r10, r11)
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.pdf417.decoder.c.a(int, int, boolean):com.google.zxing.pdf417.decoder.c");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public j b() {
        return this.f20483c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public j c() {
        return this.f20485e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d() {
        return this.f20487g;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int e() {
        return this.f20489i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.f20486f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int g() {
        return this.f20488h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public j h() {
        return this.f20482b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public j i() {
        return this.f20484d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(c cVar) {
        this.f20481a = cVar.f20481a;
        this.f20482b = cVar.h();
        this.f20483c = cVar.b();
        this.f20484d = cVar.i();
        this.f20485e = cVar.c();
        this.f20486f = cVar.f();
        this.f20487g = cVar.d();
        this.f20488h = cVar.g();
        this.f20489i = cVar.e();
    }
}
