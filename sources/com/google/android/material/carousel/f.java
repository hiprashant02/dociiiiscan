package com.google.android.material.carousel;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.R$dimen;
import com.google.android.material.carousel.c;
import com.ironsource.b9;
/* compiled from: MultiBrowseCarouselStrategy.java */
/* loaded from: classes3.dex */
public final class f extends b {

    /* renamed from: b  reason: collision with root package name */
    private static final int[] f17041b = {1};

    /* renamed from: c  reason: collision with root package name */
    private static final int[] f17042c = {1, 0};

    /* renamed from: d  reason: collision with root package name */
    private static final int[] f17043d = {0};

    /* renamed from: a  reason: collision with root package name */
    private final boolean f17044a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MultiBrowseCarouselStrategy.java */
    /* loaded from: classes3.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        final int f17045a;

        /* renamed from: b  reason: collision with root package name */
        float f17046b;

        /* renamed from: c  reason: collision with root package name */
        final int f17047c;

        /* renamed from: d  reason: collision with root package name */
        final int f17048d;

        /* renamed from: e  reason: collision with root package name */
        float f17049e;

        /* renamed from: f  reason: collision with root package name */
        float f17050f;

        /* renamed from: g  reason: collision with root package name */
        final int f17051g;

        /* renamed from: h  reason: collision with root package name */
        final float f17052h;

        a(int i10, float f10, float f11, float f12, int i11, float f13, int i12, float f14, int i13, float f15) {
            this.f17045a = i10;
            this.f17046b = w0.a.a(f10, f11, f12);
            this.f17047c = i11;
            this.f17049e = f13;
            this.f17048d = i12;
            this.f17050f = f14;
            this.f17051g = i13;
            c(f15, f11, f12, f14);
            this.f17052h = b(f14);
        }

        private float a(float f10, int i10, float f11, int i11, int i12) {
            if (i10 <= 0) {
                f11 = 0.0f;
            }
            float f12 = i11 / 2.0f;
            return (f10 - ((i10 + f12) * f11)) / (i12 + f12);
        }

        private float b(float f10) {
            if (!e()) {
                return Float.MAX_VALUE;
            }
            return Math.abs(f10 - this.f17050f) * this.f17045a;
        }

        private void c(float f10, float f11, float f12, float f13) {
            float d10 = f10 - d();
            int i10 = this.f17047c;
            if (i10 > 0 && d10 > 0.0f) {
                float f14 = this.f17046b;
                this.f17046b = f14 + Math.min(d10 / i10, f12 - f14);
            } else if (i10 > 0 && d10 < 0.0f) {
                float f15 = this.f17046b;
                this.f17046b = f15 + Math.max(d10 / i10, f11 - f15);
            }
            float a10 = a(f10, this.f17047c, this.f17046b, this.f17048d, this.f17051g);
            this.f17050f = a10;
            float f16 = (this.f17046b + a10) / 2.0f;
            this.f17049e = f16;
            int i11 = this.f17048d;
            if (i11 > 0 && a10 != f13) {
                float f17 = (f13 - a10) * this.f17051g;
                float min = Math.min(Math.abs(f17), f16 * 0.1f * i11);
                if (f17 > 0.0f) {
                    this.f17049e -= min / this.f17048d;
                    this.f17050f += min / this.f17051g;
                    return;
                }
                this.f17049e += min / this.f17048d;
                this.f17050f -= min / this.f17051g;
            }
        }

        private float d() {
            return (this.f17050f * this.f17051g) + (this.f17049e * this.f17048d) + (this.f17046b * this.f17047c);
        }

        private boolean e() {
            int i10 = this.f17051g;
            if (i10 > 0 && this.f17047c > 0 && this.f17048d > 0) {
                float f10 = this.f17050f;
                float f11 = this.f17049e;
                if (f10 <= f11 || f11 <= this.f17046b) {
                    return false;
                }
                return true;
            } else if (i10 > 0 && this.f17047c > 0 && this.f17050f <= this.f17046b) {
                return false;
            } else {
                return true;
            }
        }

        public String toString() {
            return "Arrangement [priority=" + this.f17045a + ", smallCount=" + this.f17047c + ", smallSize=" + this.f17046b + ", mediumCount=" + this.f17048d + ", mediumSize=" + this.f17049e + ", largeCount=" + this.f17051g + ", largeSize=" + this.f17050f + ", cost=" + this.f17052h + b9.i.f23668e;
        }
    }

    public f() {
        this(false);
    }

    private static a c(float f10, float f11, float f12, float f13, int[] iArr, float f14, int[] iArr2, float f15, int[] iArr3) {
        a aVar = null;
        int i10 = 1;
        for (int i11 : iArr3) {
            int length = iArr2.length;
            int i12 = 0;
            while (i12 < length) {
                int i13 = iArr2[i12];
                int length2 = iArr.length;
                int i14 = 0;
                while (i14 < length2) {
                    int i15 = i14;
                    int i16 = length2;
                    int i17 = i12;
                    int i18 = length;
                    a aVar2 = new a(i10, f11, f12, f13, iArr[i14], f14, i13, f15, i11, f10);
                    if (aVar == null || aVar2.f17052h < aVar.f17052h) {
                        if (aVar2.f17052h == 0.0f) {
                            return aVar2;
                        }
                        aVar = aVar2;
                    }
                    i10++;
                    i14 = i15 + 1;
                    length2 = i16;
                    i12 = i17;
                    length = i18;
                }
                i12++;
            }
        }
        return aVar;
    }

    private float d(Context context) {
        return context.getResources().getDimension(R$dimen.m3_carousel_gone_size);
    }

    private float e(Context context) {
        return context.getResources().getDimension(R$dimen.m3_carousel_small_item_size_max);
    }

    private float f(Context context) {
        return context.getResources().getDimension(R$dimen.m3_carousel_small_item_size_min);
    }

    private static int g(int[] iArr) {
        int i10 = Integer.MIN_VALUE;
        for (int i11 : iArr) {
            if (i11 > i10) {
                i10 = i11;
            }
        }
        return i10;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.material.carousel.b
    public c b(com.google.android.material.carousel.a aVar, View view) {
        int[] iArr;
        float f10;
        float a10 = aVar.a();
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        float f11 = ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
        float f12 = f(view.getContext()) + f11;
        float e10 = e(view.getContext()) + f11;
        float measuredWidth = view.getMeasuredWidth();
        float min = Math.min(measuredWidth + f11, a10);
        float a11 = w0.a.a((measuredWidth / 3.0f) + f11, f(view.getContext()) + f11, e(view.getContext()) + f11);
        float f13 = (min + a11) / 2.0f;
        int[] iArr2 = f17041b;
        if (this.f17044a) {
            iArr = f17043d;
        } else {
            iArr = f17042c;
        }
        int max = (int) Math.max(1.0d, Math.floor(((a10 - (g(iArr) * f13)) - (g(iArr2) * e10)) / min));
        int ceil = (int) Math.ceil(a10 / min);
        int i10 = (ceil - max) + 1;
        int[] iArr3 = new int[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            iArr3[i11] = ceil - i11;
        }
        a c10 = c(a10, a11, f12, e10, iArr2, f13, iArr, min, iArr3);
        float d10 = d(view.getContext()) + f11;
        float f14 = d10 / 2.0f;
        float f15 = 0.0f - f14;
        float f16 = (c10.f17050f / 2.0f) + 0.0f;
        float f17 = c10.f17050f;
        float max2 = f16 + (Math.max(0, c10.f17051g - 1) * f17);
        float f18 = (f17 / 2.0f) + max2;
        int i12 = c10.f17048d;
        if (i12 > 0) {
            max2 = (c10.f17049e / 2.0f) + f18;
        }
        if (i12 > 0) {
            f18 = (c10.f17049e / 2.0f) + max2;
        }
        if (c10.f17047c > 0) {
            f10 = f18 + (c10.f17046b / 2.0f);
        } else {
            f10 = max2;
        }
        float a12 = aVar.a() + f14;
        float a13 = b.a(d10, c10.f17050f, f11);
        float a14 = b.a(c10.f17046b, c10.f17050f, f11);
        float a15 = b.a(c10.f17049e, c10.f17050f, f11);
        c.b d11 = new c.b(c10.f17050f).a(f15, a13, d10).d(f16, 0.0f, c10.f17050f, c10.f17051g, true);
        if (c10.f17048d > 0) {
            d11.a(max2, a15, c10.f17049e);
        }
        int i13 = c10.f17047c;
        if (i13 > 0) {
            d11.c(f10, a14, c10.f17046b, i13);
        }
        d11.a(a12, a13, d10);
        return d11.e();
    }

    public f(boolean z10) {
        this.f17044a = z10;
    }
}
