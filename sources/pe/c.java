package pe;

import com.google.zxing.j;
/* compiled from: FinderPattern.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    private final int f50257a;

    /* renamed from: b  reason: collision with root package name */
    private final int[] f50258b;

    /* renamed from: c  reason: collision with root package name */
    private final j[] f50259c;

    public c(int i10, int[] iArr, int i11, int i12, int i13) {
        this.f50257a = i10;
        this.f50258b = iArr;
        float f10 = i13;
        this.f50259c = new j[]{new j(i11, f10), new j(i12, f10)};
    }

    public j[] a() {
        return this.f50259c;
    }

    public int[] b() {
        return this.f50258b;
    }

    public int c() {
        return this.f50257a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof c) || this.f50257a != ((c) obj).f50257a) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.f50257a;
    }
}
