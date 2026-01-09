package androidx.core.text;

import android.os.Build;
import android.text.PrecomputedText;
import android.text.Spannable;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.MetricAffectingSpan;
/* compiled from: PrecomputedTextCompat.java */
/* loaded from: classes.dex */
public class s implements Spannable {

    /* renamed from: d  reason: collision with root package name */
    private static final Object f4759d = new Object();

    /* renamed from: a  reason: collision with root package name */
    private final Spannable f4760a;

    /* renamed from: b  reason: collision with root package name */
    private final a f4761b;

    /* renamed from: c  reason: collision with root package name */
    private final PrecomputedText f4762c;

    public a a() {
        return this.f4761b;
    }

    public PrecomputedText b() {
        if (c.a(this.f4760a)) {
            return d.a(this.f4760a);
        }
        return null;
    }

    @Override // java.lang.CharSequence
    public char charAt(int i10) {
        return this.f4760a.charAt(i10);
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        return this.f4760a.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        return this.f4760a.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        return this.f4760a.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i10, int i11, Class<T> cls) {
        Object[] spans;
        if (Build.VERSION.SDK_INT >= 29) {
            spans = this.f4762c.getSpans(i10, i11, cls);
            return (T[]) spans;
        }
        return (T[]) this.f4760a.getSpans(i10, i11, cls);
    }

    @Override // java.lang.CharSequence
    public int length() {
        return this.f4760a.length();
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i10, int i11, Class cls) {
        return this.f4760a.nextSpanTransition(i10, i11, cls);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (!(obj instanceof MetricAffectingSpan)) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f4762c.removeSpan(obj);
                return;
            } else {
                this.f4760a.removeSpan(obj);
                return;
            }
        }
        throw new IllegalArgumentException("MetricAffectingSpan can not be removed from PrecomputedText.");
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i10, int i11, int i12) {
        if (!(obj instanceof MetricAffectingSpan)) {
            if (Build.VERSION.SDK_INT >= 29) {
                this.f4762c.setSpan(obj, i10, i11, i12);
                return;
            } else {
                this.f4760a.setSpan(obj, i10, i11, i12);
                return;
            }
        }
        throw new IllegalArgumentException("MetricAffectingSpan can not be set to PrecomputedText.");
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i10, int i11) {
        return this.f4760a.subSequence(i10, i11);
    }

    @Override // java.lang.CharSequence
    public String toString() {
        return this.f4760a.toString();
    }

    /* compiled from: PrecomputedTextCompat.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private final TextPaint f4763a;

        /* renamed from: b  reason: collision with root package name */
        private final TextDirectionHeuristic f4764b;

        /* renamed from: c  reason: collision with root package name */
        private final int f4765c;

        /* renamed from: d  reason: collision with root package name */
        private final int f4766d;

        /* renamed from: e  reason: collision with root package name */
        final PrecomputedText.Params f4767e;

        /* compiled from: PrecomputedTextCompat.java */
        /* renamed from: androidx.core.text.s$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0057a {

            /* renamed from: a  reason: collision with root package name */
            private final TextPaint f4768a;

            /* renamed from: c  reason: collision with root package name */
            private int f4770c = 1;

            /* renamed from: d  reason: collision with root package name */
            private int f4771d = 1;

            /* renamed from: b  reason: collision with root package name */
            private TextDirectionHeuristic f4769b = TextDirectionHeuristics.FIRSTSTRONG_LTR;

            public C0057a(TextPaint textPaint) {
                this.f4768a = textPaint;
            }

            public a a() {
                return new a(this.f4768a, this.f4769b, this.f4770c, this.f4771d);
            }

            public C0057a b(int i10) {
                this.f4770c = i10;
                return this;
            }

            public C0057a c(int i10) {
                this.f4771d = i10;
                return this;
            }

            public C0057a d(TextDirectionHeuristic textDirectionHeuristic) {
                this.f4769b = textDirectionHeuristic;
                return this;
            }
        }

        a(TextPaint textPaint, TextDirectionHeuristic textDirectionHeuristic, int i10, int i11) {
            PrecomputedText.Params.Builder breakStrategy;
            PrecomputedText.Params.Builder hyphenationFrequency;
            PrecomputedText.Params.Builder textDirection;
            PrecomputedText.Params build;
            if (Build.VERSION.SDK_INT >= 29) {
                i.a();
                breakStrategy = r.a(textPaint).setBreakStrategy(i10);
                hyphenationFrequency = breakStrategy.setHyphenationFrequency(i11);
                textDirection = hyphenationFrequency.setTextDirection(textDirectionHeuristic);
                build = textDirection.build();
                this.f4767e = build;
            } else {
                this.f4767e = null;
            }
            this.f4763a = textPaint;
            this.f4764b = textDirectionHeuristic;
            this.f4765c = i10;
            this.f4766d = i11;
        }

        public boolean a(a aVar) {
            if (this.f4765c != aVar.b() || this.f4766d != aVar.c() || this.f4763a.getTextSize() != aVar.e().getTextSize() || this.f4763a.getTextScaleX() != aVar.e().getTextScaleX() || this.f4763a.getTextSkewX() != aVar.e().getTextSkewX() || this.f4763a.getLetterSpacing() != aVar.e().getLetterSpacing() || !TextUtils.equals(this.f4763a.getFontFeatureSettings(), aVar.e().getFontFeatureSettings()) || this.f4763a.getFlags() != aVar.e().getFlags() || !this.f4763a.getTextLocales().equals(aVar.e().getTextLocales())) {
                return false;
            }
            if (this.f4763a.getTypeface() == null) {
                if (aVar.e().getTypeface() != null) {
                    return false;
                }
                return true;
            } else if (!this.f4763a.getTypeface().equals(aVar.e().getTypeface())) {
                return false;
            } else {
                return true;
            }
        }

        public int b() {
            return this.f4765c;
        }

        public int c() {
            return this.f4766d;
        }

        public TextDirectionHeuristic d() {
            return this.f4764b;
        }

        public TextPaint e() {
            return this.f4763a;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (a(aVar) && this.f4764b == aVar.d()) {
                return true;
            }
            return false;
        }

        public int hashCode() {
            return androidx.core.util.c.b(Float.valueOf(this.f4763a.getTextSize()), Float.valueOf(this.f4763a.getTextScaleX()), Float.valueOf(this.f4763a.getTextSkewX()), Float.valueOf(this.f4763a.getLetterSpacing()), Integer.valueOf(this.f4763a.getFlags()), this.f4763a.getTextLocales(), this.f4763a.getTypeface(), Boolean.valueOf(this.f4763a.isElegantTextHeight()), this.f4764b, Integer.valueOf(this.f4765c), Integer.valueOf(this.f4766d));
        }

        public String toString() {
            String fontVariationSettings;
            StringBuilder sb2 = new StringBuilder("{");
            sb2.append("textSize=" + this.f4763a.getTextSize());
            sb2.append(", textScaleX=" + this.f4763a.getTextScaleX());
            sb2.append(", textSkewX=" + this.f4763a.getTextSkewX());
            int i10 = Build.VERSION.SDK_INT;
            sb2.append(", letterSpacing=" + this.f4763a.getLetterSpacing());
            sb2.append(", elegantTextHeight=" + this.f4763a.isElegantTextHeight());
            sb2.append(", textLocale=" + this.f4763a.getTextLocales());
            sb2.append(", typeface=" + this.f4763a.getTypeface());
            if (i10 >= 26) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(", variationSettings=");
                fontVariationSettings = this.f4763a.getFontVariationSettings();
                sb3.append(fontVariationSettings);
                sb2.append(sb3.toString());
            }
            sb2.append(", textDir=" + this.f4764b);
            sb2.append(", breakStrategy=" + this.f4765c);
            sb2.append(", hyphenationFrequency=" + this.f4766d);
            sb2.append("}");
            return sb2.toString();
        }

        public a(PrecomputedText.Params params) {
            TextPaint textPaint;
            TextDirectionHeuristic textDirection;
            int breakStrategy;
            int hyphenationFrequency;
            textPaint = params.getTextPaint();
            this.f4763a = textPaint;
            textDirection = params.getTextDirection();
            this.f4764b = textDirection;
            breakStrategy = params.getBreakStrategy();
            this.f4765c = breakStrategy;
            hyphenationFrequency = params.getHyphenationFrequency();
            this.f4766d = hyphenationFrequency;
            this.f4767e = Build.VERSION.SDK_INT < 29 ? null : params;
        }
    }
}
