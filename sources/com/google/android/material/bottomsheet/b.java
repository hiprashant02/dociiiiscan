package com.google.android.material.bottomsheet;

import android.view.View;
import androidx.core.view.f3;
import androidx.core.view.t3;
import java.util.Iterator;
import java.util.List;
/* compiled from: InsetsAnimationCallback.java */
/* loaded from: classes3.dex */
class b extends f3.b {

    /* renamed from: c  reason: collision with root package name */
    private final View f16904c;

    /* renamed from: d  reason: collision with root package name */
    private int f16905d;

    /* renamed from: e  reason: collision with root package name */
    private int f16906e;

    /* renamed from: f  reason: collision with root package name */
    private final int[] f16907f;

    public b(View view) {
        super(0);
        this.f16907f = new int[2];
        this.f16904c = view;
    }

    @Override // androidx.core.view.f3.b
    public void b(f3 f3Var) {
        this.f16904c.setTranslationY(0.0f);
    }

    @Override // androidx.core.view.f3.b
    public void c(f3 f3Var) {
        this.f16904c.getLocationOnScreen(this.f16907f);
        this.f16905d = this.f16907f[1];
    }

    @Override // androidx.core.view.f3.b
    public t3 d(t3 t3Var, List<f3> list) {
        Iterator<f3> it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            f3 next = it2.next();
            if ((next.c() & t3.m.b()) != 0) {
                this.f16904c.setTranslationY(ta.a.c(this.f16906e, 0, next.b()));
                break;
            }
        }
        return t3Var;
    }

    @Override // androidx.core.view.f3.b
    public f3.a e(f3 f3Var, f3.a aVar) {
        this.f16904c.getLocationOnScreen(this.f16907f);
        int i10 = this.f16905d - this.f16907f[1];
        this.f16906e = i10;
        this.f16904c.setTranslationY(i10);
        return aVar;
    }
}
