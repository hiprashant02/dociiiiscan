package com.google.firebase.firestore.core;
/* compiled from: TargetIdGenerator.java */
/* loaded from: classes2.dex */
public class l0 {

    /* renamed from: a  reason: collision with root package name */
    private int f18760a;

    /* renamed from: b  reason: collision with root package name */
    private int f18761b;

    l0(int i10, int i11) {
        boolean z10;
        if ((i10 & 1) == i10) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Generator ID %d contains more than %d reserved bits", Integer.valueOf(i10), 1);
        this.f18761b = i10;
        d(i11);
    }

    public static l0 a() {
        return new l0(1, 1);
    }

    public static l0 b(int i10) {
        l0 l0Var = new l0(0, i10);
        l0Var.c();
        return l0Var;
    }

    private void d(int i10) {
        boolean z10;
        if ((i10 & 1) == this.f18761b) {
            z10 = true;
        } else {
            z10 = false;
        }
        xc.b.d(z10, "Cannot supply target ID from different generator ID", new Object[0]);
        this.f18760a = i10;
    }

    public int c() {
        int i10 = this.f18760a;
        this.f18760a = i10 + 2;
        return i10;
    }
}
