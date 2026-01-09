package com.google.android.material.carousel;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: KeylineState.java */
/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final float f17019a;

    /* renamed from: b  reason: collision with root package name */
    private final List<C0328c> f17020b;

    /* renamed from: c  reason: collision with root package name */
    private final int f17021c;

    /* renamed from: d  reason: collision with root package name */
    private final int f17022d;

    /* compiled from: KeylineState.java */
    /* loaded from: classes3.dex */
    static final class b {

        /* renamed from: a  reason: collision with root package name */
        private final float f17023a;

        /* renamed from: c  reason: collision with root package name */
        private C0328c f17025c;

        /* renamed from: d  reason: collision with root package name */
        private C0328c f17026d;

        /* renamed from: b  reason: collision with root package name */
        private final List<C0328c> f17024b = new ArrayList();

        /* renamed from: e  reason: collision with root package name */
        private int f17027e = -1;

        /* renamed from: f  reason: collision with root package name */
        private int f17028f = -1;

        /* renamed from: g  reason: collision with root package name */
        private float f17029g = 0.0f;

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(float f10) {
            this.f17023a = f10;
        }

        private static float f(float f10, float f11, int i10, int i11) {
            return (f10 - (i10 * f11)) + (i11 * f11);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public b a(float f10, float f11, float f12) {
            return b(f10, f11, f12, false);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public b b(float f10, float f11, float f12, boolean z10) {
            if (f12 <= 0.0f) {
                return this;
            }
            C0328c c0328c = new C0328c(Float.MIN_VALUE, f10, f11, f12);
            if (z10) {
                if (this.f17025c == null) {
                    this.f17025c = c0328c;
                    this.f17027e = this.f17024b.size();
                }
                if (this.f17028f != -1 && this.f17024b.size() - this.f17028f > 1) {
                    throw new IllegalArgumentException("Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.");
                }
                if (f12 == this.f17025c.f17033d) {
                    this.f17026d = c0328c;
                    this.f17028f = this.f17024b.size();
                } else {
                    throw new IllegalArgumentException("Keylines that are marked as focal must all have the same masked item size.");
                }
            } else if (this.f17025c == null && c0328c.f17033d < this.f17029g) {
                throw new IllegalArgumentException("Keylines before the first focal keyline must be ordered by incrementing masked item size.");
            } else {
                if (this.f17026d != null && c0328c.f17033d > this.f17029g) {
                    throw new IllegalArgumentException("Keylines after the last focal keyline must be ordered by decreasing masked item size.");
                }
            }
            this.f17029g = c0328c.f17033d;
            this.f17024b.add(c0328c);
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public b c(float f10, float f11, float f12, int i10) {
            return d(f10, f11, f12, i10, false);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public b d(float f10, float f11, float f12, int i10, boolean z10) {
            if (i10 > 0 && f12 > 0.0f) {
                for (int i11 = 0; i11 < i10; i11++) {
                    b((i11 * f12) + f10, f11, f12, z10);
                }
            }
            return this;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public c e() {
            if (this.f17025c != null) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < this.f17024b.size(); i10++) {
                    C0328c c0328c = this.f17024b.get(i10);
                    arrayList.add(new C0328c(f(this.f17025c.f17031b, this.f17023a, this.f17027e, i10), c0328c.f17031b, c0328c.f17032c, c0328c.f17033d));
                }
                return new c(this.f17023a, arrayList, this.f17027e, this.f17028f);
            }
            throw new IllegalStateException("There must be a keyline marked as focal.");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: KeylineState.java */
    /* renamed from: com.google.android.material.carousel.c$c  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static final class C0328c {

        /* renamed from: a  reason: collision with root package name */
        final float f17030a;

        /* renamed from: b  reason: collision with root package name */
        final float f17031b;

        /* renamed from: c  reason: collision with root package name */
        final float f17032c;

        /* renamed from: d  reason: collision with root package name */
        final float f17033d;

        C0328c(float f10, float f11, float f12, float f13) {
            this.f17030a = f10;
            this.f17031b = f11;
            this.f17032c = f12;
            this.f17033d = f13;
        }

        static C0328c a(C0328c c0328c, C0328c c0328c2, float f10) {
            return new C0328c(ta.a.a(c0328c.f17030a, c0328c2.f17030a, f10), ta.a.a(c0328c.f17031b, c0328c2.f17031b, f10), ta.a.a(c0328c.f17032c, c0328c2.f17032c, f10), ta.a.a(c0328c.f17033d, c0328c2.f17033d, f10));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static c i(c cVar, c cVar2, float f10) {
        if (cVar.d() == cVar2.d()) {
            List<C0328c> e10 = cVar.e();
            List<C0328c> e11 = cVar2.e();
            if (e10.size() == e11.size()) {
                ArrayList arrayList = new ArrayList();
                for (int i10 = 0; i10 < cVar.e().size(); i10++) {
                    arrayList.add(C0328c.a(e10.get(i10), e11.get(i10), f10));
                }
                return new c(cVar.d(), arrayList, ta.a.c(cVar.b(), cVar2.b(), f10), ta.a.c(cVar.g(), cVar2.g(), f10));
            }
            throw new IllegalArgumentException("Keylines being linearly interpolated must have the same number of keylines.");
        }
        throw new IllegalArgumentException("Keylines being linearly interpolated must have the same item size.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static c j(c cVar) {
        boolean z10;
        b bVar = new b(cVar.d());
        float f10 = cVar.c().f17031b - (cVar.c().f17033d / 2.0f);
        for (int size = cVar.e().size() - 1; size >= 0; size--) {
            C0328c c0328c = cVar.e().get(size);
            float f11 = (c0328c.f17033d / 2.0f) + f10;
            if (size >= cVar.b() && size <= cVar.g()) {
                z10 = true;
            } else {
                z10 = false;
            }
            bVar.b(f11, c0328c.f17032c, c0328c.f17033d, z10);
            f10 += c0328c.f17033d;
        }
        return bVar.e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0328c a() {
        return this.f17020b.get(this.f17021c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int b() {
        return this.f17021c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0328c c() {
        return this.f17020b.get(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float d() {
        return this.f17019a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<C0328c> e() {
        return this.f17020b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0328c f() {
        return this.f17020b.get(this.f17022d);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int g() {
        return this.f17022d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0328c h() {
        List<C0328c> list = this.f17020b;
        return list.get(list.size() - 1);
    }

    private c(float f10, List<C0328c> list, int i10, int i11) {
        this.f17019a = f10;
        this.f17020b = Collections.unmodifiableList(list);
        this.f17021c = i10;
        this.f17022d = i11;
    }
}
