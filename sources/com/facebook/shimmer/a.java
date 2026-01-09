package com.facebook.shimmer;

import android.content.res.TypedArray;
import android.graphics.RectF;
/* compiled from: Shimmer.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    final float[] f15925a = new float[4];

    /* renamed from: b  reason: collision with root package name */
    final int[] f15926b = new int[4];

    /* renamed from: c  reason: collision with root package name */
    final RectF f15927c = new RectF();

    /* renamed from: d  reason: collision with root package name */
    int f15928d = 0;

    /* renamed from: e  reason: collision with root package name */
    int f15929e = -1;

    /* renamed from: f  reason: collision with root package name */
    int f15930f = 1291845631;

    /* renamed from: g  reason: collision with root package name */
    int f15931g = 0;

    /* renamed from: h  reason: collision with root package name */
    int f15932h = 0;

    /* renamed from: i  reason: collision with root package name */
    int f15933i = 0;

    /* renamed from: j  reason: collision with root package name */
    float f15934j = 1.0f;

    /* renamed from: k  reason: collision with root package name */
    float f15935k = 1.0f;

    /* renamed from: l  reason: collision with root package name */
    float f15936l = 0.0f;

    /* renamed from: m  reason: collision with root package name */
    float f15937m = 0.5f;

    /* renamed from: n  reason: collision with root package name */
    float f15938n = 20.0f;

    /* renamed from: o  reason: collision with root package name */
    boolean f15939o = true;

    /* renamed from: p  reason: collision with root package name */
    boolean f15940p = true;

    /* renamed from: q  reason: collision with root package name */
    boolean f15941q = true;

    /* renamed from: r  reason: collision with root package name */
    int f15942r = -1;

    /* renamed from: s  reason: collision with root package name */
    int f15943s = 1;

    /* renamed from: t  reason: collision with root package name */
    long f15944t = 1000;

    /* renamed from: u  reason: collision with root package name */
    long f15945u;

    /* compiled from: Shimmer.java */
    /* loaded from: classes2.dex */
    public static abstract class b<T extends b<T>> {

        /* renamed from: a  reason: collision with root package name */
        final a f15946a = new a();

        private static float b(float f10, float f11, float f12) {
            return Math.min(f11, Math.max(f10, f12));
        }

        public a a() {
            this.f15946a.b();
            this.f15946a.c();
            return this.f15946a;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public T c(TypedArray typedArray) {
            int i10 = R$styleable.ShimmerFrameLayout_shimmer_clip_to_children;
            if (typedArray.hasValue(i10)) {
                g(typedArray.getBoolean(i10, this.f15946a.f15939o));
            }
            int i11 = R$styleable.ShimmerFrameLayout_shimmer_auto_start;
            if (typedArray.hasValue(i11)) {
                e(typedArray.getBoolean(i11, this.f15946a.f15940p));
            }
            int i12 = R$styleable.ShimmerFrameLayout_shimmer_base_alpha;
            if (typedArray.hasValue(i12)) {
                f(typedArray.getFloat(i12, 0.3f));
            }
            int i13 = R$styleable.ShimmerFrameLayout_shimmer_highlight_alpha;
            if (typedArray.hasValue(i13)) {
                n(typedArray.getFloat(i13, 1.0f));
            }
            int i14 = R$styleable.ShimmerFrameLayout_shimmer_duration;
            if (typedArray.hasValue(i14)) {
                j(typedArray.getInt(i14, (int) this.f15946a.f15944t));
            }
            int i15 = R$styleable.ShimmerFrameLayout_shimmer_repeat_count;
            if (typedArray.hasValue(i15)) {
                p(typedArray.getInt(i15, this.f15946a.f15942r));
            }
            int i16 = R$styleable.ShimmerFrameLayout_shimmer_repeat_delay;
            if (typedArray.hasValue(i16)) {
                q(typedArray.getInt(i16, (int) this.f15946a.f15945u));
            }
            int i17 = R$styleable.ShimmerFrameLayout_shimmer_repeat_mode;
            if (typedArray.hasValue(i17)) {
                r(typedArray.getInt(i17, this.f15946a.f15943s));
            }
            int i18 = R$styleable.ShimmerFrameLayout_shimmer_direction;
            if (typedArray.hasValue(i18)) {
                int i19 = typedArray.getInt(i18, this.f15946a.f15928d);
                if (i19 != 1) {
                    if (i19 != 2) {
                        if (i19 != 3) {
                            h(0);
                        } else {
                            h(3);
                        }
                    } else {
                        h(2);
                    }
                } else {
                    h(1);
                }
            }
            int i20 = R$styleable.ShimmerFrameLayout_shimmer_shape;
            if (typedArray.hasValue(i20)) {
                if (typedArray.getInt(i20, this.f15946a.f15931g) != 1) {
                    s(0);
                } else {
                    s(1);
                }
            }
            int i21 = R$styleable.ShimmerFrameLayout_shimmer_dropoff;
            if (typedArray.hasValue(i21)) {
                i(typedArray.getFloat(i21, this.f15946a.f15937m));
            }
            int i22 = R$styleable.ShimmerFrameLayout_shimmer_fixed_width;
            if (typedArray.hasValue(i22)) {
                l(typedArray.getDimensionPixelSize(i22, this.f15946a.f15932h));
            }
            int i23 = R$styleable.ShimmerFrameLayout_shimmer_fixed_height;
            if (typedArray.hasValue(i23)) {
                k(typedArray.getDimensionPixelSize(i23, this.f15946a.f15933i));
            }
            int i24 = R$styleable.ShimmerFrameLayout_shimmer_intensity;
            if (typedArray.hasValue(i24)) {
                o(typedArray.getFloat(i24, this.f15946a.f15936l));
            }
            int i25 = R$styleable.ShimmerFrameLayout_shimmer_width_ratio;
            if (typedArray.hasValue(i25)) {
                u(typedArray.getFloat(i25, this.f15946a.f15934j));
            }
            int i26 = R$styleable.ShimmerFrameLayout_shimmer_height_ratio;
            if (typedArray.hasValue(i26)) {
                m(typedArray.getFloat(i26, this.f15946a.f15935k));
            }
            int i27 = R$styleable.ShimmerFrameLayout_shimmer_tilt;
            if (typedArray.hasValue(i27)) {
                t(typedArray.getFloat(i27, this.f15946a.f15938n));
            }
            return d();
        }

        protected abstract T d();

        public T e(boolean z10) {
            this.f15946a.f15940p = z10;
            return d();
        }

        public T f(float f10) {
            a aVar = this.f15946a;
            aVar.f15930f = (((int) (b(0.0f, 1.0f, f10) * 255.0f)) << 24) | (aVar.f15930f & 16777215);
            return d();
        }

        public T g(boolean z10) {
            this.f15946a.f15939o = z10;
            return d();
        }

        public T h(int i10) {
            this.f15946a.f15928d = i10;
            return d();
        }

        public T i(float f10) {
            if (f10 >= 0.0f) {
                this.f15946a.f15937m = f10;
                return d();
            }
            throw new IllegalArgumentException("Given invalid dropoff value: " + f10);
        }

        public T j(long j10) {
            if (j10 >= 0) {
                this.f15946a.f15944t = j10;
                return d();
            }
            throw new IllegalArgumentException("Given a negative duration: " + j10);
        }

        public T k(int i10) {
            if (i10 >= 0) {
                this.f15946a.f15933i = i10;
                return d();
            }
            throw new IllegalArgumentException("Given invalid height: " + i10);
        }

        public T l(int i10) {
            if (i10 >= 0) {
                this.f15946a.f15932h = i10;
                return d();
            }
            throw new IllegalArgumentException("Given invalid width: " + i10);
        }

        public T m(float f10) {
            if (f10 >= 0.0f) {
                this.f15946a.f15935k = f10;
                return d();
            }
            throw new IllegalArgumentException("Given invalid height ratio: " + f10);
        }

        public T n(float f10) {
            a aVar = this.f15946a;
            aVar.f15929e = (((int) (b(0.0f, 1.0f, f10) * 255.0f)) << 24) | (aVar.f15929e & 16777215);
            return d();
        }

        public T o(float f10) {
            if (f10 >= 0.0f) {
                this.f15946a.f15936l = f10;
                return d();
            }
            throw new IllegalArgumentException("Given invalid intensity value: " + f10);
        }

        public T p(int i10) {
            this.f15946a.f15942r = i10;
            return d();
        }

        public T q(long j10) {
            if (j10 >= 0) {
                this.f15946a.f15945u = j10;
                return d();
            }
            throw new IllegalArgumentException("Given a negative repeat delay: " + j10);
        }

        public T r(int i10) {
            this.f15946a.f15943s = i10;
            return d();
        }

        public T s(int i10) {
            this.f15946a.f15931g = i10;
            return d();
        }

        public T t(float f10) {
            this.f15946a.f15938n = f10;
            return d();
        }

        public T u(float f10) {
            if (f10 >= 0.0f) {
                this.f15946a.f15934j = f10;
                return d();
            }
            throw new IllegalArgumentException("Given invalid width ratio: " + f10);
        }
    }

    a() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int a(int i10) {
        int i11 = this.f15933i;
        if (i11 <= 0) {
            return Math.round(this.f15935k * i10);
        }
        return i11;
    }

    void b() {
        if (this.f15931g != 1) {
            int[] iArr = this.f15926b;
            int i10 = this.f15930f;
            iArr[0] = i10;
            int i11 = this.f15929e;
            iArr[1] = i11;
            iArr[2] = i11;
            iArr[3] = i10;
            return;
        }
        int[] iArr2 = this.f15926b;
        int i12 = this.f15929e;
        iArr2[0] = i12;
        iArr2[1] = i12;
        int i13 = this.f15930f;
        iArr2[2] = i13;
        iArr2[3] = i13;
    }

    void c() {
        if (this.f15931g != 1) {
            this.f15925a[0] = Math.max(((1.0f - this.f15936l) - this.f15937m) / 2.0f, 0.0f);
            this.f15925a[1] = Math.max(((1.0f - this.f15936l) - 0.001f) / 2.0f, 0.0f);
            this.f15925a[2] = Math.min(((this.f15936l + 1.0f) + 0.001f) / 2.0f, 1.0f);
            this.f15925a[3] = Math.min(((this.f15936l + 1.0f) + this.f15937m) / 2.0f, 1.0f);
            return;
        }
        float[] fArr = this.f15925a;
        fArr[0] = 0.0f;
        fArr[1] = Math.min(this.f15936l, 1.0f);
        this.f15925a[2] = Math.min(this.f15936l + this.f15937m, 1.0f);
        this.f15925a[3] = 1.0f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int d(int i10) {
        int i11 = this.f15932h;
        if (i11 <= 0) {
            return Math.round(this.f15934j * i10);
        }
        return i11;
    }

    /* compiled from: Shimmer.java */
    /* renamed from: com.facebook.shimmer.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0313a extends b<C0313a> {
        public C0313a() {
            this.f15946a.f15941q = true;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.shimmer.a.b
        /* renamed from: v */
        public C0313a d() {
            return this;
        }
    }

    /* compiled from: Shimmer.java */
    /* loaded from: classes2.dex */
    public static class c extends b<c> {
        public c() {
            this.f15946a.f15941q = false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.facebook.shimmer.a.b
        /* renamed from: v */
        public c c(TypedArray typedArray) {
            super.c(typedArray);
            int i10 = R$styleable.ShimmerFrameLayout_shimmer_base_color;
            if (typedArray.hasValue(i10)) {
                x(typedArray.getColor(i10, this.f15946a.f15930f));
            }
            int i11 = R$styleable.ShimmerFrameLayout_shimmer_highlight_color;
            if (typedArray.hasValue(i11)) {
                y(typedArray.getColor(i11, this.f15946a.f15929e));
            }
            return d();
        }

        public c x(int i10) {
            a aVar = this.f15946a;
            aVar.f15930f = (i10 & 16777215) | (aVar.f15930f & (-16777216));
            return d();
        }

        public c y(int i10) {
            this.f15946a.f15929e = i10;
            return d();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.facebook.shimmer.a.b
        /* renamed from: w */
        public c d() {
            return this;
        }
    }
}
