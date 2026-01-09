package t9;

import android.graphics.Bitmap;
import android.graphics.RectF;
/* compiled from: PagePart.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private int f52939a;

    /* renamed from: b  reason: collision with root package name */
    private Bitmap f52940b;

    /* renamed from: c  reason: collision with root package name */
    private RectF f52941c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f52942d;

    /* renamed from: e  reason: collision with root package name */
    private int f52943e;

    public b(int i10, Bitmap bitmap, RectF rectF, boolean z10, int i11) {
        this.f52939a = i10;
        this.f52940b = bitmap;
        this.f52941c = rectF;
        this.f52942d = z10;
        this.f52943e = i11;
    }

    public int a() {
        return this.f52943e;
    }

    public int b() {
        return this.f52939a;
    }

    public RectF c() {
        return this.f52941c;
    }

    public Bitmap d() {
        return this.f52940b;
    }

    public boolean e() {
        return this.f52942d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (bVar.b() != this.f52939a || bVar.c().left != this.f52941c.left || bVar.c().right != this.f52941c.right || bVar.c().top != this.f52941c.top || bVar.c().bottom != this.f52941c.bottom) {
            return false;
        }
        return true;
    }

    public void f(int i10) {
        this.f52943e = i10;
    }
}
