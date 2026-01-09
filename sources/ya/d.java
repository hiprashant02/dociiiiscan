package ya;

import android.animation.TypeEvaluator;
import android.graphics.drawable.Drawable;
import android.util.Property;
/* compiled from: CircularRevealWidget.java */
/* loaded from: classes3.dex */
public interface d {

    /* compiled from: CircularRevealWidget.java */
    /* loaded from: classes3.dex */
    public static class b implements TypeEvaluator<e> {

        /* renamed from: b  reason: collision with root package name */
        public static final TypeEvaluator<e> f55178b = new b();

        /* renamed from: a  reason: collision with root package name */
        private final e f55179a = new e();

        @Override // android.animation.TypeEvaluator
        /* renamed from: a */
        public e evaluate(float f10, e eVar, e eVar2) {
            this.f55179a.a(fb.a.c(eVar.f55182a, eVar2.f55182a, f10), fb.a.c(eVar.f55183b, eVar2.f55183b, f10), fb.a.c(eVar.f55184c, eVar2.f55184c, f10));
            return this.f55179a;
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* loaded from: classes3.dex */
    public static class c extends Property<d, e> {

        /* renamed from: a  reason: collision with root package name */
        public static final Property<d, e> f55180a = new c("circularReveal");

        private c(String str) {
            super(e.class, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public e get(d dVar) {
            return dVar.getRevealInfo();
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(d dVar, e eVar) {
            dVar.setRevealInfo(eVar);
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* renamed from: ya.d$d  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0755d extends Property<d, Integer> {

        /* renamed from: a  reason: collision with root package name */
        public static final Property<d, Integer> f55181a = new C0755d("circularRevealScrimColor");

        private C0755d(String str) {
            super(Integer.class, str);
        }

        @Override // android.util.Property
        /* renamed from: a */
        public Integer get(d dVar) {
            return Integer.valueOf(dVar.getCircularRevealScrimColor());
        }

        @Override // android.util.Property
        /* renamed from: b */
        public void set(d dVar, Integer num) {
            dVar.setCircularRevealScrimColor(num.intValue());
        }
    }

    /* compiled from: CircularRevealWidget.java */
    /* loaded from: classes3.dex */
    public static class e {

        /* renamed from: a  reason: collision with root package name */
        public float f55182a;

        /* renamed from: b  reason: collision with root package name */
        public float f55183b;

        /* renamed from: c  reason: collision with root package name */
        public float f55184c;

        private e() {
        }

        public void a(float f10, float f11, float f12) {
            this.f55182a = f10;
            this.f55183b = f11;
            this.f55184c = f12;
        }

        public e(float f10, float f11, float f12) {
            this.f55182a = f10;
            this.f55183b = f11;
            this.f55184c = f12;
        }
    }

    void a();

    void b();

    int getCircularRevealScrimColor();

    e getRevealInfo();

    void setCircularRevealOverlayDrawable(Drawable drawable);

    void setCircularRevealScrimColor(int i10);

    void setRevealInfo(e eVar);
}
