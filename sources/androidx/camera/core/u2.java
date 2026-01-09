package androidx.camera.core;

import android.util.Rational;
/* compiled from: ViewPort.java */
/* loaded from: classes.dex */
public final class u2 {

    /* renamed from: a  reason: collision with root package name */
    private int f3376a;

    /* renamed from: b  reason: collision with root package name */
    private Rational f3377b;

    /* renamed from: c  reason: collision with root package name */
    private int f3378c;

    /* renamed from: d  reason: collision with root package name */
    private int f3379d;

    /* compiled from: ViewPort.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: b  reason: collision with root package name */
        private final Rational f3381b;

        /* renamed from: c  reason: collision with root package name */
        private final int f3382c;

        /* renamed from: a  reason: collision with root package name */
        private int f3380a = 1;

        /* renamed from: d  reason: collision with root package name */
        private int f3383d = 0;

        public a(Rational rational, int i10) {
            this.f3381b = rational;
            this.f3382c = i10;
        }

        public u2 a() {
            androidx.core.util.i.h(this.f3381b, "The crop aspect ratio must be set.");
            return new u2(this.f3380a, this.f3381b, this.f3382c, this.f3383d);
        }

        public a b(int i10) {
            this.f3383d = i10;
            return this;
        }

        public a c(int i10) {
            this.f3380a = i10;
            return this;
        }
    }

    u2(int i10, Rational rational, int i11, int i12) {
        this.f3376a = i10;
        this.f3377b = rational;
        this.f3378c = i11;
        this.f3379d = i12;
    }

    public Rational a() {
        return this.f3377b;
    }

    public int b() {
        return this.f3379d;
    }

    public int c() {
        return this.f3378c;
    }

    public int d() {
        return this.f3376a;
    }
}
