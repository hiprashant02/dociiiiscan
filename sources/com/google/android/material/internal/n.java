package com.google.android.material.internal;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
/* compiled from: StaticLayoutBuilderCompat.java */
/* loaded from: classes3.dex */
final class n {

    /* renamed from: n  reason: collision with root package name */
    static final int f17506n = 1;

    /* renamed from: a  reason: collision with root package name */
    private CharSequence f17507a;

    /* renamed from: b  reason: collision with root package name */
    private final TextPaint f17508b;

    /* renamed from: c  reason: collision with root package name */
    private final int f17509c;

    /* renamed from: e  reason: collision with root package name */
    private int f17511e;

    /* renamed from: l  reason: collision with root package name */
    private boolean f17518l;

    /* renamed from: d  reason: collision with root package name */
    private int f17510d = 0;

    /* renamed from: f  reason: collision with root package name */
    private Layout.Alignment f17512f = Layout.Alignment.ALIGN_NORMAL;

    /* renamed from: g  reason: collision with root package name */
    private int f17513g = Integer.MAX_VALUE;

    /* renamed from: h  reason: collision with root package name */
    private float f17514h = 0.0f;

    /* renamed from: i  reason: collision with root package name */
    private float f17515i = 1.0f;

    /* renamed from: j  reason: collision with root package name */
    private int f17516j = f17506n;

    /* renamed from: k  reason: collision with root package name */
    private boolean f17517k = true;

    /* renamed from: m  reason: collision with root package name */
    private TextUtils.TruncateAt f17519m = null;

    /* compiled from: StaticLayoutBuilderCompat.java */
    /* loaded from: classes3.dex */
    static class a extends Exception {
    }

    private n(CharSequence charSequence, TextPaint textPaint, int i10) {
        this.f17507a = charSequence;
        this.f17508b = textPaint;
        this.f17509c = i10;
        this.f17511e = charSequence.length();
    }

    public static n b(CharSequence charSequence, TextPaint textPaint, int i10) {
        return new n(charSequence, textPaint, i10);
    }

    public StaticLayout a() {
        TextDirectionHeuristic textDirectionHeuristic;
        if (this.f17507a == null) {
            this.f17507a = "";
        }
        int max = Math.max(0, this.f17509c);
        CharSequence charSequence = this.f17507a;
        if (this.f17513g == 1) {
            charSequence = TextUtils.ellipsize(charSequence, this.f17508b, max, this.f17519m);
        }
        int min = Math.min(charSequence.length(), this.f17511e);
        this.f17511e = min;
        if (this.f17518l && this.f17513g == 1) {
            this.f17512f = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder obtain = StaticLayout.Builder.obtain(charSequence, this.f17510d, min, this.f17508b, max);
        obtain.setAlignment(this.f17512f);
        obtain.setIncludePad(this.f17517k);
        if (this.f17518l) {
            textDirectionHeuristic = TextDirectionHeuristics.RTL;
        } else {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        }
        obtain.setTextDirection(textDirectionHeuristic);
        TextUtils.TruncateAt truncateAt = this.f17519m;
        if (truncateAt != null) {
            obtain.setEllipsize(truncateAt);
        }
        obtain.setMaxLines(this.f17513g);
        float f10 = this.f17514h;
        if (f10 != 0.0f || this.f17515i != 1.0f) {
            obtain.setLineSpacing(f10, this.f17515i);
        }
        if (this.f17513g > 1) {
            obtain.setHyphenationFrequency(this.f17516j);
        }
        return obtain.build();
    }

    public n c(Layout.Alignment alignment) {
        this.f17512f = alignment;
        return this;
    }

    public n d(TextUtils.TruncateAt truncateAt) {
        this.f17519m = truncateAt;
        return this;
    }

    public n e(int i10) {
        this.f17516j = i10;
        return this;
    }

    public n f(boolean z10) {
        this.f17517k = z10;
        return this;
    }

    public n g(boolean z10) {
        this.f17518l = z10;
        return this;
    }

    public n h(float f10, float f11) {
        this.f17514h = f10;
        this.f17515i = f11;
        return this;
    }

    public n i(int i10) {
        this.f17513g = i10;
        return this;
    }

    public n j(o oVar) {
        return this;
    }
}
