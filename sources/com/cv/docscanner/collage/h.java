package com.cv.docscanner.collage;

import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
/* compiled from: ScaleGestureDetector.java */
/* loaded from: classes2.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private final a f11922a;

    /* renamed from: b  reason: collision with root package name */
    private boolean f11923b;

    /* renamed from: c  reason: collision with root package name */
    private MotionEvent f11924c;

    /* renamed from: d  reason: collision with root package name */
    private MotionEvent f11925d;

    /* renamed from: e  reason: collision with root package name */
    private j f11926e = new j();

    /* renamed from: f  reason: collision with root package name */
    private float f11927f;

    /* renamed from: g  reason: collision with root package name */
    private float f11928g;

    /* renamed from: h  reason: collision with root package name */
    private float f11929h;

    /* renamed from: i  reason: collision with root package name */
    private float f11930i;

    /* renamed from: j  reason: collision with root package name */
    private float f11931j;

    /* renamed from: k  reason: collision with root package name */
    private float f11932k;

    /* renamed from: l  reason: collision with root package name */
    private float f11933l;

    /* renamed from: m  reason: collision with root package name */
    private float f11934m;

    /* renamed from: n  reason: collision with root package name */
    private float f11935n;

    /* renamed from: o  reason: collision with root package name */
    private float f11936o;

    /* renamed from: p  reason: collision with root package name */
    private float f11937p;

    /* renamed from: q  reason: collision with root package name */
    private long f11938q;

    /* renamed from: r  reason: collision with root package name */
    private boolean f11939r;

    /* renamed from: s  reason: collision with root package name */
    private int f11940s;

    /* renamed from: t  reason: collision with root package name */
    private int f11941t;

    /* renamed from: u  reason: collision with root package name */
    private boolean f11942u;

    /* compiled from: ScaleGestureDetector.java */
    /* loaded from: classes2.dex */
    public interface a {
        boolean a(View view, h hVar);

        void b(View view, h hVar);

        boolean c(View view, h hVar);
    }

    public h(a aVar) {
        this.f11922a = aVar;
    }

    private int a(MotionEvent motionEvent, int i10, int i11) {
        int pointerCount = motionEvent.getPointerCount();
        int findPointerIndex = motionEvent.findPointerIndex(i10);
        for (int i12 = 0; i12 < pointerCount; i12++) {
            if (i12 != i11 && i12 != findPointerIndex) {
                return i12;
            }
        }
        return -1;
    }

    private void j() {
        MotionEvent motionEvent = this.f11924c;
        if (motionEvent != null) {
            motionEvent.recycle();
            this.f11924c = null;
        }
        MotionEvent motionEvent2 = this.f11925d;
        if (motionEvent2 != null) {
            motionEvent2.recycle();
            this.f11925d = null;
        }
        this.f11923b = false;
        this.f11940s = -1;
        this.f11941t = -1;
        this.f11939r = false;
    }

    private void k(View view, MotionEvent motionEvent) {
        MotionEvent motionEvent2 = this.f11925d;
        if (motionEvent2 != null) {
            motionEvent2.recycle();
        }
        this.f11925d = MotionEvent.obtain(motionEvent);
        this.f11933l = -1.0f;
        this.f11934m = -1.0f;
        this.f11935n = -1.0f;
        this.f11926e.set(0.0f, 0.0f);
        MotionEvent motionEvent3 = this.f11924c;
        int findPointerIndex = motionEvent3.findPointerIndex(this.f11940s);
        int findPointerIndex2 = motionEvent3.findPointerIndex(this.f11941t);
        int findPointerIndex3 = motionEvent.findPointerIndex(this.f11940s);
        int findPointerIndex4 = motionEvent.findPointerIndex(this.f11941t);
        if (findPointerIndex >= 0 && findPointerIndex2 >= 0 && findPointerIndex3 >= 0 && findPointerIndex4 >= 0) {
            float x10 = motionEvent3.getX(findPointerIndex);
            float y10 = motionEvent3.getY(findPointerIndex);
            float x11 = motionEvent3.getX(findPointerIndex2);
            float y11 = motionEvent3.getY(findPointerIndex2);
            float x12 = motionEvent.getX(findPointerIndex3);
            float y12 = motionEvent.getY(findPointerIndex3);
            float x13 = motionEvent.getX(findPointerIndex4) - x12;
            float y13 = motionEvent.getY(findPointerIndex4) - y12;
            this.f11926e.set(x13, y13);
            this.f11929h = x11 - x10;
            this.f11930i = y11 - y10;
            this.f11931j = x13;
            this.f11932k = y13;
            this.f11927f = x12 + (x13 * 0.5f);
            this.f11928g = y12 + (y13 * 0.5f);
            this.f11938q = motionEvent.getEventTime() - motionEvent3.getEventTime();
            this.f11936o = motionEvent.getPressure(findPointerIndex3) + motionEvent.getPressure(findPointerIndex4);
            this.f11937p = motionEvent3.getPressure(findPointerIndex) + motionEvent3.getPressure(findPointerIndex2);
            return;
        }
        this.f11939r = true;
        Log.e("ScaleGestureDetector", "Invalid MotionEvent stream detected.", new Throwable());
        if (this.f11923b) {
            this.f11922a.b(view, this);
        }
    }

    public float b() {
        if (this.f11933l == -1.0f) {
            float f10 = this.f11931j;
            float f11 = this.f11932k;
            this.f11933l = (float) Math.sqrt((f10 * f10) + (f11 * f11));
        }
        return this.f11933l;
    }

    public j c() {
        return this.f11926e;
    }

    public float d() {
        return this.f11927f;
    }

    public float e() {
        return this.f11928g;
    }

    public float f() {
        if (this.f11934m == -1.0f) {
            float f10 = this.f11929h;
            float f11 = this.f11930i;
            this.f11934m = (float) Math.sqrt((f10 * f10) + (f11 * f11));
        }
        return this.f11934m;
    }

    public float g() {
        if (this.f11935n == -1.0f) {
            this.f11935n = b() / f();
        }
        return this.f11935n;
    }

    public boolean h() {
        return this.f11923b;
    }

    public boolean i(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            j();
        }
        boolean z10 = false;
        if (this.f11939r) {
            return false;
        }
        if (!this.f11923b) {
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked == 5) {
                        MotionEvent motionEvent2 = this.f11924c;
                        if (motionEvent2 != null) {
                            motionEvent2.recycle();
                        }
                        this.f11924c = MotionEvent.obtain(motionEvent);
                        this.f11938q = 0L;
                        int actionIndex = motionEvent.getActionIndex();
                        int findPointerIndex = motionEvent.findPointerIndex(this.f11940s);
                        int pointerId = motionEvent.getPointerId(actionIndex);
                        this.f11941t = pointerId;
                        if (findPointerIndex < 0 || findPointerIndex == actionIndex) {
                            this.f11940s = motionEvent.getPointerId(a(motionEvent, pointerId, -1));
                        }
                        this.f11942u = false;
                        k(view, motionEvent);
                        this.f11923b = this.f11922a.c(view, this);
                    }
                } else {
                    j();
                }
            } else {
                this.f11940s = motionEvent.getPointerId(0);
                this.f11942u = true;
            }
        } else if (actionMasked != 1) {
            if (actionMasked != 2) {
                if (actionMasked != 3) {
                    if (actionMasked != 5) {
                        if (actionMasked == 6) {
                            int pointerCount = motionEvent.getPointerCount();
                            int actionIndex2 = motionEvent.getActionIndex();
                            int pointerId2 = motionEvent.getPointerId(actionIndex2);
                            if (pointerCount > 2) {
                                int i10 = this.f11940s;
                                if (pointerId2 == i10) {
                                    int a10 = a(motionEvent, this.f11941t, actionIndex2);
                                    if (a10 >= 0) {
                                        this.f11922a.b(view, this);
                                        this.f11940s = motionEvent.getPointerId(a10);
                                        this.f11942u = true;
                                        this.f11924c = MotionEvent.obtain(motionEvent);
                                        k(view, motionEvent);
                                        this.f11923b = this.f11922a.c(view, this);
                                        this.f11924c.recycle();
                                        this.f11924c = MotionEvent.obtain(motionEvent);
                                        k(view, motionEvent);
                                    }
                                    z10 = true;
                                    this.f11924c.recycle();
                                    this.f11924c = MotionEvent.obtain(motionEvent);
                                    k(view, motionEvent);
                                } else {
                                    if (pointerId2 == this.f11941t) {
                                        int a11 = a(motionEvent, i10, actionIndex2);
                                        if (a11 >= 0) {
                                            this.f11922a.b(view, this);
                                            this.f11941t = motionEvent.getPointerId(a11);
                                            this.f11942u = false;
                                            this.f11924c = MotionEvent.obtain(motionEvent);
                                            k(view, motionEvent);
                                            this.f11923b = this.f11922a.c(view, this);
                                        }
                                        z10 = true;
                                    }
                                    this.f11924c.recycle();
                                    this.f11924c = MotionEvent.obtain(motionEvent);
                                    k(view, motionEvent);
                                }
                            } else {
                                z10 = true;
                            }
                            if (z10) {
                                k(view, motionEvent);
                                int i11 = this.f11940s;
                                if (pointerId2 == i11) {
                                    i11 = this.f11941t;
                                }
                                int findPointerIndex2 = motionEvent.findPointerIndex(i11);
                                this.f11927f = motionEvent.getX(findPointerIndex2);
                                this.f11928g = motionEvent.getY(findPointerIndex2);
                                this.f11922a.b(view, this);
                                j();
                                this.f11940s = i11;
                                this.f11942u = true;
                            }
                        }
                    } else {
                        this.f11922a.b(view, this);
                        int i12 = this.f11940s;
                        int i13 = this.f11941t;
                        j();
                        this.f11924c = MotionEvent.obtain(motionEvent);
                        if (!this.f11942u) {
                            i12 = i13;
                        }
                        this.f11940s = i12;
                        this.f11941t = motionEvent.getPointerId(motionEvent.getActionIndex());
                        this.f11942u = false;
                        if (motionEvent.findPointerIndex(this.f11940s) < 0 || this.f11940s == this.f11941t) {
                            this.f11940s = motionEvent.getPointerId(a(motionEvent, this.f11941t, -1));
                        }
                        k(view, motionEvent);
                        this.f11923b = this.f11922a.c(view, this);
                    }
                } else {
                    this.f11922a.b(view, this);
                    j();
                }
            } else {
                k(view, motionEvent);
                if (this.f11936o / this.f11937p > 0.67f && this.f11922a.a(view, this)) {
                    this.f11924c.recycle();
                    this.f11924c = MotionEvent.obtain(motionEvent);
                }
            }
        } else {
            j();
        }
        return true;
    }

    /* compiled from: ScaleGestureDetector.java */
    /* loaded from: classes2.dex */
    public static class b implements a {
        @Override // com.cv.docscanner.collage.h.a
        public void b(View view, h hVar) {
        }
    }
}
