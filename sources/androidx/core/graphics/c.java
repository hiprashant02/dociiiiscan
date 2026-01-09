package androidx.core.graphics;

import android.graphics.Insets;
import android.graphics.Rect;
/* compiled from: Insets.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: e  reason: collision with root package name */
    public static final c f4630e = new c(0, 0, 0, 0);

    /* renamed from: a  reason: collision with root package name */
    public final int f4631a;

    /* renamed from: b  reason: collision with root package name */
    public final int f4632b;

    /* renamed from: c  reason: collision with root package name */
    public final int f4633c;

    /* renamed from: d  reason: collision with root package name */
    public final int f4634d;

    /* compiled from: Insets.java */
    /* loaded from: classes.dex */
    static class a {
        static Insets a(int i10, int i11, int i12, int i13) {
            Insets of2;
            of2 = Insets.of(i10, i11, i12, i13);
            return of2;
        }
    }

    private c(int i10, int i11, int i12, int i13) {
        this.f4631a = i10;
        this.f4632b = i11;
        this.f4633c = i12;
        this.f4634d = i13;
    }

    public static c a(c cVar, c cVar2) {
        return b(Math.max(cVar.f4631a, cVar2.f4631a), Math.max(cVar.f4632b, cVar2.f4632b), Math.max(cVar.f4633c, cVar2.f4633c), Math.max(cVar.f4634d, cVar2.f4634d));
    }

    public static c b(int i10, int i11, int i12, int i13) {
        if (i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            return f4630e;
        }
        return new c(i10, i11, i12, i13);
    }

    public static c c(Rect rect) {
        return b(rect.left, rect.top, rect.right, rect.bottom);
    }

    public static c d(Insets insets) {
        int i10;
        int i11;
        int i12;
        int i13;
        i10 = insets.left;
        i11 = insets.top;
        i12 = insets.right;
        i13 = insets.bottom;
        return b(i10, i11, i12, i13);
    }

    public Insets e() {
        return a.a(this.f4631a, this.f4632b, this.f4633c, this.f4634d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || c.class != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f4634d == cVar.f4634d && this.f4631a == cVar.f4631a && this.f4633c == cVar.f4633c && this.f4632b == cVar.f4632b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((((this.f4631a * 31) + this.f4632b) * 31) + this.f4633c) * 31) + this.f4634d;
    }

    public String toString() {
        return "Insets{left=" + this.f4631a + ", top=" + this.f4632b + ", right=" + this.f4633c + ", bottom=" + this.f4634d + '}';
    }
}
