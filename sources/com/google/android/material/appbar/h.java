package com.google.android.material.appbar;

import android.view.View;
import androidx.core.view.g1;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ViewOffsetHelper.java */
/* loaded from: classes3.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private final View f16750a;

    /* renamed from: b  reason: collision with root package name */
    private int f16751b;

    /* renamed from: c  reason: collision with root package name */
    private int f16752c;

    /* renamed from: d  reason: collision with root package name */
    private int f16753d;

    /* renamed from: e  reason: collision with root package name */
    private int f16754e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f16755f = true;

    /* renamed from: g  reason: collision with root package name */
    private boolean f16756g = true;

    public h(View view) {
        this.f16750a = view;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        View view = this.f16750a;
        g1.a0(view, this.f16753d - (view.getTop() - this.f16751b));
        View view2 = this.f16750a;
        g1.Z(view2, this.f16754e - (view2.getLeft() - this.f16752c));
    }

    public int b() {
        return this.f16754e;
    }

    public int c() {
        return this.f16753d;
    }

    public boolean d() {
        return this.f16756g;
    }

    public boolean e() {
        return this.f16755f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void f() {
        this.f16751b = this.f16750a.getTop();
        this.f16752c = this.f16750a.getLeft();
    }

    public void g(boolean z10) {
        this.f16756g = z10;
    }

    public boolean h(int i10) {
        if (this.f16756g && this.f16754e != i10) {
            this.f16754e = i10;
            a();
            return true;
        }
        return false;
    }

    public boolean i(int i10) {
        if (this.f16755f && this.f16753d != i10) {
            this.f16753d = i10;
            a();
            return true;
        }
        return false;
    }

    public void j(boolean z10) {
        this.f16755f = z10;
    }
}
