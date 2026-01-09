package y;

import android.graphics.RectF;
import android.util.Rational;
import android.util.Size;
import java.util.Comparator;
/* compiled from: AspectRatioUtil.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public static final Rational f54957a = new Rational(4, 3);

    /* renamed from: b  reason: collision with root package name */
    public static final Rational f54958b = new Rational(3, 4);

    /* renamed from: c  reason: collision with root package name */
    public static final Rational f54959c = new Rational(16, 9);

    /* renamed from: d  reason: collision with root package name */
    public static final Rational f54960d = new Rational(9, 16);

    /* compiled from: AspectRatioUtil.java */
    /* renamed from: y.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0747a implements Comparator<Rational> {

        /* renamed from: a  reason: collision with root package name */
        private final Rational f54961a;

        /* renamed from: b  reason: collision with root package name */
        private final RectF f54962b;

        /* renamed from: c  reason: collision with root package name */
        private final Rational f54963c;

        public C0747a(Rational rational, Rational rational2) {
            this.f54961a = rational;
            this.f54963c = rational2 == null ? new Rational(4, 3) : rational2;
            this.f54962b = d(rational);
        }

        private float b(RectF rectF) {
            return rectF.width() * rectF.height();
        }

        private float c(RectF rectF, RectF rectF2) {
            float width;
            float height;
            if (rectF.width() < rectF2.width()) {
                width = rectF.width();
            } else {
                width = rectF2.width();
            }
            if (rectF.height() < rectF2.height()) {
                height = rectF.height();
            } else {
                height = rectF2.height();
            }
            return width * height;
        }

        private RectF d(Rational rational) {
            if (rational.floatValue() == this.f54963c.floatValue()) {
                return new RectF(0.0f, 0.0f, this.f54963c.getNumerator(), this.f54963c.getDenominator());
            }
            if (rational.floatValue() > this.f54963c.floatValue()) {
                return new RectF(0.0f, 0.0f, this.f54963c.getNumerator(), (rational.getDenominator() * this.f54963c.getNumerator()) / rational.getNumerator());
            }
            return new RectF(0.0f, 0.0f, (rational.getNumerator() * this.f54963c.getDenominator()) / rational.getDenominator(), this.f54963c.getDenominator());
        }

        private boolean e(RectF rectF, RectF rectF2) {
            if (rectF.width() >= rectF2.width() && rectF.height() >= rectF2.height()) {
                return true;
            }
            return false;
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(Rational rational, Rational rational2) {
            if (rational.equals(rational2)) {
                return 0;
            }
            RectF d10 = d(rational);
            RectF d11 = d(rational2);
            boolean e10 = e(d10, this.f54962b);
            boolean e11 = e(d11, this.f54962b);
            if (e10 && e11) {
                return (int) Math.signum(b(d10) - b(d11));
            }
            if (e10) {
                return -1;
            }
            if (e11) {
                return 1;
            }
            return -((int) Math.signum(c(d10, this.f54962b) - c(d11, this.f54962b)));
        }
    }

    public static boolean a(Size size, Rational rational) {
        return b(size, rational, e0.c.f41746c);
    }

    public static boolean b(Size size, Rational rational, Size size2) {
        if (rational == null) {
            return false;
        }
        if (rational.equals(new Rational(size.getWidth(), size.getHeight()))) {
            return true;
        }
        if (e0.c.b(size) < e0.c.b(size2)) {
            return false;
        }
        return c(size, rational);
    }

    private static boolean c(Size size, Rational rational) {
        int width = size.getWidth();
        int height = size.getHeight();
        Rational rational2 = new Rational(rational.getDenominator(), rational.getNumerator());
        int i10 = width % 16;
        if (i10 == 0 && height % 16 == 0) {
            if (!d(Math.max(0, height - 16), width, rational) && !d(Math.max(0, width - 16), height, rational2)) {
                return false;
            }
            return true;
        } else if (i10 == 0) {
            return d(height, width, rational);
        } else {
            if (height % 16 != 0) {
                return false;
            }
            return d(width, height, rational2);
        }
    }

    private static boolean d(int i10, int i11, Rational rational) {
        boolean z10;
        if (i11 % 16 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        androidx.core.util.i.a(z10);
        double numerator = (i10 * rational.getNumerator()) / rational.getDenominator();
        if (numerator > Math.max(0, i11 - 16) && numerator < i11 + 16) {
            return true;
        }
        return false;
    }
}
