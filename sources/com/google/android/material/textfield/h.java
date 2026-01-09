package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import kb.g;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CutoutDrawable.java */
/* loaded from: classes3.dex */
public class h extends kb.g {

    /* renamed from: z  reason: collision with root package name */
    b f17931z;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CutoutDrawable.java */
    /* loaded from: classes3.dex */
    public static class c extends h {
        c(b bVar) {
            super(bVar);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // kb.g
        public void r(Canvas canvas) {
            if (this.f17931z.f17932w.isEmpty()) {
                super.r(canvas);
                return;
            }
            canvas.save();
            if (Build.VERSION.SDK_INT >= 26) {
                canvas.clipOutRect(this.f17931z.f17932w);
            } else {
                canvas.clipRect(this.f17931z.f17932w, Region.Op.DIFFERENCE);
            }
            super.r(canvas);
            canvas.restore();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static h p0(b bVar) {
        return new c(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static h q0(kb.k kVar) {
        if (kVar == null) {
            kVar = new kb.k();
        }
        return p0(new b(kVar, new RectF()));
    }

    @Override // kb.g, android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f17931z = new b(this.f17931z);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean r0() {
        return !this.f17931z.f17932w.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void s0() {
        t0(0.0f, 0.0f, 0.0f, 0.0f);
    }

    void t0(float f10, float f11, float f12, float f13) {
        if (f10 != this.f17931z.f17932w.left || f11 != this.f17931z.f17932w.top || f12 != this.f17931z.f17932w.right || f13 != this.f17931z.f17932w.bottom) {
            this.f17931z.f17932w.set(f10, f11, f12, f13);
            invalidateSelf();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u0(RectF rectF) {
        t0(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: CutoutDrawable.java */
    /* loaded from: classes3.dex */
    public static final class b extends g.c {

        /* renamed from: w  reason: collision with root package name */
        private final RectF f17932w;

        @Override // kb.g.c, android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            h p02 = h.p0(this);
            p02.invalidateSelf();
            return p02;
        }

        private b(kb.k kVar, RectF rectF) {
            super(kVar, null);
            this.f17932w = rectF;
        }

        private b(b bVar) {
            super(bVar);
            this.f17932w = bVar.f17932w;
        }
    }

    private h(b bVar) {
        super(bVar);
        this.f17931z = bVar;
    }
}
