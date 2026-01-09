package com.google.android.material.sidesheet;

import android.view.View;
import android.view.ViewGroup;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RightSheetDelegate.java */
/* loaded from: classes3.dex */
public final class a extends c {

    /* renamed from: a  reason: collision with root package name */
    final SideSheetBehavior<? extends View> f17680a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public a(SideSheetBehavior<? extends View> sideSheetBehavior) {
        this.f17680a = sideSheetBehavior;
    }

    private boolean j(View view) {
        if (view.getLeft() > (e() - d()) / 2) {
            return true;
        }
        return false;
    }

    private boolean k(float f10, float f11) {
        if (d.a(f10, f11) && f11 > this.f17680a.B()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.sidesheet.c
    public int a(ViewGroup.MarginLayoutParams marginLayoutParams) {
        return marginLayoutParams.rightMargin;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.sidesheet.c
    public float b(int i10) {
        float e10 = e();
        return (e10 - i10) / (e10 - d());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.sidesheet.c
    public int c(View view, float f10, float f11) {
        if (f10 < 0.0f) {
            return 3;
        }
        if (l(view, f10)) {
            if (!k(f10, f11) && !j(view)) {
                return 3;
            }
        } else if (f10 == 0.0f || !d.a(f10, f11)) {
            int left = view.getLeft();
            if (Math.abs(left - d()) < Math.abs(left - e())) {
                return 3;
            }
        }
        return 5;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.sidesheet.c
    public int d() {
        return Math.max(0, (e() - this.f17680a.s()) - this.f17680a.y());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.sidesheet.c
    public int e() {
        return this.f17680a.A();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.sidesheet.c
    public <V extends View> int f(V v10) {
        return v10.getLeft() - this.f17680a.y();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.sidesheet.c
    public int g() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.sidesheet.c
    public boolean h(View view, int i10, boolean z10) {
        int z11 = this.f17680a.z(i10);
        b1.c C = this.f17680a.C();
        if (C != null && (!z10 ? C.Q(view, z11, view.getTop()) : C.O(z11, view.getTop()))) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.sidesheet.c
    public void i(ViewGroup.MarginLayoutParams marginLayoutParams, int i10, int i11) {
        int A = this.f17680a.A();
        if (i10 <= A) {
            marginLayoutParams.rightMargin = A - i10;
        }
    }

    boolean l(View view, float f10) {
        if (Math.abs(view.getRight() + (f10 * this.f17680a.w())) > this.f17680a.x()) {
            return true;
        }
        return false;
    }
}
