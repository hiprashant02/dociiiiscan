package com.lowagie.text.pdf;

import java.util.Objects;
/* compiled from: PdfNumber.java */
/* loaded from: classes4.dex */
public class d2 extends h2 implements Comparable<d2> {

    /* renamed from: d  reason: collision with root package name */
    private double f29432d;

    public d2(String str) {
        super(2);
        try {
            this.f29432d = Double.parseDouble(str.trim());
            n(str);
        } catch (NumberFormatException e10) {
            throw new RuntimeException(p003if.a.d("1.is.not.a.valid.number.2", str, e10.toString()));
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof d2) && Double.compare(((d2) obj).f29432d, this.f29432d) == 0) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Double.valueOf(this.f29432d));
    }

    @Override // java.lang.Comparable
    /* renamed from: r */
    public int compareTo(d2 d2Var) {
        Objects.requireNonNull(d2Var, "PdfNumber is null, can't be compared to current instance.");
        if (this == d2Var) {
            return 0;
        }
        return Double.compare(d2Var.f29432d, this.f29432d);
    }

    public double s() {
        return this.f29432d;
    }

    public float t() {
        return (float) this.f29432d;
    }

    public int u() {
        return (int) this.f29432d;
    }

    public d2(int i10) {
        super(2);
        this.f29432d = i10;
        n(String.valueOf(i10));
    }

    public d2(long j10) {
        super(2);
        this.f29432d = j10;
        n(String.valueOf(j10));
    }

    public d2(double d10) {
        super(2);
        this.f29432d = d10;
        n(e.v(d10));
    }

    public d2(float f10) {
        this(f10);
    }
}
