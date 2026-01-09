package androidx.camera.core;
/* compiled from: LayoutSettings.java */
/* loaded from: classes.dex */
public class m1 {

    /* renamed from: f  reason: collision with root package name */
    public static final m1 f3205f = new b().b(1.0f).d(0.0f).e(0.0f).f(1.0f).c(1.0f).a();

    /* renamed from: a  reason: collision with root package name */
    private final float f3206a;

    /* renamed from: b  reason: collision with root package name */
    private final float f3207b;

    /* renamed from: c  reason: collision with root package name */
    private final float f3208c;

    /* renamed from: d  reason: collision with root package name */
    private final float f3209d;

    /* renamed from: e  reason: collision with root package name */
    private final float f3210e;

    /* compiled from: LayoutSettings.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        private float f3211a = 1.0f;

        /* renamed from: b  reason: collision with root package name */
        private float f3212b = 0.0f;

        /* renamed from: c  reason: collision with root package name */
        private float f3213c = 0.0f;

        /* renamed from: d  reason: collision with root package name */
        private float f3214d = 0.0f;

        /* renamed from: e  reason: collision with root package name */
        private float f3215e = 0.0f;

        public m1 a() {
            return new m1(this.f3211a, this.f3212b, this.f3213c, this.f3214d, this.f3215e);
        }

        public b b(float f10) {
            this.f3211a = f10;
            return this;
        }

        public b c(float f10) {
            this.f3215e = f10;
            return this;
        }

        public b d(float f10) {
            this.f3212b = f10;
            return this;
        }

        public b e(float f10) {
            this.f3213c = f10;
            return this;
        }

        public b f(float f10) {
            this.f3214d = f10;
            return this;
        }
    }

    public float a() {
        return this.f3206a;
    }

    public float b() {
        return this.f3210e;
    }

    public float c() {
        return this.f3207b;
    }

    public float d() {
        return this.f3208c;
    }

    public float e() {
        return this.f3209d;
    }

    private m1(float f10, float f11, float f12, float f13, float f14) {
        this.f3206a = f10;
        this.f3207b = f11;
        this.f3208c = f12;
        this.f3209d = f13;
        this.f3210e = f14;
    }
}
