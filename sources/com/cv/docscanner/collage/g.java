package com.cv.docscanner.collage;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import com.cv.docscanner.collage.h;
/* compiled from: MultiTouchListener.java */
/* loaded from: classes2.dex */
public class g implements View.OnTouchListener {

    /* renamed from: l  reason: collision with root package name */
    public static float f11898l = 0.3f;

    /* renamed from: m  reason: collision with root package name */
    public static float f11899m = 4.0f;

    /* renamed from: f  reason: collision with root package name */
    private float f11905f;

    /* renamed from: g  reason: collision with root package name */
    private float f11906g;

    /* renamed from: i  reason: collision with root package name */
    View f11908i;

    /* renamed from: a  reason: collision with root package name */
    public boolean f11900a = true;

    /* renamed from: b  reason: collision with root package name */
    public boolean f11901b = true;

    /* renamed from: c  reason: collision with root package name */
    public boolean f11902c = true;

    /* renamed from: d  reason: collision with root package name */
    boolean f11903d = false;

    /* renamed from: e  reason: collision with root package name */
    private int f11904e = -1;

    /* renamed from: j  reason: collision with root package name */
    Rect f11909j = new Rect();

    /* renamed from: k  reason: collision with root package name */
    Rect f11910k = new Rect();

    /* renamed from: h  reason: collision with root package name */
    private h f11907h = new h(new a());

    /* compiled from: MultiTouchListener.java */
    /* loaded from: classes2.dex */
    public static class a extends h.b {

        /* renamed from: a  reason: collision with root package name */
        private float f11911a;

        /* renamed from: b  reason: collision with root package name */
        private float f11912b;

        /* renamed from: c  reason: collision with root package name */
        private j f11913c = new j();

        @Override // com.cv.docscanner.collage.h.a
        public boolean a(View view, h hVar) {
            b bVar = new b();
            bVar.f11916c = hVar.g();
            bVar.f11917d = j.a(this.f11913c, hVar.c());
            bVar.f11914a = hVar.d() - this.f11911a;
            float e10 = hVar.e();
            float f10 = this.f11912b;
            bVar.f11915b = e10 - f10;
            bVar.f11918e = this.f11911a;
            bVar.f11919f = f10;
            bVar.f11920g = g.f11898l;
            bVar.f11921h = g.f11899m;
            g.e(view, bVar);
            return false;
        }

        @Override // com.cv.docscanner.collage.h.a
        public boolean c(View view, h hVar) {
            this.f11911a = hVar.d();
            this.f11912b = hVar.e();
            this.f11913c.set(hVar.c());
            return true;
        }
    }

    /* compiled from: MultiTouchListener.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public float f11914a;

        /* renamed from: b  reason: collision with root package name */
        public float f11915b;

        /* renamed from: c  reason: collision with root package name */
        public float f11916c;

        /* renamed from: d  reason: collision with root package name */
        public float f11917d;

        /* renamed from: e  reason: collision with root package name */
        public float f11918e;

        /* renamed from: f  reason: collision with root package name */
        public float f11919f;

        /* renamed from: g  reason: collision with root package name */
        public float f11920g;

        /* renamed from: h  reason: collision with root package name */
        public float f11921h;
    }

    public g(View view) {
        this.f11908i = view;
    }

    public static float a(float f10) {
        if (f10 > 180.0f) {
            return f10 - 360.0f;
        }
        if (f10 < -180.0f) {
            return f10 + 360.0f;
        }
        return f10;
    }

    private static void b(View view, float f10, float f11) {
        float[] fArr = {f10, f11};
        view.getMatrix().mapVectors(fArr);
        view.setTranslationX(view.getTranslationX() + fArr[0]);
        view.setTranslationY(view.getTranslationY() + fArr[1]);
    }

    private static void c(View view, float f10, float f11) {
        if (view.getPivotX() == f10 && view.getPivotY() == f11) {
            return;
        }
        float[] fArr = {0.0f, 0.0f};
        view.getMatrix().mapPoints(fArr);
        view.setPivotX(f10);
        view.setPivotY(f11);
        float[] fArr2 = {0.0f, 0.0f};
        view.getMatrix().mapPoints(fArr2);
        float f12 = fArr2[0] - fArr[0];
        float f13 = fArr2[1] - fArr[1];
        view.setTranslationX(view.getTranslationX() - f12);
        view.setTranslationY(view.getTranslationY() - f13);
    }

    public static float d(float f10, float f11, float f12, float f13) {
        return ((float) Math.sqrt((f10 * f10) + (f11 * f11))) / ((float) Math.sqrt((f12 * f12) + (f13 * f13)));
    }

    public static void e(View view, b bVar) {
        c(view, bVar.f11918e, bVar.f11919f);
        b(view, bVar.f11914a, bVar.f11915b);
        float max = Math.max(bVar.f11920g, Math.min(bVar.f11921h, view.getScaleX() * bVar.f11916c));
        view.setScaleX(max);
        view.setScaleY(max);
        view.setRotation(a(view.getRotation() + bVar.f11917d));
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int findPointerIndex;
        x4.a aVar = (x4.a) view;
        int i10 = 0;
        if (aVar.f54626b.d(motionEvent)) {
            return false;
        }
        if (!aVar.d()) {
            aVar.f54626b.j();
            aVar.setEditMode(true);
        }
        aVar.f54626b.invalidate();
        this.f11907h.i(view, motionEvent);
        int action = motionEvent.getAction();
        int actionMasked = motionEvent.getActionMasked() & action;
        if (actionMasked != 0) {
            if (actionMasked == 2 && (findPointerIndex = motionEvent.findPointerIndex(this.f11904e)) != -1) {
                float x10 = motionEvent.getX(findPointerIndex);
                float y10 = motionEvent.getY(findPointerIndex);
                if (!this.f11907h.h()) {
                    b(view, x10 - this.f11905f, y10 - this.f11906g);
                }
            }
        } else {
            this.f11905f = motionEvent.getX();
            this.f11906g = motionEvent.getY();
            this.f11904e = motionEvent.getPointerId(0);
        }
        int actionMasked2 = motionEvent.getActionMasked() & action;
        if (actionMasked2 != 0) {
            if (actionMasked2 != 1 && actionMasked2 != 3) {
                if (actionMasked2 == 6) {
                    int i11 = (65280 & action) >> 8;
                    if (motionEvent.getPointerId(i11) == this.f11904e) {
                        if (i11 == 0) {
                            i10 = 1;
                        }
                        this.f11905f = motionEvent.getX(i10);
                        this.f11906g = motionEvent.getY(i10);
                        this.f11904e = motionEvent.getPointerId(i10);
                    }
                }
            } else {
                this.f11903d = false;
                this.f11904e = -1;
            }
        } else {
            this.f11905f = motionEvent.getX();
            this.f11906g = motionEvent.getY();
            this.f11904e = motionEvent.getPointerId(0);
        }
        return true;
    }
}
